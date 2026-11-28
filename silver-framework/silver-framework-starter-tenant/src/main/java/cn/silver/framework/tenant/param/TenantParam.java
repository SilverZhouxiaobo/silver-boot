package cn.silver.framework.tenant.param;

import cn.silver.framework.mybatis.param.BusParam;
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
public class TenantParam extends BusParam {
    private static final long serialVersionUID = 1L;
    @Schema(title = "租户编码")
    private String tenantId;
}
