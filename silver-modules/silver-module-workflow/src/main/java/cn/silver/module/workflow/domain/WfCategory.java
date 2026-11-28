package cn.silver.module.workflow.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.domain.BusEntity;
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
@Table(name = "wf_category")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "WfCategory", title = "流程管理-流程分类信息")
public class WfCategory extends BusEntity implements Serializable {
    private static final long serialVersionUID = 1L;
}
