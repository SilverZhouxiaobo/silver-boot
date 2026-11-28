package cn.silver.module.authority.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.authority.domain.SysTenantUser;
import cn.silver.module.authority.mapper.SysTenantUserMapper;
import cn.silver.module.authority.bean.TenantUserBean;
import cn.silver.module.authority.service.ISysTenantUserSerivce;
import cn.silver.module.system.param.UserParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SysTenantUserServiceImpl extends BaseServiceImpl<SysTenantUserMapper, SysTenantUser, UserParam, TenantUserBean> implements ISysTenantUserSerivce {
}
