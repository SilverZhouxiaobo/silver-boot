package cn.silver.module.configuration.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.configuration.bean.SerialBean;
import cn.silver.module.configuration.domain.SysSerial;
import cn.silver.module.configuration.mapper.SysSerialMapper;
import cn.silver.module.configuration.param.SerialParam;
import cn.silver.module.configuration.service.ISysSerialService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysSerialServiceImpl extends BusServiceImpl<SysSerialMapper, SysSerial, SerialParam, SerialBean>
        implements ISysSerialService {
}
