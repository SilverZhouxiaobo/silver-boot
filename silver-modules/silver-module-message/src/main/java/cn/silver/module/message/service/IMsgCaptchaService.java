package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.message.bean.CaptchaBean;
import cn.silver.module.message.domain.MsgCaptcha;
import cn.silver.module.message.param.CaptchaParam;

/**
 * @author zhouxiaobo
 */
public interface IMsgCaptchaService extends IBaseService<MsgCaptcha, CaptchaParam, CaptchaBean> {
}
