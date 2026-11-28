package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.authority.domain.SysRoleDept;
import cn.silver.module.authority.bean.RoleBean;
import cn.silver.module.authority.bean.RoleDeptBean;
import cn.silver.module.authority.param.RoleParam;
import cn.silver.module.system.param.DeptParam;

public interface ISysRoleDeptService extends IBaseService<SysRoleDept, RoleParam, RoleDeptBean> {
    void save(RoleBean model);
}
