package cn.silver.module.authority.param;

import cn.silver.framework.mybatis.annotation.TableField;
import cn.silver.framework.mybatis.enums.SearchEnums;
import cn.silver.framework.mybatis.param.BusParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 授权管理业务对象 sys_client
 *
 * @author Michelle.Chung
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(name = "ClientParam", title = "权限管理-系统客户端管理")
public class ClientParam extends BusParam implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(title = "授权类型")
    @TableField(name = "grant_type", searchType = SearchEnums.LIKE)
    private String grantType;

    /**
     * 设备类型
     */
    @Schema(title = "设备类型")
    @TableField(name = "device_type", searchType = SearchEnums.LIKE)
    private String deviceType;



}
