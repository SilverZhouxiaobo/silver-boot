package cn.silver.module.message.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.message.bean.TemplateBean;
import cn.silver.module.message.domain.MsgTemplate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 短消息模板Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface MsgTemplateMapper extends BusMapperPlus<MsgTemplate, TemplateBean> {

}
