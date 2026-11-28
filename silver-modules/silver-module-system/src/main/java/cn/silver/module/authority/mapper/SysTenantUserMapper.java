package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.authority.domain.SysTenantUser;
import cn.silver.module.authority.bean.TenantUserBean;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysTenantUserMapper extends BaseMapperPlus<SysTenantUser, TenantUserBean> {
}
