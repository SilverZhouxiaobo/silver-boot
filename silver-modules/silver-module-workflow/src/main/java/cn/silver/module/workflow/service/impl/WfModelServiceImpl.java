package cn.silver.module.workflow.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.workflow.bean.ModelBean;
import cn.silver.module.workflow.domain.WfModel;
import cn.silver.module.workflow.mapper.WfModelMapper;
import cn.silver.module.workflow.param.ModelParam;
import cn.silver.module.workflow.service.IWfModelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WfModelServiceImpl extends BusServiceImpl<WfModelMapper, WfModel, ModelParam, ModelBean>
        implements IWfModelService {
}
