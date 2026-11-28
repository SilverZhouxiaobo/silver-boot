package cn.silver.module.message.service;


import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessage;
import cn.silver.module.message.param.MessageParam;

/**
 * 短消息Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgMessageService extends IBusService<MsgMessage, MessageParam, MessageBean> {

}
