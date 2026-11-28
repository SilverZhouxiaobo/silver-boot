package cn.silver.module.monitor.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.monitor.domain.LogOper;
import cn.silver.module.monitor.bean.LogOperBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作日志 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface LogOperMapper extends BaseMapperPlus<LogOper, LogOperBean> {

}
