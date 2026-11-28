package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.domain.SysUserPost;
import cn.silver.module.system.bean.UserPostBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户与岗位关联表 数据层
 *
 * @author Silver Zhou
 */
public interface SysUserPostMapper extends BaseMapperPlus<SysUserPost, UserPostBean> {

}
