package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.message.bean.MessageBean;
import cn.silver.module.message.domain.MsgMessageUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息接收人信息Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface MsgMessageUserMapper extends BaseMapperPlus<MsgMessageUser, MessageBean> {

}
