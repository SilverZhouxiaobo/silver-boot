package cn.silver.module.workflow.service.impl;

import cn.silver.framework.core.exception.ServiceException;
import cn.silver.module.workflow.domain.WfModel;
import cn.silver.module.workflow.mapper.WfModelMapper;
import cn.silver.module.workflow.model.WfProcessVo;
import cn.silver.module.workflow.model.WfTaskVo;
import cn.silver.module.workflow.service.IWfEngineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.HistoryService;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.engine.repository.Deployment;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Flowable 流程引擎基础实现
 *
 * @author Silver Zhou
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WfEngineServiceImpl implements IWfEngineService {

    private final RepositoryService repositoryService;
    private final RuntimeService runtimeService;
    private final TaskService taskService;
    private final HistoryService historyService;
    private final WfModelMapper wfModelMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String deploy(String modelId) {
        WfModel model = wfModelMapper.selectById(modelId);
        if (model == null) {
            throw new ServiceException("流程模型不存在");
        }
        if (model.getBpmnXml() == null || model.getBpmnXml().trim().isEmpty()) {
            throw new ServiceException("流程模型尚未配置BPMN XML");
        }
        Deployment deployment = repositoryService.createDeployment()
            .key(modelId)
            .name(model.getType() + "-" + modelId)
            .addString(modelId + ".bpmn20.xml", model.getBpmnXml())
            .deploy();
        model.setPublishId(deployment.getId());
        model.setPublishTime(new java.util.Date());
        wfModelMapper.updateById(model);
        return deployment.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String start(String processKey, String businessKey, Map<String, Object> variables) {
        ProcessInstance instance = runtimeService.startProcessInstanceByKey(
            processKey, businessKey, variables == null ? Collections.<String, Object>emptyMap() : variables);
        return instance.getId();
    }

    @Override
    public List<WfTaskVo> todo(String assignee) {
        List<Task> tasks = taskService.createTaskQuery()
            .taskAssignee(assignee)
            .active()
            .orderByTaskCreateTime().desc()
            .list();
        List<WfTaskVo> result = new ArrayList<>();
        for (Task task : tasks) {
            WfTaskVo vo = new WfTaskVo();
            vo.setTaskId(task.getId());
            vo.setTaskName(task.getName());
            vo.setProcessInstanceId(task.getProcessInstanceId());
            vo.setAssignee(task.getAssignee());
            vo.setCreateTime(task.getCreateTime());
            ProcessInstance instance = runtimeService.createProcessInstanceQuery()
                .processInstanceId(task.getProcessInstanceId()).singleResult();
            if (instance != null) {
                vo.setBusinessKey(instance.getBusinessKey());
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void complete(String taskId, Map<String, Object> variables) {
        if (taskService.createTaskQuery().taskId(taskId).singleResult() == null) {
            throw new ServiceException("待办任务不存在或已办理");
        }
        taskService.complete(taskId, variables == null ? Collections.<String, Object>emptyMap() : variables);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancel(String processInstanceId, String reason) {
        ProcessInstance instance = runtimeService.createProcessInstanceQuery()
            .processInstanceId(processInstanceId).singleResult();
        if (instance == null) {
            throw new ServiceException("流程实例不存在或已结束");
        }
        runtimeService.deleteProcessInstance(processInstanceId, reason);
    }

    @Override
    public WfProcessVo status(String processInstanceId) {
        WfProcessVo vo = new WfProcessVo();
        ProcessInstance instance = runtimeService.createProcessInstanceQuery()
            .processInstanceId(processInstanceId).singleResult();
        if (instance != null) {
            vo.setProcessInstanceId(instance.getId());
            vo.setProcessDefinitionId(instance.getProcessDefinitionId());
            vo.setBusinessKey(instance.getBusinessKey());
            vo.setStartUserId(instance.getStartUserId());
            vo.setStartTime(instance.getStartTime());
            vo.setEnded(false);
            vo.setSuspended(instance.isSuspended());
            return vo;
        }
        org.flowable.engine.history.HistoricProcessInstance history = historyService
            .createHistoricProcessInstanceQuery().processInstanceId(processInstanceId).singleResult();
        if (history == null) {
            throw new ServiceException("流程实例不存在");
        }
        vo.setProcessInstanceId(history.getId());
        vo.setProcessDefinitionId(history.getProcessDefinitionId());
        vo.setBusinessKey(history.getBusinessKey());
        vo.setStartUserId(history.getStartUserId());
        vo.setStartTime(history.getStartTime());
        vo.setEndTime(history.getEndTime());
        vo.setDeleteReason(history.getDeleteReason());
        vo.setEnded(true);
        return vo;
    }
}
