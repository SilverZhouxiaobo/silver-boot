package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IDataService;
import cn.silver.module.authority.domain.SysRole;
import cn.silver.module.authority.bean.RoleBean;
import cn.silver.module.authority.param.RoleParam;

import java.util.Set;

/**
 * 角色业务层
 *
 * @author Silver Zhou
 */
public interface ISysRoleService extends IDataService<SysRole, RoleParam, RoleBean> {
    /**
     * 角色信息初始化，系统启动时调用，用来初始化基础的角色信息
     *
     * @return
     */
    String init();



    /**
     * 校验角色是否允许操作
     *
     * @param role 角色信息
     */
    void checkRoleAllowed(RoleBean role);

    /**
     * 通过角色ID查询角色使用数量
     *
     * @param roleId 角色ID
     * @return 结果
     */
    long countUserRoleByRoleId(String roleId);


    void cleanOnlineUserByRole(String roleId);
}
