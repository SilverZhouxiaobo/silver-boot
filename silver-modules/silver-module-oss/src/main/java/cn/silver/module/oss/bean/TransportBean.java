package cn.silver.module.oss.bean;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.oss.domain.OssTransport;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@AutoMapper(target = OssTransport.class)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "OssTransportBean", title = "对象存储管理-文件上传信息")
public class TransportBean extends BaseBean implements Serializable {
    private static final long serialVersionUID = 1L;
    /** 文件系统分片标识 */
    @Schema(title = "文件系统分片标识")
    private String uploadId ;
    /** 文件名称 */
    @Schema(title = "文件名称")
    private String fileName ;
    /** 文件路径 */
    @Schema(title = "文件路径")
    private String filePath ;
    /** 文件大小 */
    @Schema(title = "文件大小")
    private Integer fileSize ;
    /** 扩展名 */
    @Schema(title = "扩展名")
    private String extendName ;
    /** md5唯一标识 */
    @Schema(title = "md5唯一标识")
    private String signatrue ;
    /** 上传用户 */
    @Schema(title = "上传用户")
    private String userId ;
    /** 上传用户名称 */
    @Schema(title = "上传用户名称")
    private String userName ;
    /** 上传时间 */
    @Schema(title = "上传时间")
    private Date uploadTime ;
    /** 上传状态 */
    @Schema(title = "上传状态")
    private String uploadStatus ;
}
