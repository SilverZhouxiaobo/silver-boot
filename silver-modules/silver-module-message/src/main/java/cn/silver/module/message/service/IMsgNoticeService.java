package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.message.bean.NoticeBean;
import cn.silver.module.message.domain.MsgNotice;
import cn.silver.module.message.param.NoticeParam;

/**
 * 公告 服务层
 *
 * @author Lion Li
 */
public interface IMsgNoticeService extends IBusService<MsgNotice, NoticeParam, NoticeBean> {

    void init();
}
