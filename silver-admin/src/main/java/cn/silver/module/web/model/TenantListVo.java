package cn.silver.module.web.model;

import cn.silver.module.authority.bean.TenantBean;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

/**
 * 租户列表
 *
 * @author Silver Zhou
 */
@Data
@AutoMapper(target = TenantBean.class)
public class TenantListVo {

    private String tenantId;

    private String companyName;

    private String domain;

}
