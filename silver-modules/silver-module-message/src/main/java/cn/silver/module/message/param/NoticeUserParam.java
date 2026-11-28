package cn.silver.module.message.param;

import cn.silver.framework.mybatis.param.BaseParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * @author zhouxiaobo
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "NoticeUserParam", title = "站内消息-消息接收对象查询对象")
public class NoticeUserParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "通知人")
    private String userId;
    @Schema(title = "是否已读")
    private Boolean readFlg;
}
