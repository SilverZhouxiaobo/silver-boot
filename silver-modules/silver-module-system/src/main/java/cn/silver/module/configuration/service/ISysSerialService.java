package cn.silver.module.configuration.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.configuration.bean.SerialBean;
import cn.silver.module.configuration.domain.SysSerial;
import cn.silver.module.configuration.param.SerialParam;

/**
 * @author zhouxiaobo
 */
public interface ISysSerialService extends IBusService<SysSerial, SerialParam, SerialBean> {
}
