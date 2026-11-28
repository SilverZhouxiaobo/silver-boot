package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.authority.domain.SysRoleMenu;
import cn.silver.module.authority.bean.RoleMenuBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色与菜单关联表 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysRoleMenuMapper extends BaseMapperPlus<SysRoleMenu, RoleMenuBean> {

}
