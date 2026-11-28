package cn.silver.module.oss.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.tenant.domain.TreeTenantEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Table(name = "oss_catalog")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "OssCatalog", title = "对象存储管理-存储目录信息管理")
public class OssCatalog extends TreeTenantEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 目录类型
     */
    @Schema(title = "目录类型")
    private String type;

    /**
     * 文件信息
     */
    @Schema(title = "文件信息")
    private String fileId;
    /**
     * 文件大小
     */
    @Schema(title = "文件大小")
    private Long fileSize;
    /**
     * 业务对象
     */
    @Schema(title = "业务对象")
    private String busId;
    /**
     * 业务类型
     */
    @Schema(title = "业务类型")
    private String busType;
    /**
     * 文件类别
     */
    @Schema(title = "文件类别")
    private String category;
}
