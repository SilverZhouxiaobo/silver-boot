package cn.silver.module.monitor.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@Schema(name = "OnlineParam", title = "在线用户查询条件")
public class OnlineParam implements Serializable {
    private static final long serialVersionUID = 1L;
    @Schema(title = "用户账号")
    private String userCode;
    @Schema(title = "用户姓名")
    private String userName;
    @Schema(title = "用户类型")
    private String userType;
    @Schema(title = "授权类型")
    private String grantType;
    @Schema(title = "登录设备")
    private String deviceType;
    @Schema(title = "IP地址")
    private String ipaddr;
    @Schema(title = "登录时间")
    private String loginTime;
}
