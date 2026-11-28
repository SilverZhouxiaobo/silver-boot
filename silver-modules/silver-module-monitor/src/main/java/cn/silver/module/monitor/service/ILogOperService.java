package cn.silver.module.monitor.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.monitor.domain.LogOper;
import cn.silver.module.monitor.bean.LogOperBean;
import cn.silver.module.monitor.param.OperParam;

/**
 * 操作日志 服务层
 *
 * @author Silver Zhou
 */
public interface ILogOperService extends IBaseService<LogOper, OperParam, LogOperBean> {

    /**
     * 清空操作日志
     */
    void cleanOperLog();
}
