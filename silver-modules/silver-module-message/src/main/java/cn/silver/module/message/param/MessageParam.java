package cn.silver.module.message.param;

import cn.silver.framework.mybatis.annotation.TableField;
import cn.silver.framework.mybatis.enums.SearchEnums;
import cn.silver.framework.tenant.param.TenantParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 通知公告业务对象 sys_notice
 *
 * @author Michelle.Chung
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "MessageParam", title = "消息管理-消息通知查询对象")
public class MessageParam extends TenantParam {

    private static final long serialVersionUID = 1L;
    @Schema(title = "业务信息")
    @TableField(name = "bus_id", searchType = SearchEnums.EQ)
    private String busId;
    @Schema(title = "消息类型")
    @TableField(name = "type", searchType = SearchEnums.EQ)
    private String type;
    @Schema(title = "消息类别")
    @TableField(name = "category", searchType = SearchEnums.EQ)
    private String category;
    @Schema(title = "发送渠道")
    @TableField(name = "channel", searchType = SearchEnums.LIKE)
    private String channel;
    /**
     * 公告标题
     */
    @Schema(title = "公告标题")
    @TableField(name = "subject", searchType = SearchEnums.LIKE)
    private String subject;
    @Schema(title = "发布时间")
    @TableField(name = "publish_time", searchType = SearchEnums.LIKE)
    private Date publishTime;
}
