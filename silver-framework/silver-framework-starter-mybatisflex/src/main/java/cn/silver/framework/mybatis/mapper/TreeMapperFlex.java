package cn.silver.framework.mybatis.mapper;

import cn.silver.framework.mybatis.bean.TreeBean;
import cn.silver.framework.mybatis.domain.TreeEntity;

public interface TreeMapperFlex<T extends TreeEntity, V extends TreeBean<V>> extends BusMapperFlex<T, V> {
}
