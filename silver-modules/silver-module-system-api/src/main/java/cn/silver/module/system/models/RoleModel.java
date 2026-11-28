package cn.silver.module.system.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 角色
 *
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Schema(name = "RoleModel", title = "角色信息对象")
public class RoleModel implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 角色ID
     */
    @Schema(title = "角色ID")
    private String id;

    /**
     * 角色名称
     */
    @Schema(title = "角色名称")
    private String name;

    /**
     * 角色编码
     */
    @Schema(title = "角色编码")
    private String code;

    @Schema(title = "角色类型")
    private String type;

    /**
     * 数据范围（1：所有数据权限；2：自定义数据权限；3：本部门数据权限；4：本部门及以下数据权限；5：仅本人数据权限）
     */
    @Schema(title = "数据范围")
    private String scope;

}
