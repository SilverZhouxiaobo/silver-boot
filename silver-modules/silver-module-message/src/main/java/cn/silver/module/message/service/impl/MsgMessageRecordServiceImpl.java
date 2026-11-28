package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageRecord;
import cn.silver.module.message.mapper.MsgMessageRecordMapper;
import cn.silver.module.message.param.MessageParam;
import cn.silver.module.message.service.IMsgMessageRecordService;
import org.springframework.stereotype.Service;

/**
 * 消息推送记录Service业务层处理
 *
 * @author Silver.Zhou
 */
@Service
public class MsgMessageRecordServiceImpl extends BaseServiceImpl<MsgMessageRecordMapper, MsgMessageRecord, MessageParam, MessageBean>
        implements IMsgMessageRecordService {

}
