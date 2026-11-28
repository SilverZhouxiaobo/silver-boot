package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplateContent;
import org.apache.ibatis.annotations.Mapper;

/**
 * 消息模板参数Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface MsgTemplateContentMapper extends BaseMapperPlus<MsgTemplateContent, TemplateBean> {

}
