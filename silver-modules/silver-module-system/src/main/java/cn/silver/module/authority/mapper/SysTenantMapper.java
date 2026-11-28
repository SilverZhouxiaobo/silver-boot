package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.authority.domain.SysTenant;
import cn.silver.module.authority.bean.TenantBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 租户Mapper接口
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysTenantMapper extends BusMapperPlus<SysTenant, TenantBean> {

}
