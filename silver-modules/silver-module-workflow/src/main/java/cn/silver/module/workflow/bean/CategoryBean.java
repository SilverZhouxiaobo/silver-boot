package cn.silver.module.workflow.bean;

import cn.silver.framework.mybatis.bean.BusBean;
import cn.silver.module.workflow.domain.WfCategory;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = WfCategory.class)
@Schema(name = "CategoryBean", title = "流程管理-流程分类信息管理对象")
public class CategoryBean extends BusBean implements Serializable {
    private static final long serialVersionUID = 1L;
}
