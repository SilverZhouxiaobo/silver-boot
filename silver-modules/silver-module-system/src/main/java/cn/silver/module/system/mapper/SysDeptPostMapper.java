package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.bean.DeptPostBean;
import cn.silver.module.system.domain.SysDeptPost;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户与岗位关联表 数据层
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysDeptPostMapper extends BaseMapperPlus<SysDeptPost, DeptPostBean> {

}
