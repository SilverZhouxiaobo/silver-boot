package cn.silver.module.message.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.domain.BusEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Table(name = "msg_channel")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "MsgChannel", title = "消息渠道配置对象")
public class MsgChannel extends BusEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 渠道类型
     */
    @Schema(title = "渠道类型")
    private String type;
    /**
     * 访问地址
     */
    @Schema(title = "访问地址")
    private String endpoint;
    /**
     * 认证码
     */
    @Schema(title = "认证码")
    private String access;
    /**
     * 授权码
     */
    @Schema(title = "授权码")
    private String secret;
}
