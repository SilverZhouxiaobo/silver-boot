package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.message.bean.ChannelBean;
import cn.silver.module.message.domain.MsgChannel;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface MsgChannelMapper extends BusMapperPlus<MsgChannel, ChannelBean> {
}
