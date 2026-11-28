package cn.silver.module.system.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.system.domain.SysSocial;
import cn.silver.module.system.bean.SocialBean;
import cn.silver.module.system.param.SocialParam;

/**
 * 社会化关系Service接口
 *
 * @author thiszhc
 */
public interface ISysSocialService extends IBaseService<SysSocial, SocialParam, SocialBean> {


    /**
     * 根据 authId 查询 SysSocial 表和 SysUser 表，返回 SysSocialAuthResult 映射的对象
     *
     * @param authId 认证ID
     * @return SysSocial
     */
    SocialBean selectByAuthId(String authId);


}
