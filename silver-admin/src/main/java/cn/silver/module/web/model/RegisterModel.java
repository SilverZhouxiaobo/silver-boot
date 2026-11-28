package cn.silver.module.web.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author zhouxiaobo
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RegisterModel extends CaptchaModel {

    private String clientId;
    private String tenantId;
    private String userType;
    private String username;
    private String password;
}
