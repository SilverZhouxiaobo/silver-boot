package cn.silver.module.workflow.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.workflow.bean.ModelVariableBean;
import cn.silver.module.workflow.domain.WfModelVariable;
import cn.silver.module.workflow.param.ModelVariableParam;
import cn.silver.module.workflow.service.IWfModelVariableService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhouxiaobo
 */
@Validated
@RestController
@RequiredArgsConstructor
@Tag(name = "流程管理-流程模型管理-模型变量管理")
@RequestMapping("/workflow/model/variable")
public class WfModelVariableController extends BaseController<IWfModelVariableService, WfModelVariable, ModelVariableParam, ModelVariableBean> {

    @Override
    @Resource
    public void setBaseService(IWfModelVariableService baseService) {
        this.setTitle("流程管理-流程模型管理-模型变量管理");
        this.setCode("workflow:model_variable");
        this.setPermission("workflow:model");
        this.baseService = baseService;
    }
}
