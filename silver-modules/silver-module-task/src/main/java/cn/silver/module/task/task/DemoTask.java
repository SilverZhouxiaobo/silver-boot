package cn.silver.module.quartz.task;

import cn.silver.framework.core.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 定时任务调度测试
 *
 * @author Silver.Zhou
 */
@Slf4j
@Component("demo")
public class DemoTask {
    /**
     * 无参数的定时任务
     */
    public void executeNoParams() {
        log.info("执行无参方法");
    }

    /**
     * 有参数的定时任务
     * @param params 执行参数
     */
    public void executeSingleParams(String params) {
        log.info("执行有参方法：" + params);
    }

    /**
     * 多个参数的定时任务
     * @param s 字符参数
     * @param b 布尔参数
     * @param l 长整数参数
     * @param d 浮点参数
     * @param i 整型参数
     */
    public void executeMultipleParams(String s, Boolean b, Long l, Double d, Integer i) {
        log.info(StringUtils.format("执行多参方法： 字符串类型{}，布尔类型{}，长整型{}，浮点型{}，整形{}", s, b, l, d, i));
    }
}
