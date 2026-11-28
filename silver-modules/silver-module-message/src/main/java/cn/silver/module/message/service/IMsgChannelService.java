package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.message.bean.ChannelBean;
import cn.silver.module.message.domain.MsgChannel;
import cn.silver.module.message.param.ChannelParam;

/**
 * @author zhouxiaobo
 */
public interface IMsgChannelService extends IBusService<MsgChannel, ChannelParam, ChannelBean> {
}
