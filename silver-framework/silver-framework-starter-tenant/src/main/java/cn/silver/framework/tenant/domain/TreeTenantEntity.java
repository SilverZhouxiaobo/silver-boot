package cn.silver.framework.tenant.domain;

import cn.silver.framework.mybatis.domain.TreeEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author Administrator
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "TreeTenantEntity", title = "租户层级对象")
public class TreeTenantEntity extends TreeEntity {

    /**
     * 租户编号
     */
    @Schema(title = "归属租户")
    private String tenantId;
}
