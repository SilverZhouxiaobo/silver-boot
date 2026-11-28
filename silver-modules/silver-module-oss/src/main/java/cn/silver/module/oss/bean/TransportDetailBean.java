package cn.silver.module.oss.bean;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.module.oss.domain.OssTransportDetail;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OssTransportDetail.class)
@Schema(name = "OssTransportDetailBean", title = "对象存储管理-文件上传信息-上传明细信息")
public class TransportDetailBean extends BaseBean implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 上传任务ID
     */
    @Schema(title = "上传任务ID")
    private String uploadId;
    /**
     * 分片序号
     */
    @Schema(title = "分片序号")
    private Integer chunkNo;
    /**
     * 分片大小
     */
    @Schema(title = "分片大小")
    private Integer chunkSize;
}
