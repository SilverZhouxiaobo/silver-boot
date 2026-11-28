package cn.silver.module.oss.controller;

import cn.silver.framework.mybatis.controller.BusController;
import cn.silver.module.oss.bean.ConfigBean;
import cn.silver.module.oss.domain.OssConfig;
import cn.silver.module.oss.param.ConfigParam;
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
@RequestMapping("/oss/config")
@Tag(name = "对象存储管理-对象存储配置管理")
public class OssConfigController extends BusController<IOssConfigService, OssConfig, ConfigParam, ConfigBean> {

    @Override
    @Resource
    public void setBaseService(IOssConfigService baseService) {
        this.baseService = baseService;
        this.setCode("oss_config");
        this.setPermission("oss:config");
        this.setTitle("对象存储管理-对象存储配置管理");
    }
}
