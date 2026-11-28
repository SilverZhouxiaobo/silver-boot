package cn.silver.module.system.model;

import cn.silver.module.system.bean.UserBean;
import lombok.Data;

import java.util.Set;

/**
 * 登录用户信息
 *
 * @author Michelle.Chung
 */
@Data
public class UserInfoModel {

    /**
     * 用户基本信息
     */
    private UserBean user;

    /**
     * 角色权限
     */
    private Set<String> roles;

    /**
     * 菜单权限
     */
    private Set<String> permissions;
}
