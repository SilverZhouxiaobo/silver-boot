package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BusServiceImpl;
import cn.silver.module.oss.bean.FileBean;
import cn.silver.module.oss.domain.OssFile;
import cn.silver.module.oss.mapper.OssFileMapper;
import cn.silver.module.oss.param.FileParam;
import cn.silver.module.oss.service.IOssFileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssFileServiceImpl extends BusServiceImpl<OssFileMapper, OssFile, FileParam, FileBean>
        implements IOssFileService {
}
