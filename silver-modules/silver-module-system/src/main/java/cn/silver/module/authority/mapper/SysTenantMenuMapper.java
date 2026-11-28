package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.authority.domain.SysTenantMenu;
import cn.silver.module.authority.bean.TenantMenuBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 租户Mapper接口
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysTenantMenuMapper extends BaseMapperPlus<SysTenantMenu, TenantMenuBean> {

}
