package cn.silver.module.configuration.domain;

import cn.silver.framework.core.enums.SystemStatusEnums;
import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.mybatis.domain.BusEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 参数配置表 sys_config
 *
 * @author Silver Zhou
 */

@Data
@NoArgsConstructor
@Table(name = "sys_param")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "SysSerial", title = "序列号配置对象")
public class SysSerial extends BusEntity {
    /**
     * 业务编码
     */
    @Schema(title = "业务编码")
    private String busCode;
    /**
     * 序列号前缀
     */
    @Schema(title = "序列号前缀")
    private String prefix;
    /**
     * 生成周期
     */
    @Schema(title = "生成周期")
    private String format;
    /**
     * 数据域表达式
     */
    @Schema(title = "数据域表达式")
    private String expression;
    /**
     * 序列号模板;使用的序列号模板
     */
    @Schema(title = "序列号模板")
    private String template;
    /**
     * 最新生成的序列号
     */
    @Schema(title = "最新生成的序列号")
    private Integer lastNum;
    /**
     * 最新生成时间
     */
    @Schema(title = "最新生成时间")
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD)
    private Date lastTime;
    /**
     * 启用/禁用
     */
    @Schema(title = "启用/禁用")
    private Boolean enable;

    @Override
    public void preInsert() {
        super.preInsert();
        if (StringUtils.isBlank(this.getStatus())) {
            this.setStatus(SystemStatusEnums.NORMAL.getCode());
        }
        if (this.enable == null) {
            this.enable = Boolean.TRUE;
        }
    }

    @Override
    public void preUpdate() {
        super.preUpdate();
    }

}
