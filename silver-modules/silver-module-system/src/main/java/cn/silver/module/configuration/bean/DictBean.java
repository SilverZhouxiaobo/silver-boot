package cn.silver.module.configuration.bean;

import cn.silver.framework.mybatis.bean.BusBean;
import cn.silver.module.configuration.domain.SysDict;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author Administrator
 */
@Data
@NoArgsConstructor
@AutoMapper(target = SysDict.class)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "DictBean", title = "字典配置对象")
public class DictBean extends BusBean implements Serializable {
    private static final long serialVersionUID = 1L;

}
