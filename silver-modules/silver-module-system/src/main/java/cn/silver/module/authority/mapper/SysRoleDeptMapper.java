package cn.silver.module.authority.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.authority.domain.SysRoleDept;
import cn.silver.module.authority.bean.RoleDeptBean;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色与部门关联表 数据层
 *
 * @author Silver Zhou
 */
@Mapper
public interface SysRoleDeptMapper extends BaseMapperPlus<SysRoleDept, RoleDeptBean> {

}
