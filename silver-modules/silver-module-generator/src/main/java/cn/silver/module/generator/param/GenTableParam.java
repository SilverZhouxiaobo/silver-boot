package cn.silver.module.generator.param;

import cn.silver.framework.mybatis.param.BusParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author Administrator
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "GenTableParam", title = "代码生成业务查询对象")
public class GenTableParam extends BusParam implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(title = "数据源名称")
    private String dataName;
    @Schema(title = "数据表名称")
    private String tableName;
    @Schema(title = "数据表描述")
    private String tableComment;
}
