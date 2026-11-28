package cn.silver.module.message.controller;

import cn.silver.framework.mybatis.controller.BaseController;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageUser;
import cn.silver.module.message.param.MessageParam;
import cn.silver.module.message.service.IMsgMessageUserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 消息接收人信息Controller
 *
 * @author Silver.Zhou
 */

@RestController
@RequiredArgsConstructor
@Tag(name = "消息接收人信息")
@RequestMapping("/msg/message/user")
public class MsgMessageUserController extends BaseController<IMsgMessageUserService, MsgMessageUser, MessageParam, MessageBean> {

    @Override
    @Resource
    public void setBaseService(IMsgMessageUserService baseService) {
        this.setCode("msg:message:user");
        this.setPermission("msg:message");
        this.setTitle("消息管理-消息推送管理=收件人管理");
        this.baseService = baseService;
    }
}
