package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.oss.bean.FileBean;
import cn.silver.module.oss.domain.OssFile;
import cn.silver.module.oss.param.FileParam;

public interface IOssFileService extends IBusService<OssFile, FileParam, FileBean> {
}
