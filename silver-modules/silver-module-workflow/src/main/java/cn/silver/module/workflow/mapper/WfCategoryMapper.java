package cn.silver.module.workflow.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.workflow.bean.CategoryBean;
import cn.silver.module.workflow.domain.WfCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface WfCategoryMapper extends BusMapperPlus<WfCategory, CategoryBean> {
}
