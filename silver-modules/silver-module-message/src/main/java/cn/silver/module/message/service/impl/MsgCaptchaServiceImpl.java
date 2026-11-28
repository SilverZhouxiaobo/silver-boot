package cn.silver.module.message.service.impl;

import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.message.bean.CaptchaBean;
import cn.silver.module.message.domain.MsgCaptcha;
import cn.silver.module.message.mapper.MsgCaptchaMapper;
import cn.silver.module.message.param.CaptchaParam;
import cn.silver.module.message.service.IMsgCaptchaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author zhouxiaobo
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MsgCaptchaServiceImpl extends BaseServiceImpl<MsgCaptchaMapper, MsgCaptcha, CaptchaParam, CaptchaBean>
        implements IMsgCaptchaService {

}
