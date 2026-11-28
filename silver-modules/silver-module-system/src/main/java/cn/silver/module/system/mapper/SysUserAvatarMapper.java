package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.bean.AvatarBean;
import cn.silver.module.system.domain.SysUserAvatar;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author zhouxiaobo
 */
@Mapper
public interface SysUserAvatarMapper extends BaseMapperPlus<SysUserAvatar, AvatarBean> {
}
