package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.TreeServiceImpl;
import cn.silver.module.oss.bean.CatalogBean;
import cn.silver.module.oss.domain.OssCatalog;
import cn.silver.module.oss.mapper.OssCatalogMapper;
import cn.silver.module.oss.param.CatalogParam;
import cn.silver.module.oss.service.IOssCatalogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssCatalogServiceImpl extends TreeServiceImpl<OssCatalogMapper, OssCatalog, CatalogParam, CatalogBean>
        implements IOssCatalogService {
}
