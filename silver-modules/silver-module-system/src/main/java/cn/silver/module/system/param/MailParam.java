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
@Schema(name = "MailParam", title = "用户邮箱查询对象")
public class MailParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户主键")
    private String userId;
}
