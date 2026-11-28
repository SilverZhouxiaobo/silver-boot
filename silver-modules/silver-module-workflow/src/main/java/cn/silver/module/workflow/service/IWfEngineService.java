package cn.silver.module.workflow.service;

import cn.silver.module.workflow.model.WfProcessVo;
import cn.silver.module.workflow.model.WfTaskVo;

import java.util.List;
import java.util.Map;

/**
 * 流程引擎基础服务：部署、发起、办理、查询与终止
 *
 * @author Silver Zhou
 */
public interface IWfEngineService {

    /**
     * 根据流程模型ID部署流程定义
     *
     * @param modelId 流程模型ID
     * @return 部署ID
     */
    String deploy(String modelId);

    /**
     * 发起流程实例
     *
     * @param processKey 流程定义key
     * @param businessKey 业务主键
     * @param variables 流程变量
     * @return 流程实例ID
     */
    String start(String processKey, String businessKey, Map<String, Object> variables);

    /**
     * 查询指定办理人的待办任务
     *
     * @param assignee 办理人账号
     * @return 待办任务列表
     */
    List<WfTaskVo> todo(String assignee);

    /**
     * 办理任务
     *
     * @param taskId 任务ID
     * @param variables 流程变量
     */
    void complete(String taskId, Map<String, Object> variables);

    /**
     * 终止流程实例
     *
     * @param processInstanceId 流程实例ID
     * @param reason 终止原因
     */
    void cancel(String processInstanceId, String reason);

    /**
     * 查询流程实例状态
     *
     * @param processInstanceId 流程实例ID
     * @return 流程状态
     */
    WfProcessVo status(String processInstanceId);
}
