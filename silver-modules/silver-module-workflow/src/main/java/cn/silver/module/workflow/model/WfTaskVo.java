package cn.silver.module.workflow.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 流程待办任务
 *
 * @author Silver Zhou
 */
@Data
@Schema(name = "WfTaskVo", title = "流程管理-待办任务")
public class WfTaskVo {

    @Schema(title = "任务ID")
    private String taskId;

    @Schema(title = "任务名称")
    private String taskName;

    @Schema(title = "流程实例ID")
    private String processInstanceId;

    @Schema(title = "办理人")
    private String assignee;

    @Schema(title = "业务主键")
    private String businessKey;

    @Schema(title = "创建时间")
    private Date createTime;
}
