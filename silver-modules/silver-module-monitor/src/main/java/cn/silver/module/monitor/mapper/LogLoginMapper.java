package cn.silver.module.monitor.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.monitor.domain.LogLogin;
import cn.silver.module.monitor.bean.LogLoginBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统访问日志情况信息 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface LogLoginMapper extends BaseMapperPlus<LogLogin, LogLoginBean> {

}
