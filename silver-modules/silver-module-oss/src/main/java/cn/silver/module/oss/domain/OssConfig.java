package cn.silver.module.oss.domain;

import cn.silver.framework.mybatis.annotation.Table;
import cn.silver.framework.tenant.domain.TenantEntity;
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
@Table(name = "oss_config")
@EqualsAndHashCode(callSuper = true)
@Schema(name = "OssConfig", title = "对象存储管理-存储配置信息")
public class OssConfig extends TenantEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 账号
     */
    @Schema(title = "账号")
    private String access;
    /**
     * 秘钥
     */
    @Schema(title = "秘钥")
    private String secret;
    /**
     * 访问协议
     */
    @Schema(title = "访问协议")
    private String proxy;
    /**
     * 访问站点
     */
    @Schema(title = "访问站点")
    private String endpoint;
    /**
     * 前缀
     */
    @Schema(title = "前缀")
    private String prefix;
    /**
     * 桶名称
     */
    @Schema(title = "桶名称")
    private String bucket;
    /**
     * 自定义域名
     */
    @Schema(title = "自定义域名")
    private String domain;
    /**
     * 域
     */
    @Schema(title = "域")
    private String region;
    /**
     * 桶权限类型
     */
    @Schema(title = "桶权限类型")
    private String policy;
    /**
     * 是否默认
     */
    @Schema(title = "是否默认")
    private Boolean defaulted;
}
