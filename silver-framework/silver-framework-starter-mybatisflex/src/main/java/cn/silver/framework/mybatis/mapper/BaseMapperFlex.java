package cn.silver.framework.mybatis.mapper;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.framework.mybatis.domain.BaseEntity;
import com.mybatisflex.core.BaseMapper;

public interface BaseMapperFlex<T extends BaseEntity, V extends BaseBean> extends BaseMapper<T> {
}
