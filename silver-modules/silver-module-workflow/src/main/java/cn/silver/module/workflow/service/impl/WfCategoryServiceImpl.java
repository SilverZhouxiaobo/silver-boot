package cn.silver.module.workflow.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.workflow.bean.CategoryBean;
import cn.silver.module.workflow.domain.WfCategory;
import cn.silver.module.workflow.mapper.WfCategoryMapper;
import cn.silver.module.workflow.param.CategoryParam;
import cn.silver.module.workflow.service.IWfCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WfCategoryServiceImpl extends BusServiceImpl<WfCategoryMapper, WfCategory, CategoryParam, CategoryBean>
        implements IWfCategoryService {
}
