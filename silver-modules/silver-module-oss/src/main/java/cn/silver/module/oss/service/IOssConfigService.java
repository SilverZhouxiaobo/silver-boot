package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.oss.bean.ConfigBean;
import cn.silver.module.oss.domain.OssConfig;
import cn.silver.module.oss.param.ConfigParam;

/**
 * @author zhouxiaobo
 */
public interface IOssConfigService extends IBusService<OssConfig, ConfigParam, ConfigBean> {

    void init();
}
