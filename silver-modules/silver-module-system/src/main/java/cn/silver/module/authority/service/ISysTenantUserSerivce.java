package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.authority.domain.SysTenantUser;
import cn.silver.module.authority.bean.TenantUserBean;
import cn.silver.module.system.param.UserParam;

public interface ISysTenantUserSerivce extends IBaseService<SysTenantUser, UserParam, TenantUserBean> {
}
