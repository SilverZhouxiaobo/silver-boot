package cn.silver.module.workflow.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.workflow.bean.ModelVariableBean;
import cn.silver.module.workflow.domain.WfModelVariable;
import cn.silver.module.workflow.param.ModelVariableParam;

/**
 * @author zhouxiaobo
 */
public interface IWfModelVariableService extends IBaseService<WfModelVariable, ModelVariableParam, ModelVariableBean> {
}
