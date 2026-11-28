package cn.silver.module.message.controller;


import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplateParam;
import cn.silver.module.message.param.TemplateParam;
import cn.silver.module.message.service.IMsgTemplateParamService;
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
@RequestMapping("/msg/template/param")
@Tag(name = "消息管理-消息模板管理-模板参数管理")
public class MsgTemplateParamController extends BaseController<IMsgTemplateParamService, MsgTemplateParam, TemplateParam, TemplateBean> {

    @Override
    @Resource
    public void setBaseService(IMsgTemplateParamService baseService) {
        this.setCode("msg:template");
        this.setTitle("消息管理-消息模板管理-模板参数管理");
        this.baseService = baseService;
    }
}
