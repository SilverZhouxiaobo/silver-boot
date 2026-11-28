package cn.silver.module.oss.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.oss.bean.RecycleBean;
import cn.silver.module.oss.bean.ShareBean;
import cn.silver.module.oss.domain.OssRecycle;
import cn.silver.module.oss.domain.OssShare;
import cn.silver.module.oss.param.RecycleParam;
import cn.silver.module.oss.param.ShareParam;
import cn.silver.module.oss.service.IOssRecycleService;
import cn.silver.module.oss.service.IOssShareService;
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
@RequestMapping("/oss/share")
@Tag(name = "对象存储管理-文件分享信息管理")
public class OssShareController extends BaseController<IOssShareService, OssShare, ShareParam, ShareBean> {

    @Override
    @Resource
    public void setBaseService(IOssShareService baseService) {
        this.baseService = baseService;
        this.setCode("oss_share");
        this.setPermission("oss:share");
        this.setTitle("对象存储管理-文件分享信息管理");
    }
}
