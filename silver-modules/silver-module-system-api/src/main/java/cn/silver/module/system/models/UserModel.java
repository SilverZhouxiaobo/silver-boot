package cn.silver.module.system.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Schema(name = "RoleModel", title = "角色信息对象")
public class UserModel implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户ID")
    private String id;
    @Schema(title = "用户账号")
    private String code;
    @Schema(title = "用户名称")
    private String name;
    @Schema(title = "用户类型")
    private String type;
    @Schema(title = "用户状态")
    private String status;
    @Schema(title = "手机号码")
    private String mobile;
    @Schema(title = "电子邮箱")
    private String email;
}
