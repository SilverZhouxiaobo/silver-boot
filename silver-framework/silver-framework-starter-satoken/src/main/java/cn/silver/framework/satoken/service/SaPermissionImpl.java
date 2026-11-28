package cn.silver.framework.satoken.service;

import cn.dev33.satoken.stp.StpInterface;
import cn.silver.framework.satoken.enums.DeviceTypeEnums;
import cn.silver.framework.satoken.model.LoginUser;
import cn.silver.framework.satoken.utils.LoginHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * sa-token 权限管理实现类
 *
 * @author Lion Li
 */
public class SaPermissionImpl implements StpInterface {

    /**
     * 获取菜单权限列表
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        DeviceTypeEnums deviceTypeEnums = DeviceTypeEnums.getDeviceType(loginId.toString());
        LoginUser loginUser = LoginHelper.getLoginUser();
        if (deviceTypeEnums == DeviceTypeEnums.PC) {
            return new ArrayList<>(loginUser.getPermission());
        } else if (deviceTypeEnums == DeviceTypeEnums.APP) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }

    /**
     * 获取角色权限列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        LoginUser loginUser = LoginHelper.getLoginUser();
        DeviceTypeEnums deviceTypeEnums = DeviceTypeEnums.getDeviceType(loginId.toString());
        if (deviceTypeEnums == DeviceTypeEnums.PC) {
            return new ArrayList<>(loginUser.getRoleKeys());
        } else if (deviceTypeEnums == DeviceTypeEnums.APP) {
            // 其他端 自行根据业务编写
        }
        return new ArrayList<>();
    }
}
