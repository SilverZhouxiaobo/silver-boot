package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.message.bean.CalendarBean;
import cn.silver.module.message.domain.MsgCalendar;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface MsgCalenderMapper extends BusMapperPlus<MsgCalendar, CalendarBean> {
}
