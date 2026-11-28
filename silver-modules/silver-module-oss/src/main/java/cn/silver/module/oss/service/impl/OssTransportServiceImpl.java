package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.oss.bean.TransportBean;
import cn.silver.module.oss.domain.OssTransport;
import cn.silver.module.oss.mapper.OssTransportMapper;
import cn.silver.module.oss.param.TransportParam;
import cn.silver.module.oss.service.IOssTransportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssTransportServiceImpl extends BaseServiceImpl<OssTransportMapper, OssTransport, TransportParam, TransportBean>
        implements IOssTransportService {
}
