package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.oss.bean.ShareBean;
import cn.silver.module.oss.domain.OssShare;
import cn.silver.module.oss.mapper.OssShareMapper;
import cn.silver.module.oss.param.ShareParam;
import cn.silver.module.oss.service.IOssShareService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssShareServiceImpl extends BaseServiceImpl<OssShareMapper, OssShare, ShareParam, ShareBean>
        implements IOssShareService {
}
