package cn.silver.module.workflow.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 流程实例状态
 *
 * @author Silver Zhou
 */
@Data
@Schema(name = "WfProcessVo", title = "流程管理-流程实例状态")
public class WfProcessVo {

    @Schema(title = "流程实例ID")
    private String processInstanceId;

    @Schema(title = "流程定义ID")
    private String processDefinitionId;

    @Schema(title = "业务主键")
    private String businessKey;

    @Schema(title = "发起人")
    private String startUserId;

    @Schema(title = "是否已结束")
    private boolean ended;

    @Schema(title = "是否挂起")
    private boolean suspended;

    @Schema(title = "开始时间")
    private Date startTime;

    @Schema(title = "结束时间")
    private Date endTime;

    @Schema(title = "终止原因")
    private String deleteReason;
}
