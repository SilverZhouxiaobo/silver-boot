package cn.silver.module.system.param;

import cn.silver.framework.mybatis.param.BaseParam;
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
@Schema(name = "DeptUserParam", title = "用户授权信息查询对象")
public class DeptUserParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "部门主键")
    private String deptIe;
    @Schema(title = "部门主键")
    private String userId;

}
