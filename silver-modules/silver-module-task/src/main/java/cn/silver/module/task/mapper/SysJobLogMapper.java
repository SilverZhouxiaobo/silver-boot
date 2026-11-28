package cn.silver.module.quartz.mapper;


import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.quartz.bean.JobLogBean;
import cn.silver.module.quartz.domain.SysJobLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 调度任务日志信息 数据层
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysJobLogMapper extends BaseMapperPlus<SysJobLog, JobLogBean> {
    /**
     * 清空任务日志
     */
    void cleanJobLog();
}
