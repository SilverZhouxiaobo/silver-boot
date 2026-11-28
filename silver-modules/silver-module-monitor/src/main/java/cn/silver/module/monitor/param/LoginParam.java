package cn.silver.module.monitor.param;

import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.mybatis.annotation.TableField;
import cn.silver.framework.mybatis.enums.SearchEnums;
import cn.silver.framework.mybatis.param.BaseParam;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 系统访问记录业务对象 sys_logininfor
 *
 * @author Michelle.Chung
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "LoginParam", title = "登录日志查询条件")
public class LoginParam extends BaseParam {

    private static final long serialVersionUID = 1L;
    @Schema(title = "登录账号")
    @TableField(name = "user_code", searchType = SearchEnums.LIKE)
    private String userCode;

    @Schema(title = "登录人")
    @TableField(name = "user_name", searchType = SearchEnums.LIKE)
    private String userName;

    @Schema(title = "授权类型")
    @TableField(name = "grant_type", searchType = SearchEnums.EQ)
    private String grantType;

    @Schema(title = "设备类型")
    @TableField(name = "device_type", searchType = SearchEnums.EQ)
    private String deviceType;

    @Schema(title = "登录结果")
    @TableField(name = "result", searchType = SearchEnums.EQ)
    private String result;

    /**
     * 访问时间
     */
    @Schema(title = "访问时间")
    @TableField(name = "login_time", searchType = SearchEnums.BETWEEN)
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD_HH_MM_SS)
    private LocalDateTime[] loginTime;

    /**
     * 租户编号
     */
    @Schema(title = "租户编号")
    @TableField(name = "tenant_id", searchType = SearchEnums.EQ)
    private String tenantId;
}
