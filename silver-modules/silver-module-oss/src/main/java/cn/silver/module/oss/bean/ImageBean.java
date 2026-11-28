package cn.silver.module.oss.bean;

import cn.silver.framework.core.validate.AddGroup;
import cn.silver.framework.core.validate.EditGroup;
import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.oss.domain.OssImage;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@AutoMapper(target = OssImage.class)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "OssImageBean", title = "对象存储管理-文件缩略图信息")
public class ImageBean extends BaseBean implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 文件id
     */
    @Schema(title = "文件id")
    @NotBlank(message = "关联文件不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fileId;
    /**
     * 图片宽度
     */
    @Schema(title = "图片宽度")
    @NotBlank(message = "图片宽度不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer imageWidth;
    /**
     * 图片高度
     */
    @Schema(title = "图片高度")
    @NotBlank(message = "图片高度不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer imageHeight;
    /**
     * 默认宽度
     */
    @Schema(title = "默认宽度")
    private Integer defaultWidth;
    /**
     * 默认高度
     */
    @Schema(title = "默认高度")
    private Integer defaultHeight;
}
