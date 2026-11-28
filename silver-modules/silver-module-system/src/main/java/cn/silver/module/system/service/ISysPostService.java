package cn.silver.module.system.service;

import cn.silver.framework.mybatis.service.IDataService;
import cn.silver.module.system.domain.SysPost;
import cn.silver.module.system.bean.PostBean;
import cn.silver.module.system.param.PostParam;

/**
 * 岗位信息 服务层
 *
 * @author Silver Zhou
 */
public interface ISysPostService extends IDataService<SysPost, PostParam, PostBean> {


    /**
     * 通过岗位ID查询岗位使用数量
     *
     * @param postId 岗位ID
     * @return 结果
     */
    Long countUserPostById(String postId);

}
