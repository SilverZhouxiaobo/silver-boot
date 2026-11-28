package cn.silver.module.system.mapper;

import cn.silver.framework.core.enums.SystemStatusEnums;
import cn.silver.framework.mybatis.mapper.TreeMapperPlus;
import cn.silver.module.system.domain.SysMenu;
import cn.silver.module.system.bean.MenuBean;
import cn.silver.module.system.enums.MenuTypeEnums;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单表 数据层
 *
 * @author Silver Zhou
 */
public interface SysMenuMapper extends TreeMapperPlus<SysMenu, MenuBean> {

    /**
     * 根据用户所有权限
     *
     * @return 权限列表
     */
    List<String> selectMenuPerms();


    /**
     * 根据用户ID查询权限
     *
     * @param userId 用户ID
     * @return 权限列表
     */
    List<String> selectMenuPermsByUserId(String userId);

    /**
     * 根据角色ID查询权限
     *
     * @param roleId 角色ID
     * @return 权限列表
     */
    List<String> selectMenuPermsByRoleId(String roleId);


    /**
     * 根据用户ID查询菜单
     *
     * @param roleId 用户ID
     * @return 菜单列表
     */
    default List<MenuBean> selectMenuTreeByRoleId(String roleId) {
        LambdaQueryWrapper<SysMenu> lqw = new LambdaQueryWrapper<SysMenu>()
                .in(SysMenu::getType, MenuTypeEnums.MENU_GROUP.getCode(), MenuTypeEnums.MENU_ITEM.getCode())
                .eq(SysMenu::getStatus, SystemStatusEnums.NORMAL.getCode())
                .exists("select 1 from sys_role_menu rm where rm.menu_id = sys_menu.id and rm.role_id = {0}", roleId)
                .orderByAsc(SysMenu::getPid)
                .orderByAsc(SysMenu::getSort);
        return this.selectVoList(lqw);
    }

    /**
     * 根据角色ID查询菜单树信息
     *
     * @param roleId            角色ID
     * @return 选中菜单列表
     */
    List<String> selectMenuIdByRoleId(@Param("roleId") String roleId);

}
