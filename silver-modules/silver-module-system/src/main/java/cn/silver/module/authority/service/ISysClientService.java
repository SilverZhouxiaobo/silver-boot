package cn.silver.module.authority.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.authority.domain.SysClient;
import cn.silver.module.authority.bean.ClientBean;
import cn.silver.module.authority.param.ClientParam;

import java.util.List;

/**
 * 客户端管理Service接口
 *
 * @author Silver Zhou
 */
public interface ISysClientService extends IBusService<SysClient, ClientParam, ClientBean> {
    /**
     * 客户端授权信息初始化
     */
    List<String> init();
}
