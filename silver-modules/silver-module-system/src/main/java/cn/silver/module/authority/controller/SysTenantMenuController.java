package cn.silver.module.authority.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.authority.domain.SysTenantMenu;
import cn.silver.module.authority.bean.TenantMenuBean;
import cn.silver.module.system.param.MenuParam;
import cn.silver.module.authority.service.ISysTenantMenuService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 租户管理
 *
 * @author Silver Zhou
 */
@Validated
@RestController
@RequiredArgsConstructor
@Tag(name = "权限管理-租户管理-租户菜单管理")
@RequestMapping("/system/tenant/menu")
public class SysTenantMenuController extends BaseController<ISysTenantMenuService, SysTenantMenu, MenuParam, TenantMenuBean> {

    @Override
    @Resource
    public void setBaseService(ISysTenantMenuService baseService) {
        this.baseService = baseService;
        this.setCode("authority:tenant");
        this.setTitle("权限管理-租户管理-租户菜单管理");
    }
}
