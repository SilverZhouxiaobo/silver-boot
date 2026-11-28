package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.bean.DeptUserBean;
import cn.silver.module.system.domain.SysDeptUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户与岗位关联表 数据层
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysDeptUserMapper extends BaseMapperPlus<SysDeptUser, DeptUserBean> {

}
