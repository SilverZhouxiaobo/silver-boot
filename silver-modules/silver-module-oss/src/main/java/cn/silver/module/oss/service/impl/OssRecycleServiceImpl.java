package cn.silver.module.oss.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.oss.bean.RecycleBean;
import cn.silver.module.oss.domain.OssRecycle;
import cn.silver.module.oss.mapper.OssRecycleMapper;
import cn.silver.module.oss.param.RecycleParam;
import cn.silver.module.oss.service.IOssRecycleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OssRecycleServiceImpl extends BaseServiceImpl<OssRecycleMapper, OssRecycle, RecycleParam, RecycleBean>
        implements IOssRecycleService {

}
