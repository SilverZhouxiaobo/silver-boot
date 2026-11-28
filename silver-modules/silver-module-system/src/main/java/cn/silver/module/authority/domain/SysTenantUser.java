package cn.silver.module.authority.domain;

import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.annotation.TableField;
import cn.silver.framework.mybatis.enums.SearchEnums;
import cn.silver.framework.mybatis.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 租户成员对象 sys_tenant_user
 *
 * @author Silver Zhou
 */
@Data
@NoArgsConstructor
@Table(name = "sys_tenant_user")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "SysTenantUser", title = "租户成员对象", description = "租户成员信息")
public class SysTenantUser extends BaseEntity {

    private static final long serialVersionUID = 1L;
    @Schema(title = "租户ID")
    @TableField(name = "tenant_id", searchType = SearchEnums.EQ)
    private String tenantId;
    @Schema(title = "所属组织")
    @TableField(name = "dept_id", searchType = SearchEnums.EQ)
    private String deptId;
    @Schema(title = "任职岗位")
    @TableField(name = "post_id", searchType = SearchEnums.EQ)
    private String postId;
    @Schema(title = "成员信息")
    @TableField(name = "user_id", searchType = SearchEnums.EQ)
    private String userId;
    @Schema(title = "成员类型")
    @TableField(name = "user_type", searchType = SearchEnums.EQ)
    private String userType;
    @Schema(title = "注册时间")
    @TableField(name = "start_time", searchType = SearchEnums.EQ)
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD)
    private Date startTime;
    @Schema(title = "失效时间")
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD)
    private Date stopTime;
    @Schema(title = "成员状态")
    @TableField(name = "status", searchType = SearchEnums.EQ)
    private String status;
}
