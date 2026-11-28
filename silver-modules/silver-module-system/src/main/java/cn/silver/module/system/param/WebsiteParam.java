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
@Schema(name = "WebsiteParam", title = "用户常用网址查询对象")
public class WebsiteParam extends BaseParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户主键")
    private String userId;
}
