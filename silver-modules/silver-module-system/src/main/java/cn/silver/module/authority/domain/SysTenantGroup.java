package cn.silver.module.authority.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.domain.BusEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * 租户套餐对象 sys_tenant_package
 *
 * @author Silver Zhou
 */
@Data
@NoArgsConstructor
@Table(name = "sys_tenant_group")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "SysTenantGroup", title = "租户套餐对象", description = "租户套餐对象")
public class SysTenantGroup extends BusEntity {

    private static final long serialVersionUID = 1L;
}
