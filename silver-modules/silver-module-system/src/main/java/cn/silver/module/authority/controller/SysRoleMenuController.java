package cn.silver.module.authority.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.authority.bean.RoleMenuBean;
import cn.silver.module.authority.domain.SysRoleMenu;
import cn.silver.module.authority.param.RoleParam;
import cn.silver.module.authority.service.ISysRoleMenuService;
import cn.silver.module.authority.service.ISysRoleService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@Tag(name = "权限管理-角色管理-操作权限管理")
@RequestMapping("/system/role/menu")
public class SysRoleMenuController extends BaseController<ISysRoleMenuService, SysRoleMenu, RoleParam, RoleMenuBean> {
    @Override
    @Resource
    public void setBaseService(ISysRoleMenuService baseService) {
        this.baseService = baseService;
        this.setTitle("权限管理-角色管理-操作权限管理");
        this.setCode("authority:role");
        this.setPermission("authority:role");
    }
}
