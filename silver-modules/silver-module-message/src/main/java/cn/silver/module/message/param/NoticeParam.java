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
@Schema(name = "NoticeParam", title = "站内消息查询对象")
public class NoticeParam extends TenantParam {

    private static final long serialVersionUID = 1L;
    @Schema(title = "消息类型")
    @TableField(name = "type", searchType = SearchEnums.EQ)
    private String type;
    @Schema(title = "消息类别")
    @TableField(name = "category", searchType = SearchEnums.EQ)
    private String category;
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
