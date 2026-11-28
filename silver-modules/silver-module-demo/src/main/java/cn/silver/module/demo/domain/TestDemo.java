package cn.silver.module.demo.domain;

import com.baomidou.mybatisplus.annotation.*;
import cn.silver.framework.tenant.domain.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * 测试单表对象 test_demo
 *
 * @author Lion Li
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("test_demo")
public class TestDemo extends TenantEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 部门id
     */
    private String deptId;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 排序号
     */
    @OrderBy(asc = false, sort = 1)
    private Integer orderNum;

    /**
     * key键
     */
    private String testKey;

    /**
     * 值
     */
    private String value;

    /**
     * 版本
     */
    @Version
    private Long version;

}
