package cn.silver.module.monitor.bean;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "RedisCommandBean",title = "Redis命令对象")
public class RedisCommandBean implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private Integer value;
}
