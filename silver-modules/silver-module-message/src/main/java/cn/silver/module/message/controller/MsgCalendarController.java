package cn.silver.module.message.controller;

import cn.silver.framework.mybatis.controller.BusController;
import cn.silver.module.message.bean.CalendarBean;
import cn.silver.module.message.domain.MsgCalendar;
import cn.silver.module.message.param.CalendarParam;
import cn.silver.module.message.service.IMsgCalendarService;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zhouxiaobo
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/msg/calendar")
@Tag(name = "消息管理-日程管理")
public class MsgCalendarController extends BusController<IMsgCalendarService, MsgCalendar, CalendarParam, CalendarBean> {
    @Override
    @Resource
    public void setBaseService(IMsgCalendarService baseService) {
        this.baseService = baseService;
        this.setCode("msg:calendar");
        this.setPermission("msg:calendar");
        this.setTitle("消息管理-日程管理");
    }
}
