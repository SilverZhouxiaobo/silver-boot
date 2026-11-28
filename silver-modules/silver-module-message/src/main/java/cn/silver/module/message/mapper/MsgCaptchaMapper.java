package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.message.bean.CaptchaBean;
import cn.silver.module.message.domain.MsgCaptcha;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface MsgCaptchaMapper extends BaseMapperPlus<MsgCaptcha, CaptchaBean> {
}
