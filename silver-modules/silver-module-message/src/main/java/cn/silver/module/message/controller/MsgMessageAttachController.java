package cn.silver.module.message.controller;


import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageAttatch;
import cn.silver.module.message.param.MessageParam;
import cn.silver.module.message.service.IMsgMessageAttachService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 消息附件Controller
 *
 * @author Silver.Zhou
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/msg/message/attach")
@Tag(name = "消息管理-消息推送-消息附件信息管理")
public class MsgMessageAttachController extends BaseController<IMsgMessageAttachService, MsgMessageAttatch, MessageParam, MessageBean> {

    @Override
    @Resource
    public void setBaseService(IMsgMessageAttachService baseService) {
        this.setTitle("消息管理-消息附件信息管理");
        this.setCode("msg:message:attach");
        this.setPermission("msg:message");
        this.baseService = baseService;
    }
}
