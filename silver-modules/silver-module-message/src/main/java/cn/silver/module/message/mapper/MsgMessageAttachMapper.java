package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageAttatch;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息附件Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface MsgMessageAttachMapper extends BaseMapperPlus<MsgMessageAttatch, MessageBean> {

}
