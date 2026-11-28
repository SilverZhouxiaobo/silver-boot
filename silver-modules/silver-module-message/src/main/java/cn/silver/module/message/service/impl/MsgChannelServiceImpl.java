package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.message.bean.ChannelBean;
import cn.silver.module.message.domain.MsgChannel;
import cn.silver.module.message.mapper.MsgChannelMapper;
import cn.silver.module.message.param.ChannelParam;
import cn.silver.module.message.service.IMsgChannelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MsgChannelServiceImpl extends BusServiceImpl<MsgChannelMapper, MsgChannel, ChannelParam, ChannelBean>
        implements IMsgChannelService {
}
