package cn.silver.module.message.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplateContent;
import cn.silver.module.message.param.TemplateParam;
import cn.silver.module.message.service.IMsgTemplateContentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 消息模板参数Controller
 *
 * @author Silver.Zhou
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/msg/template/content")
@Tag(name = "消息管理-消息模板管理-模板内容管理")
public class MsgTemplateContentController extends BaseController<IMsgTemplateContentService, MsgTemplateContent, TemplateParam, TemplateBean> {

    @Override
    @Resource
    public void setBaseService(IMsgTemplateContentService baseService) {
        this.setCode("msg:template");
        this.setTitle("消息管理-消息模板管理-模板参数管理");
        this.baseService = baseService;
    }
}
