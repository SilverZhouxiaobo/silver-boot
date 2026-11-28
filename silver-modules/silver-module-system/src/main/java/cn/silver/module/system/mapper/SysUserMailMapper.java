package cn.silver.module.system.mapper;

import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.system.bean.MailBean;
import cn.silver.module.system.domain.SysUserMail;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户邮箱配置Mapper接口
 *
 * @author Silver.Zhou
 */
@Mapper
public interface SysUserMailMapper extends BaseMapperPlus<SysUserMail, MailBean> {

}
