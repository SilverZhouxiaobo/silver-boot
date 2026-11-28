package cn.silver.module.quartz.param;

import cn.silver.framework.mybatis.param.BaseParam;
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
@Schema(name = "JobParam", title = "任务查询条件")
public class JobParam extends BusParam implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(title = "任务名称")
    private String jobName;
    @Schema(title = "任务)
    private String group;
}
