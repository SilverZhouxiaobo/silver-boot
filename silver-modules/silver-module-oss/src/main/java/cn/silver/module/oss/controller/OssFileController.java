package cn.silver.module.oss.controller;

import cn.silver.framework.mybatis.controller.BusController;
import cn.silver.module.oss.bean.ConfigBean;
import cn.silver.module.oss.bean.FileBean;
import cn.silver.module.oss.domain.OssConfig;
import cn.silver.module.oss.domain.OssFile;
import cn.silver.module.oss.param.ConfigParam;
import cn.silver.module.oss.param.FileParam;
import cn.silver.module.oss.service.IOssConfigService;
import cn.silver.module.oss.service.IOssFileService;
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
@RequestMapping("/oss/file")
@Tag(name = "对象存储管理-文件信息管理")
public class OssFileController extends BusController<IOssFileService, OssFile, FileParam, FileBean> {

    @Override
    @Resource
    public void setBaseService(IOssFileService baseService) {
        this.baseService = baseService;
        this.setCode("oss_file");
        this.setPermission("oss:file");
        this.setTitle("对象存储管理-文件信息管理");
    }
}
