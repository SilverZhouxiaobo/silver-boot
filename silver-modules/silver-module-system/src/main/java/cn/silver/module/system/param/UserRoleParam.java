package cn.silver.module.system.param;

import cn.silver.framework.mybatis.param.BaseParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "UserRoleParam", title = "用户授权信息查询对象")
public class UserRoleParam extends BaseParam implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户主键")
    private String userId;
    @Schema(title = "用户账号")
    private String userCode;
    @Schema(title = "用户名称")
    private String userName;
    @Schema(title = "用户类型")
    private String userType;
    @Schema(title = "用户类型")
    private String userStatus;
    @Schema(title = "角色主键")
    private String roleId;
    @Schema(title = "角色编码")
    private String roleCode;
    @Schema(title = "角色名称")
    private String roleName;
    @Schema(title = "角色类型")
    private String roleType;
    @Schema(title = "角色状态")
    private String roleStatus;
    @Schema(title = "数据权限范围")
    private String roleScope;
    @Schema(title = "授权状态")
    private String status;

}
