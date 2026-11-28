package cn.silver.module.workflow.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.workflow.bean.ModelBean;
import cn.silver.module.workflow.domain.WfModel;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface WfModelMapper extends BusMapperPlus<WfModel, ModelBean> {
}
