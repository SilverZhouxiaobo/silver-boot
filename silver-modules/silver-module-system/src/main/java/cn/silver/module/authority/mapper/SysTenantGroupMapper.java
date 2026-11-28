package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.authority.domain.SysTenantGroup;
import cn.silver.module.authority.bean.TenantGroupBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 租户Mapper接口
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysTenantGroupMapper extends BusMapperPlus<SysTenantGroup, TenantGroupBean> {

}
