package cn.silver.module.workflow.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.workflow.bean.ModelVariableBean;
import cn.silver.module.workflow.domain.WfModelVariable;
import cn.silver.module.workflow.mapper.WfModelVariableMapper;
import cn.silver.module.workflow.param.ModelVariableParam;
import cn.silver.module.workflow.service.IWfModelVariableService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WfModelVariableServiceImpl extends BaseServiceImpl<WfModelVariableMapper, WfModelVariable, ModelVariableParam, ModelVariableBean>
        implements IWfModelVariableService {
}
