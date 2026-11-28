package cn.silver.module.quartz.mapper;


import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.quartz.bean.JobBean;
import cn.silver.module.quartz.domain.SysJob;
import org.apache.ibatis.annotations.Mapper;

/**
 * 调度任务信息 数据层
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysJobMapper extends BusMapperPlus<SysJob, JobBean> {

}
