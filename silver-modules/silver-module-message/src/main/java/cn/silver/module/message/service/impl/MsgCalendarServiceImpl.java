package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.message.bean.CalendarBean;
import cn.silver.module.message.domain.MsgCalendar;
import cn.silver.module.message.mapper.MsgCalenderMapper;
import cn.silver.module.message.param.CalendarParam;
import cn.silver.module.message.service.IMsgCalendarService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MsgCalendarServiceImpl extends BusServiceImpl<MsgCalenderMapper, MsgCalendar, CalendarParam, CalendarBean>
        implements IMsgCalendarService {
}
