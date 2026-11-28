package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.oss.bean.FileBean;
import cn.silver.module.oss.bean.ImageBean;
import cn.silver.module.oss.domain.OssFile;
import cn.silver.module.oss.domain.OssImage;
import cn.silver.module.oss.param.FileParam;
import cn.silver.module.oss.param.ImageParam;

public interface IOssImageService extends IBaseService<OssImage, ImageParam, ImageBean> {
}
