package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.annotation.DataColumn;
import cn.silver.framework.mybatis.annotation.DataPermission;
import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.authority.domain.SysRole;
import cn.silver.module.authority.bean.RoleBean;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色表 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysRoleMapper extends BusMapperPlus<SysRole, RoleBean> {

    @DataPermission({
            @DataColumn(key = "deptName", value = "d.dept_id"),
            @DataColumn(key = "userName", value = "r.create_by")
    })
    Page<RoleBean> selectPageRoleList(@Param("page") Page<SysRole> page, @Param(Constants.WRAPPER) Wrapper<SysRole> queryWrapper);

    /**
     * 根据条件分页查询角色数据
     *
     * @param queryWrapper 查询条件
     * @return 角色数据集合信息
     */
    @DataPermission({
            @DataColumn(key = "deptName", value = "d.dept_id"),
            @DataColumn(key = "userName", value = "r.create_by")
    })
    List<RoleBean> selectRoleList(@Param(Constants.WRAPPER) Wrapper<SysRole> queryWrapper);

    @DataPermission({
            @DataColumn(key = "deptName", value = "d.dept_id"),
            @DataColumn(key = "userName", value = "r.create_by")
    })
    RoleBean selectRoleById(String roleId);

    /**
     * 根据用户ID查询角色
     *
     * @param userId 用户ID
     * @return 角色列表
     */
    List<RoleBean> selectRolePermissionByUserId(String userId);


    /**
     * 根据用户ID获取角色选择框列表
     *
     * @param userId 用户ID
     * @return 选中角色ID列表
     */
    List<String> selectRoleListByUserId(String userId);

    /**
     * 根据用户ID查询角色
     *
     * @param userName 用户名
     * @return 角色列表
     */
    List<RoleBean> selectRolesByUserName(String userName);

}
