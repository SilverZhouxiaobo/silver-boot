package cn.silver.module.configuration.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.configuration.domain.SysParam;
import cn.silver.module.configuration.bean.ParamBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 参数配置 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysParamMapper extends BusMapperPlus<SysParam, ParamBean> {

}
