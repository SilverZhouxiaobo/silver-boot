package cn.silver.module.workflow.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.workflow.bean.ModelVariableBean;
import cn.silver.module.workflow.domain.WfModelVariable;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface WfModelVariableMapper extends BaseMapperPlus<WfModelVariable, ModelVariableBean> {
}
