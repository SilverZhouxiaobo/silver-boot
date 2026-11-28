package cn.silver.module.system.model;

import cn.silver.framework.core.utils.StringUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 路由显示信息
 *
 * @author ruoyi
 */

@Data
@NoArgsConstructor
@Schema(name = "MetaModel", title = "路由显示信息对象")
public class MetaModel implements Serializable {

    /**
     * 设置该路由在侧边栏和面包屑中展示的名字
     */
    @Schema(title = "路由显示名称")
    private String title;

    /**
     * 设置该路由的图标，对应路径src/assets/icons/svg
     */
    @Schema(title = "路由显示图标")
    private String icon;

    /**
     * 设置为true，则不会被 <keep-alive>缓存
     */
    @Schema(title = "路由缓存")
    private boolean noCache;

    /**
     * 内链地址（http(s)://开头）
     */
    @Schema(title = "链接地址")
    private String link;

    @Schema(title = "激活路由")
    private String activeMenu;

    public MetaModel(String title, String icon) {
        this.title = title;
        this.icon = icon;
    }

    public MetaModel(String title, String icon, String link) {
        this.title = title;
        this.icon = icon;
        this.link = link;
    }

    public MetaModel(String title, String icon, boolean noCache, String link) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
        if (StringUtils.ishttp(link)) {
            this.link = link;
        }
    }

    public MetaModel(String title, String icon, boolean noCache, String link, String activeMenu) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
        if (StringUtils.ishttp(link)) {
            this.link = link;
        }
        this.activeMenu = activeMenu;
    }
}
