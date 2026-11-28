package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.oss.bean.ShareBean;
import cn.silver.module.oss.bean.TransportBean;
import cn.silver.module.oss.domain.OssShare;
import cn.silver.module.oss.domain.OssTransport;
import cn.silver.module.oss.param.ShareParam;
import cn.silver.module.oss.param.TransportParam;

/**
 * @author zhouxiaobo
 */
public interface IOssTransportService extends IBaseService<OssTransport, TransportParam, TransportBean> {
}
