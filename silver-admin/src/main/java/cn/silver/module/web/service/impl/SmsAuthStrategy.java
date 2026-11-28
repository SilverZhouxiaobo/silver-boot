package cn.silver.module.web.service.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.silver.framework.core.constant.GlobalConstants;
import cn.silver.framework.core.enums.SystemResultEnums;
import cn.silver.framework.core.enums.SystemStatusEnums;
import cn.silver.framework.core.exception.user.CaptchaExpireException;
import cn.silver.framework.core.exception.user.UserException;
import cn.silver.framework.core.utils.MessageUtils;
import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.core.utils.ValidatorUtils;
import cn.silver.framework.core.validate.auth.SmsGroup;
import cn.silver.framework.redis.utils.RedisUtils;
import cn.silver.framework.satoken.enums.GrantTypeEnums;
import cn.silver.framework.satoken.model.LoginUser;
import cn.silver.framework.satoken.utils.LoginHelper;
import cn.silver.framework.tenant.helper.TenantHelper;
import cn.silver.module.authority.bean.ClientBean;
import cn.silver.module.system.bean.UserBean;
import cn.silver.module.system.domain.SysUser;
import cn.silver.module.system.mapper.SysUserMapper;
import cn.silver.module.web.enums.LoginType;
import cn.silver.module.web.model.LoginModel;
import cn.silver.module.web.model.LoginResultModel;
import cn.silver.module.web.model.LoginSmsModel;
import cn.silver.module.web.service.IAuthStrategy;
import cn.silver.module.web.service.SysLoginService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 短信认证策略
 *
 * @author Silver Zhou
 */
@Slf4j
@Service("sms" + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class SmsAuthStrategy implements IAuthStrategy {

    private final SysLoginService loginService;
    private final SysUserMapper userMapper;

    @Override
    public void validate(LoginModel loginModel) {
        LoginSmsModel smsModel = loginModel.getSms();
        ValidatorUtils.validate(smsModel, SmsGroup.class);
    }

    @Override
    public LoginResultModel doLogin(ClientBean client, LoginModel loginModel) {
        LoginSmsModel smsModel = loginModel.getSms();
        String tenantId = loginModel.getTenantId();
        String mobile = smsModel.getMobile();
        String code = smsModel.getCode();

        // 通过手机号查找用户
        UserBean user = loadUserByPhonenumber(tenantId, mobile);

        loginService.checkLogin(LoginType.SMS, tenantId, user, client, () -> !validateSmsCode(tenantId, code, user, client));
        // 此处可根据登录用户的数据不同 自行创建 loginUser 属性不够用继承扩展就行了
        LoginUser loginUser = loginService.buildLoginUser(user);
        SaLoginModel model = new SaLoginModel();
        model.setDevice(client.getDeviceType());
        // 自定义分配 不同用户体系 不同 token 授权时间 不设置默认走全局 yml 配置
        // 例如: 后台用户30分钟过期 app用户1天过期
        model.setTimeout(client.getTimeout());
        model.setActiveTimeout(client.getActiveTimeout());
        model.setExtra(LoginHelper.CLIENT_KEY, client.getCode());
        // 生成token
        LoginHelper.login(loginUser, model);

        loginService.recordLogininfor(GrantTypeEnums.AUTH_SMS.getCode(), loginUser.getTenantId(), user, client, SystemResultEnums.SUCCESS.getCode(),
                MessageUtils.message("user.login.success"));

        LoginResultModel loginResultModel = new LoginResultModel();
        loginResultModel.setAccessToken(StpUtil.getTokenValue());
        loginResultModel.setExpireIn(StpUtil.getTokenTimeout());
        loginResultModel.setClientId(client.getId());
        return loginResultModel;
    }

    /**
     * 校验短信验证码
     */
    private boolean validateSmsCode(String tenantId, String smsCode, UserBean model, ClientBean client) {
        String code = RedisUtils.getCacheObject(GlobalConstants.CAPTCHA_CODE_KEY, model.getMobile());
        if (StringUtils.isBlank(code)) {
            loginService.recordLogininfor(GrantTypeEnums.AUTH_SMS.getCode(), tenantId, model, client, SystemResultEnums.FAIL.getCode(),
                    MessageUtils.message("user.jcaptcha.expire"));
            throw new CaptchaExpireException();
        }
        return code.equals(smsCode);
    }

    private UserBean loadUserByPhonenumber(String tenantId, String phonenumber) {
        SysUser user = userMapper.selectOne(new LambdaQueryWrapper<SysUser>()
                .select(SysUser::getMobile, SysUser::getStatus)
//                .eq(TenantHelper.isEnable(), SysUser::getTenantId, tenantId)
                .eq(SysUser::getMobile, phonenumber));
        if (ObjectUtil.isNull(user)) {
            log.info("登录用户：{} 不存在.", phonenumber);
            throw new UserException("user.not.exists", phonenumber);
        } else if (SystemStatusEnums.DISABLED.getCode().equals(user.getStatus())) {
            log.info("登录用户：{} 已被停用.", phonenumber);
            throw new UserException("user.blocked", phonenumber);
        }
        if (TenantHelper.isEnable()) {
            return userMapper.selectTenantUserByPhonenumber(phonenumber, tenantId);
        }
        return userMapper.selectUserByPhonenumber(phonenumber);
    }

}
