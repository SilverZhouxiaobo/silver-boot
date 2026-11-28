package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.authority.domain.SysClient;
import cn.silver.module.authority.bean.ClientBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 授权管理Mapper接口
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysClientMapper extends BusMapperPlus<SysClient, ClientBean> {

}
