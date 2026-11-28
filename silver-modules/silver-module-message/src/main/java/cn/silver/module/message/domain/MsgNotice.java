package cn.silver.module.message.domain;

import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.tenant.domain.TenantEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Table(name = "msg_notice")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "MsgNotice", title = "系统站内消息")
public class MsgNotice extends TenantEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 公告类型
     */
    @Schema(title = "公告类型")
    private String type;

    /**
     * 公共编号
     */
    @Schema(title = "公共编号")
    private String code;

    /**
     * 公告标题
     */
    @Schema(title = "公告标题")
    private String subject;

    /**
     * 公告内容
     */
    @Schema(title = "公告内容")
    private String content;

    /**
     * 消息类别
     */
    @Schema(title = "消息类别")
    private String category;

    /**
     * 业务主键
     */
    @Schema(title = "业务主键")
    private String busId;

    /**
     * 处理地址
     */
    @Schema(title = "处理地址")
    private String busUrl;

    /**
     * 发布时间
     */
    @Schema(title = "发布时间")
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD_HH_MM_SS)
    private Date publishTime;
}
