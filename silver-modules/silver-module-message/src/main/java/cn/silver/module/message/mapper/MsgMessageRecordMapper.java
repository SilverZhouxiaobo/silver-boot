package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息推送记录Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface MsgMessageRecordMapper extends BaseMapperPlus<MsgMessageRecord, MessageBean> {

}