package cn.silver.module.oss.controller;

import cn.silver.framework.mybatis.controller.BusController;
import cn.silver.framework.mybatis.controller.TreeController;
import cn.silver.module.oss.bean.CatalogBean;
import cn.silver.module.oss.bean.ConfigBean;
import cn.silver.module.oss.domain.OssCatalog;
import cn.silver.module.oss.domain.OssConfig;
import cn.silver.module.oss.param.CatalogParam;
import cn.silver.module.oss.param.ConfigParam;
import cn.silver.module.oss.service.IOssCatalogService;
import cn.silver.module.oss.service.IOssConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhouxiaobo
 */
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/oss/catalog")
@Tag(name = "对象存储管理-存储目录管理")
public class OssCatalogController extends TreeController<IOssCatalogService, OssCatalog, CatalogParam, CatalogBean> {

    @Override
    @Resource
    public void setBaseService(IOssCatalogService baseService) {
        this.baseService = baseService;
        this.setCode("oss_catalog");
        this.setPermission("oss:catalog");
        this.setTitle("对象存储管理-存储目录管理");
    }
}
