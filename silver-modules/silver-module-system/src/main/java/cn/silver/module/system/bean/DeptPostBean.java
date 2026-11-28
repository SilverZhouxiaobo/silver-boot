package cn.silver.module.system.bean;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.authority.bean.RoleBean;
import cn.silver.module.system.domain.SysDeptPost;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysDeptPost.class)
@Schema(name = "DeptPostBean", title = "部门岗位关联对象")
public class DeptPostBean extends BaseBean {
    private static final long serialVersionUID = 1L;
    @Schema(title = "部门信息主键")
    private String deptId;
    @Schema(title = "岗位信息主键")
    private String postId;
    private String postName;
    @Schema(title = "用户信息")
    private UserBean user;
    @Schema(title = "角色信息")
    private RoleBean role;
}
