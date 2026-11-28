package cn.silver.module.workflow.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.workflow.bean.ModelBean;
import cn.silver.module.workflow.domain.WfModel;
import cn.silver.module.workflow.param.ModelParam;

/**
 * @author zhouxiaobo
 */
public interface IWfModelService extends IBusService<WfModel, ModelParam, ModelBean> {
}
