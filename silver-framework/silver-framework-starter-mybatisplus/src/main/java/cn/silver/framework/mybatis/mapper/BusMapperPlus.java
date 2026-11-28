package cn.silver.framework.mybatis.mapper;

import cn.silver.framework.mybatis.bean.BusBean;
import cn.silver.framework.mybatis.domain.BusEntity;

/**
 * 自定义 Mapper 接口, 实现 自定义扩展
 *
 * @param <T> table 泛型
 * @param <V> vo 泛型
 * @author Silver Zhou
 * @since 2021-05-13
 */
public interface BusMapperPlus<T extends BusEntity, V extends BusBean> extends BaseMapperPlus<T, V> {

}
