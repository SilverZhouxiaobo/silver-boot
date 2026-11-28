package cn.silver.module.system.service;


import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.system.bean.WebsiteBean;
import cn.silver.module.system.domain.SysWebsite;
import cn.silver.module.system.param.WebsiteParam;

import java.util.Collection;

/**
 * 常用网址Service接口
 *
 * @author Silver.Zhou
 */
public interface ISysWebsiteService extends IBaseService<SysWebsite, WebsiteParam, WebsiteBean> {

    void initWebsite(String userId);

    void deleteByUserId(Collection<String> userIds);
}
