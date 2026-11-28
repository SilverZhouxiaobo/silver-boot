package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.oss.bean.ImageBean;
import cn.silver.module.oss.domain.OssImage;
import cn.silver.module.oss.mapper.OssImageMapper;
import cn.silver.module.oss.param.ImageParam;
import cn.silver.module.oss.service.IOssImageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OssImageServiceImpl extends BaseServiceImpl<OssImageMapper, OssImage, ImageParam, ImageBean>
        implements IOssImageService {
}
