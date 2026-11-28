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
@Schema(name = "AvatarParam", title = "用户头像查询对象")
public class AvatarParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户主键")
    private String userId;
    @Schema(title = "头像状态")
    private String status;

}
