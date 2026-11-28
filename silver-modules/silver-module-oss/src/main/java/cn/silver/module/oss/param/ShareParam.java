package cn.silver.module.oss.param;

import cn.silver.framework.mybatis.param.BusParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author zhouxiaobo
 */

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "ShareParam", title = "对象存储管理-文件分享信息查询对象")
public class ShareParam extends BusParam implements Serializable {
    private static final long serialVersionUID = 1L;

}
