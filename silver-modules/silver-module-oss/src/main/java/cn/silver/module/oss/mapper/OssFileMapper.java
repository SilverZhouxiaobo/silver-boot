package cn.silver.module.oss.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.oss.bean.FileBean;
import cn.silver.module.oss.domain.OssFile;

/**
 * 文件上传 数据层
 *
 * @author Lion Li
 */
public interface OssFileMapper extends BusMapperPlus<OssFile, FileBean> {
}
