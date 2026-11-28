package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.authority.domain.SysTenantGroup;
import cn.silver.module.authority.bean.TenantGroupBean;
import cn.silver.module.authority.param.TenantGroupParam;

public interface ISysTenantGroupService extends IBusService<SysTenantGroup, TenantGroupParam, TenantGroupBean> {
}
