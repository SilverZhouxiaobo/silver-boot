package cn.silver.module.workflow.param;

import cn.silver.framework.mybatis.param.BusParam;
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
@EqualsAndHashCode(callSuper = true)
@Schema(name = "ModelParam",title = "流程管理-流程模型管理查询对象")
public class ModelParam extends BusParam implements Serializable {
    private static final long serialVersionUID = 1L;
}
