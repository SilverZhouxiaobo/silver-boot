package cn.silver.module.web.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import cn.silver.framework.core.config.SilverConfig;
import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.web.controller.ApiController;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 首页
 *
 * @author Lion Li
 */
@SaIgnore
@Controller
@RequiredArgsConstructor
public class IndexController extends ApiController {

    /**
     * 系统基础配置
     */
    private final SilverConfig config;
    @Value("${spring.profiles.active}")
    private String active;

    /**
     * 访问首页，提示语
     */
    @GetMapping("/")
    public String index() {
        if ("prod".equals(active)) {
            return redirect("/index");
        } else {
            return redirect("/openapi");
        }
    }

    /**
     * 访问首页，提示语
     */
    @ResponseBody
    @GetMapping("/index")
    public String index1() {
        return StringUtils.format("欢迎使用{}后台管理框架，当前版本：v{}，请通过前端地址访问。", config.getName(), config.getVersion());
    }

    @GetMapping("/openapi")
    public String openapi() {
        return redirect("/doc.html");
    }
}
