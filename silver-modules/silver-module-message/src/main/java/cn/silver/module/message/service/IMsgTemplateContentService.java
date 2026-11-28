package cn.silver.module.message.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplateContent;
import cn.silver.module.message.param.TemplateParam;

/**
 * 消息模板参数Service接口
 *
 * @author Silver.Zhou
 */
public interface IMsgTemplateContentService extends IBaseService<MsgTemplateContent, TemplateParam, TemplateBean> {

//    void saveMessage(String templateId, JSONObject message);
}
