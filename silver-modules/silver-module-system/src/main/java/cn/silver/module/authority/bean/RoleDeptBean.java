package cn.silver.module.authority.bean;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.authority.domain.SysRoleDept;
import cn.silver.module.system.bean.DeptBean;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 角色信息视图对象 sys_role
 *
 * @author Silver Zhou
 */
@Data
@NoArgsConstructor
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysRoleDept.class)
@Schema(name = "RoleMenuBean", title = "角色数据权限对象")
public class RoleDeptBean extends BaseBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(title = "角色ID")
    private String roleId;

    @Schema(title = "组织id")
    private String deptId;

    @Schema(title = "组织列表")
    private List<String> deptIdS;

    @Schema(title = "管理组织")
    private List<DeptBean> depts;
}
