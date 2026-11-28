package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.authority.domain.SysRoleMenu;
import cn.silver.module.authority.bean.RoleBean;
import cn.silver.module.authority.bean.RoleMenuBean;
import cn.silver.module.authority.param.RoleParam;
import cn.silver.module.system.param.MenuParam;

public interface ISysRoleMenuService extends IBaseService<SysRoleMenu, RoleParam, RoleMenuBean> {
    void save(RoleBean model);
}
