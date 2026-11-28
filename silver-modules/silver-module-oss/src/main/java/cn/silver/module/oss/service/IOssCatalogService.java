package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.ITreeService;
import cn.silver.module.oss.bean.CatalogBean;
import cn.silver.module.oss.domain.OssCatalog;
import cn.silver.module.oss.param.CatalogParam;

public interface IOssCatalogService extends ITreeService<OssCatalog, CatalogParam, CatalogBean> {
}
