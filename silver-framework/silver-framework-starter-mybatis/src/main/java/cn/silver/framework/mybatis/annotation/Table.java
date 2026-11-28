package cn.silver.framework.mybatis.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target(TYPE)
@Retention(RUNTIME)
public @interface Table {

    /**
     * 表名称,默认为实体名称
     */
    String name() default "";

    /**
     * 表目录
     */
    String catalog() default "";

    /**
     * 表模式
     */
    String schema() default "";

    /**
     * 表说明
     *
     * @return
     */

    String comment() default "";
}
