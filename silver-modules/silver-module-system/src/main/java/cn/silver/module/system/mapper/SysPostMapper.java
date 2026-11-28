package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BusMapperPlus;
import cn.silver.module.system.domain.SysPost;
import cn.silver.module.system.bean.PostBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 岗位信息 数据层
 *
 * @author Silver Zhou
 */
public interface SysPostMapper extends BusMapperPlus<SysPost, PostBean> {

}
