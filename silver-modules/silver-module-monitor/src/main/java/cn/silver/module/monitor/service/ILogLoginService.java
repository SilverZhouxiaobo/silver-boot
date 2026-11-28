package cn.silver.module.monitor.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.monitor.domain.LogLogin;
import cn.silver.module.monitor.bean.LogLoginBean;
import cn.silver.module.monitor.param.LoginParam;

/**
 * 系统访问日志情况信息 服务层
 *
 * @author Silver Zhou
 */
public interface ILogLoginService extends IBaseService<LogLogin, LoginParam, LogLoginBean> {


    /**
     * 清空系统登录日志
     */
    void cleanLogininfor(LoginParam param);
}
