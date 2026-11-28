package cn.silver.module.quartz.service;


import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.quartz.bean.JobLogBean;
import cn.silver.module.quartz.domain.SysJobLog;
import cn.silver.module.quartz.param.JobLogParam;

/**
 * 定时任务调度日志信息信息 服务层
 *
 * @author Silver.Zhou
 */
public interface ISysJobLogService extends IBaseService<SysJobLog, JobLogParam, JobLogBean> {


    /**
     * 清空任务日志
     */
    void cleanJobLog();
}
