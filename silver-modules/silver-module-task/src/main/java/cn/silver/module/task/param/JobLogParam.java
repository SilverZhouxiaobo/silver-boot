package cn.silver.module.quartz.param;

import cn.silver.framework.mybatis.param.BaseParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "JobLogParam", title = "任务日志查询条件")
public class JobLogParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "任务名称")
    private String jobId;
}
