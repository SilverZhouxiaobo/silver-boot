package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageAttatch;
import cn.silver.module.message.mapper.MsgMessageAttachMapper;
import cn.silver.module.message.param.MessageParam;
import cn.silver.module.message.service.IMsgMessageAttachService;
import org.springframework.stereotype.Service;

/**
 * 消息附件Service业务层处理
 *
 * @author Silver.Zhou
 */
@Service
public class MsgMessageAttachServiceImpl extends BaseServiceImpl<MsgMessageAttachMapper, MsgMessageAttatch, MessageParam, MessageBean>
        implements IMsgMessageAttachService {

}
