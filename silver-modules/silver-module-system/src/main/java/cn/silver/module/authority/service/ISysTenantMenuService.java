package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.authority.domain.SysTenantMenu;
import cn.silver.module.authority.bean.TenantMenuBean;
import cn.silver.module.system.param.MenuParam;

public interface ISysTenantMenuService extends IBaseService<SysTenantMenu, MenuParam, TenantMenuBean> {
}
