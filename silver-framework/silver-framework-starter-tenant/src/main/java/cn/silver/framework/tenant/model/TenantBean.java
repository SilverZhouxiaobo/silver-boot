package cn.silver.framework.tenant.model;

import cn.silver.framework.mybatis.bean.BusBean;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * @author Silver Zhou
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "TenantModel", title = "租户模型对象")
public class TenantBean extends BusBean {
    private static final long serialVersionUID = 1L;
    @Schema(title = "租户编码")
    private String tenantId;
}
