package cn.silver.module.authority.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.authority.bean.RoleDeptBean;
import cn.silver.module.authority.domain.SysRoleDept;
import cn.silver.module.authority.param.RoleParam;
import cn.silver.module.authority.service.ISysRoleDeptService;
import cn.silver.module.authority.service.ISysRoleMenuService;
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
@Tag(name = "权限管理-角色管理-数据权限管理")
@RequestMapping("/system/role/dept")
public class SysRoleDeptController extends BaseController<ISysRoleDeptService, SysRoleDept, RoleParam, RoleDeptBean> {
    @Override
    @Resource
    public void setBaseService(ISysRoleDeptService baseService) {
        this.baseService = baseService;
        this.setTitle("权限管理-角色管理-操作权限管理");
        this.setCode("authority:role");
        this.setPermission("authority:role");
    }
}
