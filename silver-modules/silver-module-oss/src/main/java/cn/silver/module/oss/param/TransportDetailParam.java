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
@Schema(name = "TransportParam", title = "对象存储管理-文件传输任务明细查询对象")
public class TransportDetailParam extends BusParam implements Serializable {
    private static final long serialVersionUID = 1L;

}
