package cn.silver.module.oss.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.oss.bean.ShareBean;
import cn.silver.module.oss.bean.ShareFileBean;
import cn.silver.module.oss.domain.OssShare;
import cn.silver.module.oss.domain.OssShareFile;
import cn.silver.module.oss.param.ShareFileParam;
import cn.silver.module.oss.param.ShareParam;

/**
 * @author zhouxiaobo
 */
public interface IOssShareFileService extends IBaseService<OssShareFile, ShareFileParam, ShareFileBean> {
}
