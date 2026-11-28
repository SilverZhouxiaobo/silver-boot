package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageUser;
import cn.silver.module.message.param.MessageParam;

/**
 * 消息接收人信息Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgMessageUserService extends IBaseService<MsgMessageUser, MessageParam, MessageBean> {

//    void updateReceiverStatus(SysMsgReceiver receiver, String status);

    /**
     *  消息重试推送
     * @param id
     */
//    void reSend(String id);
}
