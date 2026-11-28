package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageRecord;
import cn.silver.module.message.param.MessageParam;

/**
 * 消息推送记录Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgMessageRecordService extends IBaseService<MsgMessageRecord, MessageParam, MessageBean> {

}
