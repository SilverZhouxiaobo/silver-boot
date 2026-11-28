package cn.silver.module.system.listener;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.digest.BCrypt;
import cn.silver.framework.core.exception.ServiceException;
import cn.silver.framework.core.utils.SpringUtils;
import cn.silver.framework.core.utils.ValidatorUtils;
import cn.silver.framework.excel.core.ExcelListener;
import cn.silver.framework.excel.core.ExcelResult;
import cn.silver.framework.satoken.utils.LoginHelper;
import cn.silver.module.configuration.service.ParamService;
import cn.silver.module.system.bean.UserBean;
import cn.silver.module.system.domain.SysUser;
import cn.silver.module.system.model.SysUserImportVo;
import cn.silver.module.system.service.ISysUserService;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 系统用户自定义导入
 *
 * @author Lion Li
 */
@Slf4j
public class SysUserImportListener extends AnalysisEventListener<SysUserImportVo> implements ExcelListener<SysUserImportVo> {

    private final ISysUserService userService;

    private final String password;

    private final Boolean isUpdateSupport;

    private final String operUserId;

    private int successNum = 0;
    private int failureNum = 0;
    private final StringBuilder successMsg = new StringBuilder();
    private final StringBuilder failureMsg = new StringBuilder();

    public SysUserImportListener(Boolean isUpdateSupport) {
        String initPassword = SpringUtils.getBean(ParamService.class).getConfigValue("sys.user.initPassword");
        this.userService = SpringUtils.getBean(ISysUserService.class);
        this.password = BCrypt.hashpw(initPassword);
        this.isUpdateSupport = isUpdateSupport;
        this.operUserId = LoginHelper.getUserId();
    }

    @Override
    public void invoke(SysUserImportVo userVo, AnalysisContext context) {
        UserBean sysUser = this.userService.selectOne(new QueryWrapper<SysUser>().eq("code", userVo.getUserName()));
        try {
            // 验证是否存在这个用户
            if (ObjectUtil.isNull(sysUser)) {
                UserBean user = BeanUtil.toBean(userVo, UserBean.class);
                ValidatorUtils.validate(user);
                user.setPassword(password);
                user.setCreateBy(operUserId);
                userService.insert(user);
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getCode()).append(" 导入成功");
            } else if (isUpdateSupport) {
                String userId = sysUser.getId();
                UserBean user = BeanUtil.toBean(userVo, UserBean.class);
                user.setId(userId);
                ValidatorUtils.validate(user);
//                userService.checkUserAllowed(user.getId());
//                userService.checkUserDataScope(user.getId());
                user.setUpdateBy(operUserId);
                userService.update(user);
                successNum++;
                successMsg.append("<br/>").append(successNum).append("、账号 ").append(user.getName()).append(" 更新成功");
            } else {
                failureNum++;
                failureMsg.append("<br/>").append(failureNum).append("、账号 ").append(sysUser.getName()).append(" 已存在");
            }
        } catch (Exception e) {
            failureNum++;
            String msg = "<br/>" + failureNum + "、账号 " + userVo.getUserName() + " 导入失败：";
            failureMsg.append(msg).append(e.getMessage());
            log.error(msg, e);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    @Override
    public ExcelResult<SysUserImportVo> getExcelResult() {
        return new ExcelResult<>() {

            @Override
            public String getAnalysis() {
                if (failureNum > 0) {
                    failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
                    throw new ServiceException(failureMsg.toString());
                } else {
                    successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
                }
                return successMsg.toString();
            }

            @Override
            public List<SysUserImportVo> getList() {
                return null;
            }

            @Override
            public List<String> getErrorList() {
                return null;
            }
        };
    }
}
