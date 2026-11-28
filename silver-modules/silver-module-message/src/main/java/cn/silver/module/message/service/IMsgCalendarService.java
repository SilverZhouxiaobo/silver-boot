package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.message.bean.CalendarBean;
import cn.silver.module.message.domain.MsgCalendar;
import cn.silver.module.message.param.CalendarParam;

/**
 * @author zhouxiaobo
 */
public interface IMsgCalendarService extends IBusService<MsgCalendar, CalendarParam, CalendarBean> {
}
