package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageAttatch;
import cn.silver.module.message.param.MessageParam;

/**
 * 消息附件Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgMessageAttachService extends IBaseService<MsgMessageAttatch, MessageParam, MessageBean> {

}
