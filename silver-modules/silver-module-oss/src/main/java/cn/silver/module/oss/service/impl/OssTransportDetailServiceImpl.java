package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.oss.bean.TransportDetailBean;
import cn.silver.module.oss.domain.OssTransportDetail;
import cn.silver.module.oss.mapper.OssTransportDetailMapper;
import cn.silver.module.oss.param.TransportDetailParam;
import cn.silver.module.oss.service.IOssTransportDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssTransportDetailServiceImpl extends BaseServiceImpl<OssTransportDetailMapper, OssTransportDetail,
        TransportDetailParam, TransportDetailBean> implements IOssTransportDetailService {
}
