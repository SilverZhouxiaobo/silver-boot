package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.domain.SysUserRole;
import cn.silver.module.system.bean.UserRoleBean;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户与角色关联表 数据层
 *
 * @author Silver Zhou
 */
public interface SysUserRoleMapper extends BaseMapperPlus<SysUserRole, UserRoleBean> {

    List<String> selectUserIdsByRoleId(String roleId);

}
