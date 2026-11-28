package cn.silver.module.message.bean;

import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.message.domain.MsgNoticeUser;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;


/**
 * 通知公告视图对象 sys_notice
 *
 * @author Michelle.Chung
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = MsgNoticeUser.class)
@Schema(name = "MsgNoticeUser", title = "消息管理-站内消息-用户消息对象")
public class NoticeUserBean extends BaseBean implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 通知主键
     */
    @Schema(title = "通知主键")
    private String noticeId;
    /**
     * 接收人
     */
    @Schema(title = "接收人")
    private String userId;
    /**
     * 是否已读
     */
    @Schema(title = "是否已读")
    private String readFlg;
    /**
     * 创建时间
     */
    @Schema(title = "已读时间")
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD_HH_MM_SS)
    private Date readTime;
}
