package cn.silver.module.message.param;

import cn.silver.framework.mybatis.param.BusParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zhouxiaobo
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "ChannelParam", title = "消息管理-消息渠道配置查询对象")
public class ChannelParam extends BusParam {
}
