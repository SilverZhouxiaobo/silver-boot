package cn.silver.framework.log.annotation;

import cn.silver.framework.log.enums.OperateEnums;

import java.lang.annotation.*;

/**
 * 自定义操作日志记录注解
 *
 * @author Silver Zhou
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface Log {

    String code() default "";

    /**
     * 模块
     */
    String title() default "";

    /**
     * 功能
     */
    OperateEnums operate() default OperateEnums.OTHER;

    /**
     * 是否保存请求的参数
     */
    boolean isSaveRequestData() default true;

    /**
     * 是否保存响应的参数
     */
    boolean isSaveResponseData() default true;


    /**
     * 排除指定的请求参数
     */
    String[] excludeParamNames() default {};

}
