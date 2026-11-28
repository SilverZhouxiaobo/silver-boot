package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.message.bean.NoticeUserBean;
import cn.silver.module.message.domain.MsgNoticeUser;
import cn.silver.module.message.mapper.MsgNoticeUserMapper;
import cn.silver.module.message.param.NoticeUserParam;
import cn.silver.module.message.service.IMsgNoticeUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MsgNoticeUserServiceImpl extends BaseServiceImpl<MsgNoticeUserMapper, MsgNoticeUser, NoticeUserParam, NoticeUserBean> implements IMsgNoticeUserService {
}
