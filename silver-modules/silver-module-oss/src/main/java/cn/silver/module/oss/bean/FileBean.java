package cn.silver.module.oss.bean;

import cn.silver.framework.core.validate.AddGroup;
import cn.silver.framework.core.validate.EditGroup;
import cn.silver.framework.mybatis.bean.BusBean;
import cn.silver.module.oss.domain.OssFile;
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
@AutoMapper(target = OssFile.class)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "FileBean", title = "对象存储管理-文件信息管理")
public class FileBean extends BusBean implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 文件类型
     */
    @Schema(title = "文件类型")
    @NotBlank(message = "文件类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String type;
    /**
     * 文件存储路径
     */
    @Schema(title = "文件存储路径")
    @NotBlank(message = "文件存储路径不能为空", groups = {AddGroup.class, EditGroup.class})
    private String path;
    /**
     * 服务商
     */
    @Schema(title = "服务商")
    @NotBlank(message = "文件存储服务商不能为空", groups = {AddGroup.class, EditGroup.class})
    private String service;
    /**
     * 文件访问url
     */
    @Schema(title = "文件访问url")
    @NotBlank(message = "文件访问url不能为空", groups = {AddGroup.class, EditGroup.class})
    private String fileUrl;
    /**
     * 文件大小
     */
    @Schema(title = "文件大小")
    private Long fileSize;
    /**
     * 文件签名
     */
    @Schema(title = "文件签名")
    @NotBlank(message = "文件签名不能为空", groups = {AddGroup.class, EditGroup.class})
    private String signatrue;
}
