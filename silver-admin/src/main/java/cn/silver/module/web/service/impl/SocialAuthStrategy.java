package cn.silver.module.web.service.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.http.Method;
import cn.silver.framework.core.enums.SystemResultEnums;
import cn.silver.framework.core.enums.SystemStatusEnums;
import cn.silver.framework.core.exception.ServiceException;
import cn.silver.framework.core.exception.user.UserException;
import cn.silver.framework.core.utils.MessageUtils;
import cn.silver.framework.core.utils.ValidatorUtils;
import cn.silver.framework.core.validate.auth.SocialGroup;
import cn.silver.framework.satoken.enums.GrantTypeEnums;
import cn.silver.framework.satoken.model.LoginUser;
import cn.silver.framework.satoken.utils.LoginHelper;
import cn.silver.framework.social.properties.SocialProperties;
import cn.silver.framework.social.utils.SocialUtils;
import cn.silver.framework.tenant.helper.TenantHelper;
import cn.silver.module.authority.bean.ClientBean;
import cn.silver.module.system.bean.SocialBean;
import cn.silver.module.system.bean.UserBean;
import cn.silver.module.system.domain.SysUser;
import cn.silver.module.system.mapper.SysUserMapper;
import cn.silver.module.system.service.ISysSocialService;
import cn.silver.module.web.model.LoginModel;
import cn.silver.module.web.model.LoginResultModel;
import cn.silver.module.web.model.LoginSocialModel;
import cn.silver.module.web.service.IAuthStrategy;
import cn.silver.module.web.service.SysLoginService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.zhyd.oauth.model.AuthResponse;
import me.zhyd.oauth.model.AuthUser;
import org.springframework.stereotype.Service;

/**
 * 第三方授权策略
 *
 * @author thiszhc is 三三
 */
@Slf4j
@Service("social" + IAuthStrategy.BASE_NAME)
@RequiredArgsConstructor
public class SocialAuthStrategy implements IAuthStrategy {

    private final SocialProperties socialProperties;
    private final ISysSocialService sysSocialService;
    private final SysUserMapper userMapper;
    private final SysLoginService loginService;


    @Override
    public void validate(LoginModel loginModel) {
        LoginSocialModel model = loginModel.getSocial();
        ValidatorUtils.validate(model, SocialGroup.class);
    }

    /**
     * 登录-第三方授权登录
     *
     * @param client     客户端信息
     * @param loginModel 登录信息
     */
    @Override
    public LoginResultModel doLogin(ClientBean client, LoginModel loginModel) {
        LoginSocialModel socialModel = loginModel.getSocial();
        AuthResponse<AuthUser> response = SocialUtils.loginAuth(socialModel.convertSocialModel(), socialProperties);
        if (!response.ok()) {
            throw new ServiceException(response.getMsg());
        }
        AuthUser authUserData = response.getData();
        if ("GITEE".equals(authUserData.getSource())) {
            // 如用户使用 gitee 登录顺手 star 给作者一点支持 拒绝白嫖
            HttpUtil.createRequest(Method.PUT, "https://gitee.com/api/v5/user/starred/dromara/RuoYi-Vue-Plus")
                    .formStr(MapUtil.of("access_token", authUserData.getToken().getAccessToken()))
                    .executeAsync();
            HttpUtil.createRequest(Method.PUT, "https://gitee.com/api/v5/user/starred/dromara/RuoYi-Cloud-Plus")
                    .formStr(MapUtil.of("access_token", authUserData.getToken().getAccessToken()))
                    .executeAsync();
        }

        SocialBean social = sysSocialService.selectById(authUserData.getSource() + authUserData.getUuid());
        if (!ObjectUtil.isNotNull(social)) {
            throw new ServiceException("你还没有绑定第三方账号，绑定后才可以登录！");
        }
        // 验证授权表里面的租户id是否包含当前租户id
        String tenantId = social.getTenantId();
        if (ObjectUtil.isNotNull(social) && StrUtil.isNotBlank(tenantId)
                && !tenantId.contains(loginModel.getTenantId())) {
            throw new ServiceException("对不起，你没有权限登录当前租户！");
        }

        // 查找用户
        UserBean user = loadUser(tenantId, social.getUserId());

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

        loginService.recordLogininfor(GrantTypeEnums.AUTH_SOCIAL.getCode(), loginUser.getTenantId(), user, client, SystemResultEnums.SUCCESS.getCode(),
                MessageUtils.message("user.login.success"));

        LoginResultModel loginResultModel = new LoginResultModel();
        loginResultModel.setAccessToken(StpUtil.getTokenValue());
        loginResultModel.setExpireIn(StpUtil.getTokenTimeout());
        loginResultModel.setClientId(client.getId());
        return loginResultModel;
    }

    private UserBean loadUser(String tenantId, String userId) {
        SysUser user = userMapper.selectOne(new LambdaQueryWrapper<SysUser>()
                .select(SysUser::getCode, SysUser::getStatus)
//                .eq(TenantHelper.isEnable(), SysUser::getTenantId, tenantId)
                .eq(SysUser::getId, userId));
        if (ObjectUtil.isNull(user)) {
            log.info("登录用户：{} 不存在.", "");
            throw new UserException("user.not.exists", "");
        } else if (SystemStatusEnums.DISABLED.getCode().equals(user.getStatus())) {
            log.info("登录用户：{} 已被停用.", "");
            throw new UserException("user.blocked", "");
        }
        if (TenantHelper.isEnable()) {
            return userMapper.selectTenantUserByUserName(user.getCode(), tenantId);
        }
        return userMapper.selectUserByUserName(user.getCode());
    }

}
