package cn.silver.module.system.controller;

import cn.silver.framework.mybatis.controller.TreeController;
import cn.silver.module.system.domain.SysDept;
import cn.silver.module.system.bean.DeptBean;
import cn.silver.module.system.param.DeptParam;
import cn.silver.module.system.service.ISysDeptService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 部门信息
 *
 * @author Silver Zhou
 */
@Validated
@RestController
@RequiredArgsConstructor
@Tag(name = "系统管理-组织管理")
@RequestMapping("/system/dept")
public class SysDeptController extends TreeController<ISysDeptService, SysDept, DeptParam, DeptBean> {

    @Override
    @Resource
    public void setBaseService(ISysDeptService baseService) {
        this.setCode("system:dept");
        this.setTitle("系统管理-组织管理");
        this.baseService = baseService;
    }
}
