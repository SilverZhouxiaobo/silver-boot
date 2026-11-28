package cn.silver.module.message.service;


import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplate;
import cn.silver.module.message.param.TemplateParam;

/**
 * 短消息模板Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgTemplateService extends IBusService<MsgTemplate, TemplateParam, TemplateBean> {

}
