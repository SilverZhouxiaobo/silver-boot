package cn.silver.module.authority.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.authority.domain.SysTenantGroup;
import cn.silver.module.authority.mapper.SysTenantGroupMapper;
import cn.silver.module.authority.bean.TenantGroupBean;
import cn.silver.module.authority.param.TenantGroupParam;
import cn.silver.module.authority.service.ISysTenantGroupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysTenantGroupServiceImpl extends BusServiceImpl<SysTenantGroupMapper, SysTenantGroup, TenantGroupParam, TenantGroupBean> implements ISysTenantGroupService {
}
