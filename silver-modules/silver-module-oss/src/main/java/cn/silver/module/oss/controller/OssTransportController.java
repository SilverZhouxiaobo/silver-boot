package cn.silver.module.oss.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.oss.bean.ShareBean;
import cn.silver.module.oss.bean.TransportBean;
import cn.silver.module.oss.domain.OssShare;
import cn.silver.module.oss.domain.OssTransport;
import cn.silver.module.oss.param.ShareParam;
import cn.silver.module.oss.param.TransportParam;
import cn.silver.module.oss.service.IOssShareService;
import cn.silver.module.oss.service.IOssTransportService;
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
@RequestMapping("/oss/transport")
@Tag(name = "对象存储管理-文件传输任务管理")
public class OssTransportController extends BaseController<IOssTransportService, OssTransport, TransportParam, TransportBean> {

    @Override
    @Resource
    public void setBaseService(IOssTransportService baseService) {
        this.baseService = baseService;
        this.setCode("oss_transport");
        this.setTitle("对象存储管理-文件传输任务管理");
    }
}
