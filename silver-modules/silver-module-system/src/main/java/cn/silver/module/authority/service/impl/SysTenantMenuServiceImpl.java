package cn.silver.module.authority.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.authority.bean.TenantMenuBean;
import cn.silver.module.authority.domain.SysTenantMenu;
import cn.silver.module.authority.mapper.SysTenantMenuMapper;
import cn.silver.module.system.param.MenuParam;
import cn.silver.module.authority.service.ISysTenantMenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SysTenantMenuServiceImpl extends BaseServiceImpl<SysTenantMenuMapper, SysTenantMenu, MenuParam, TenantMenuBean> implements ISysTenantMenuService {
}
