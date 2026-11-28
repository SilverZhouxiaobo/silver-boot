package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessage;
import org.apache.ibatis.annotations.Mapper;

/**
 * 短消息Mapper接口
 *
 * @author zhouxiaobo
 */
@Mapper
public interface MsgMessageMapper extends BusMapperPlus<MsgMessage, MessageBean> {

}
