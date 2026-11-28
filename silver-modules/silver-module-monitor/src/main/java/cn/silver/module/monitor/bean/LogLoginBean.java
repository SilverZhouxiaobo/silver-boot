package cn.silver.module.monitor.bean;

import cn.silver.framework.core.utils.DateUtils;
import cn.silver.framework.log.event.LoginEvent;
import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.monitor.domain.LogLogin;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import io.github.linpeilie.annotations.AutoMappers;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;


/**
 * 用户登录信息对象 LogLoginModel
 *
 * @author Silver Zhou
 */
@Data
@AutoMappers({
        @AutoMapper(target = LogLogin.class),
        @AutoMapper(target = LoginEvent.class)
})
@NoArgsConstructor
@ExcelIgnoreUnannotated
@EqualsAndHashCode(callSuper = true)
@Schema(name = "LogLoginModel", title = "用户登录信息对象")
public class LogLoginBean extends BaseBean implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户主键
     */
    @Schema(title = "用户主键")
    private String userId;

    /**
     * 登录账号
     */
    @Schema(title = "登录账号")
    private String userCode;

    /**
     * 用户姓名
     */
    @Schema(title = "用户姓名")
    private String userName;

    /**
     * 客户端编码
     */
    @Schema(title = "客户端编码")
    private String clientCode;

    /**
     * 授权类型
     */
    @Schema(title = "授权类型")
    private String grantType;

    /**
     * 设备类型
     */
    @Schema(title = "设备类型")
    private String deviceType;

    /**
     * 操作系统
     */
    @Schema(title = "操作系统")
    private String os;

    /**
     * 登录IP地址
     */
    @Schema(title = "登录IP地址")
    private String ipaddr;

    /**
     * 访问时间
     */
    @Schema(title = "访问时间")
    @ExcelProperty(value = "访问时间")
    @JsonFormat(timezone = DateUtils.TIME_ZONE, pattern = DateUtils.YYYY_MM_DD_HH_MM_SS)
    private Date loginTime;

    /**
     * 登录结果
     */
    @Schema(title = "登录结果")
    private String result;

    /**
     * 提示消息
     */
    @Schema(title = "提示消息")
    private String message;
    /**
     * 租户编号
     */
    @Schema(title = "租户编号")
    private String tenantId;
}
