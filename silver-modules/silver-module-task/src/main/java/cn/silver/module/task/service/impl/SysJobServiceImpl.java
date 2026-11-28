package cn.silver.module.quartz.service.impl;


import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.quartz.bean.JobBean;
import cn.silver.module.quartz.enums.QuartzStatusEnums;
import cn.silver.module.quartz.domain.SysJob;
import cn.silver.module.quartz.mapper.SysJobMapper;
import cn.silver.module.quartz.param.JobParam;
import cn.silver.module.quartz.service.ISysJobService;
import cn.silver.module.quartz.util.CronUtils;
import cn.silver.module.quartz.util.ScheduleUtils;
import javax.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobDataMap;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 定时任务调度信息 服务层
 *
 * @author Silver.Zhou
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysJobServiceImpl extends BusServiceImpl<SysJobMapper, SysJob, JobParam, JobBean>
        implements ISysJobService {
    private final Scheduler scheduler;

    /**
     * 项目启动时，初始化定时器 主要是防止手动修改数据库导致未同步到定时任务处理（注：不能手动修改数据库ID和任务组名，否则会导致脏数据）
     */
    @PostConstruct
    public void init() {
        List<SysJob> jobList;
        try {
            jobList = baseMapper.selectList();
        } catch (Exception e) {
            log.error("读取定时任务列表失败，跳过任务初始化", e);
            return;
        }
        if (jobList == null) {
            return;
        }
        for (SysJob job : jobList) {
            try {
                ScheduleUtils.createScheduleJob(scheduler, job);
            } catch (Exception e) {
                log.error("初始化定时任务失败，任务ID：{}", job.getId(), e);
            }
        }
    }

    /**
     * 暂停任务
     *
     * @param job 调度信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public int pauseJob(SysJob job) throws SchedulerException {
        String jobId = job.getId();
        String jobGroup = job.getGroup();
        job.setStatus(QuartzStatusEnums.QUARTZ_PAUSE.getCode());
        int rows = baseMapper.updateById(job);
        if (rows > 0) {
            scheduler.pauseJob(ScheduleUtils.getJobKey(jobId, jobGroup));
        }
        return rows;
    }

    /**
     * 恢复任务
     *
     * @param job 调度信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public int resumeJob(SysJob job) throws SchedulerException {
        String jobId = job.getId();
        String jobGroup = job.getGroup();
        job.setStatus(QuartzStatusEnums.QUARTZ_NORMAL.getCode());
        int rows = baseMapper.updateById(job);
        if (rows > 0) {
            scheduler.resumeJob(ScheduleUtils.getJobKey(jobId, jobGroup));
        }
        return rows;
    }

    /**
     * 任务调度状态修
     *
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public int changeStatus(String jobId, String status) throws SchedulerException {
        int rows = 0;
        SysJob job = baseMapper.selectById(jobId);
        if (QuartzStatusEnums.QUARTZ_NORMAL.getCode().equals(status)) {
            rows = this.resumeJob(job);
        } else if (QuartzStatusEnums.QUARTZ_PAUSE.getCode().equals(status)) {
            rows = this.pauseJob(job);
        }
        return rows;
    }

    /**
     * 立即运行任务
     *
     * @param job 调度信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public void run(SysJob job) throws SchedulerException {
        String jobId = job.getId();
        String jobGroup = job.getGroup();
        SysJob properties = this.baseMapper.selectById(job.getId());
        // 参数
        JobDataMap dataMap = new JobDataMap();
        dataMap.put(ScheduleUtils.TASK_PROPERTIES, properties);
        scheduler.triggerJob(ScheduleUtils.getJobKey(jobId, jobGroup), dataMap);
    }

    /**
     * 校验cron表达式是否有效
     *
     * @param cronExpression 表达式
     *
     * @return 结果
     */
    @Override
    public boolean checkCronExpressionIsValid(String cronExpression) {
        return CronUtils.isValid(cronExpression);
    }
}
