package cn.silver.module.oss.param;

import cn.silver.framework.mybatis.param.TreeParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "CatalogParam", title = "对象存储管理-存储目录查询对象")
public class CatalogParam extends TreeParam implements Serializable {
    private static final long serialVersionUID = 1L;

}
