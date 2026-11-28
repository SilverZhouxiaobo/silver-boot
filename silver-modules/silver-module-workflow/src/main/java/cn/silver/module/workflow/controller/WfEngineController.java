package cn.silver.module.workflow.controller;

import cn.silver.framework.openapi.model.Result;
import cn.silver.module.workflow.model.WfProcessVo;
import cn.silver.module.workflow.model.WfTaskVo;
import cn.silver.module.workflow.service.IWfEngineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 流程引擎基础接口
 *
 * @author Silver Zhou
 */
@Validated
@RestController
@RequiredArgsConstructor
@Tag(name = "流程管理-流程引擎")
@RequestMapping("/workflow/engine")
public class WfEngineController {

    private final IWfEngineService engineService;

    @Operation(summary = "部署流程模型")
    @PostMapping("/deploy/{modelId}")
    public Result<String> deploy(@PathVariable String modelId) {
        return Result.ok(engineService.deploy(modelId));
    }

    @Operation(summary = "发起流程")
    @PostMapping("/start/{processKey}")
    public Result<String> start(@PathVariable String processKey,
                                @RequestParam(required = false) String businessKey,
                                @RequestBody(required = false) Map<String, Object> variables) {
        return Result.ok(engineService.start(processKey, businessKey, variables));
    }

    @Operation(summary = "查询待办任务")
    @GetMapping("/todo")
    public Result<List<WfTaskVo>> todo(@RequestParam String assignee) {
        return Result.ok(engineService.todo(assignee));
    }

    @Operation(summary = "办理任务")
    @PostMapping("/complete/{taskId}")
    public Result<Void> complete(@PathVariable String taskId,
                                 @RequestBody(required = false) Map<String, Object> variables) {
        engineService.complete(taskId, variables);
        return Result.ok();
    }

    @Operation(summary = "终止流程实例")
    @PostMapping("/cancel/{processInstanceId}")
    public Result<Void> cancel(@PathVariable String processInstanceId,
                               @RequestParam(required = false) String reason) {
        engineService.cancel(processInstanceId, reason);
        return Result.ok();
    }

    @Operation(summary = "查询流程实例状态")
    @GetMapping("/status/{processInstanceId}")
    public Result<WfProcessVo> status(@PathVariable String processInstanceId) {
        return Result.ok(engineService.status(processInstanceId));
    }
}
