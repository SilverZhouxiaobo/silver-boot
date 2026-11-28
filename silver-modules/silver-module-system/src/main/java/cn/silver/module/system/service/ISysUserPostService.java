package cn.silver.module.system.service;

import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.module.system.domain.SysUserPost;
import cn.silver.module.system.bean.UserPostBean;
import cn.silver.module.system.param.PostParam;

import java.util.List;

public interface ISysUserPostService extends IBaseService<SysUserPost, PostParam, UserPostBean> {

    /**
     * 获取用户的岗位信息
     *
     * @param userId 用户主键
     * @return 岗位信息组
     */
    List<UserPostBean> selectPostGroup(String userId);
}
