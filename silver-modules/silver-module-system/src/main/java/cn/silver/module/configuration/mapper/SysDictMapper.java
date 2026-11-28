package cn.silver.module.configuration.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.configuration.domain.SysDict;
import cn.silver.module.configuration.bean.DictBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 字典表 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysDictMapper extends BusMapperPlus<SysDict, DictBean> {

}
