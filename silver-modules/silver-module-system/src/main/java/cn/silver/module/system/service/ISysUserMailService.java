package cn.silver.module.system.service;


import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.system.bean.MailBean;
import cn.silver.module.system.domain.SysUserMail;
import cn.silver.module.system.param.MailParam;

/**
 * 用户邮箱配置Service接口
 *
 * @author Silver.Zhou
 */
public interface ISysUserMailService extends IBaseService<SysUserMail, MailParam, MailBean> {

}
