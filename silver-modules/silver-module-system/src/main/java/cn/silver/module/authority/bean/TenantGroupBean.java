package cn.silver.module.authority.bean;

import cn.silver.framework.mybatis.bean.BusBean;
import cn.silver.module.authority.domain.SysTenantGroup;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/**
 * 租户视图对象 sys_tenant
 *
 * @author Silver Zhou
 */
@Data
@NoArgsConstructor
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SysTenantGroup.class)
@Schema(name = "TenantGroupBean", title = "系统租户套餐对象")
public class TenantGroupBean extends BusBean implements Serializable {

    private static final long serialVersionUID = 1L;
}
