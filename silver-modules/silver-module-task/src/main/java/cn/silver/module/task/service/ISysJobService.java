package cn.silver.module.quartz.service;


import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.framework.mybatis.service.IDataService;
import cn.silver.module.quartz.bean.JobBean;
import cn.silver.module.quartz.domain.SysJob;
import cn.silver.module.quartz.param.JobParam;
import org.quartz.SchedulerException;

/**
 * 定时任务调度信息信息 服务层
 *
 * @author Silver.Zhou
 */
public interface ISysJobService extends IBusService<SysJob, JobParam, JobBean> {

    /**
     * 暂停任务
     *
     * @param job 调度信息
     * @return 结果
     */
    int pauseJob(SysJob job) throws SchedulerException;

    /**
     * 恢复任务
     *
     * @param job 调度信息
     * @return 结果
     */
    int resumeJob(SysJob job) throws SchedulerException;

    /**
     * 任务调度状态修改
     *
     * @param job 调度信息
     * @return 结果
     */
    int changeStatus(String jobId, String status) throws SchedulerException;

    /**
     * 立即运行任务
     *
     * @param job 调度信息
     * @return 结果
     */
    void run(SysJob job) throws SchedulerException;

    /**
     * 校验cron表达式是否有效
     *
     * @param cronExpression 表达式
     * @return 结果
     */
    boolean checkCronExpressionIsValid(String cronExpression);
}
