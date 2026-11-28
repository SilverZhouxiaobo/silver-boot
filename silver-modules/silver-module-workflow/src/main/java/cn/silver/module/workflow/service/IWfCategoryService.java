package cn.silver.module.workflow.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.workflow.bean.CategoryBean;
import cn.silver.module.workflow.domain.WfCategory;
import cn.silver.module.workflow.param.CategoryParam;

/**
 * @author zhouxiaobo
 */
public interface IWfCategoryService extends IBusService<WfCategory, CategoryParam, CategoryBean> {
}
