package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.bean.WebsiteBean;
import cn.silver.module.system.domain.SysWebsite;
import org.apache.ibatis.annotations.Mapper;

/**
 * 常用网址Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysWebsiteMapper extends BaseMapperPlus<SysWebsite, WebsiteBean> {

}
