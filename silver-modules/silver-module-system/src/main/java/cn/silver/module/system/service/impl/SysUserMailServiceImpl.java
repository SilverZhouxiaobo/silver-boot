package cn.silver.module.system.service.impl;


import cn.silver.framework.mybatis.service.impl.BaseServiceImpl;
import cn.silver.module.system.bean.MailBean;
import cn.silver.module.system.domain.SysUserMail;
import cn.silver.module.system.mapper.SysUserMailMapper;
import cn.silver.module.system.param.MailParam;
import cn.silver.module.system.service.ISysUserMailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 用户邮箱配置Service业务层处理
 *
 * @author Silver.Zhou
 */
@Service
@RequiredArgsConstructor
public class SysUserMailServiceImpl extends BaseServiceImpl<SysUserMailMapper, SysUserMail, MailParam, MailBean>
        implements ISysUserMailService {

}
