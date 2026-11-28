package cn.silver.module.message.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Table(name = "msg_template_content")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "MsgTemplateContent", title = "系统消息模板-消息内容表")
public class MsgTemplateContent extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 发送渠道
     */
    @Schema(title = "发送渠道")
    private String channel;
    /**
     * 模板标题
     */
    @Schema(title = "模板标题")
    private String subject;
    /**
     * 消息内容
     */
    @Schema(title = "消息内容")
    private String content;
    /**
     * 模板id
     */
    @Schema(title = "模板id")
    private String templateId;
}
