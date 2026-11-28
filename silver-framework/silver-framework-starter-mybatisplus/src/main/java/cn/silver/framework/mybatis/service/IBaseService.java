package cn.silver.framework.mybatis.service;

import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.framework.mybatis.bean.PageModel;
import cn.silver.framework.mybatis.domain.BaseEntity;
import cn.silver.framework.mybatis.param.BaseParam;
import cn.silver.framework.openapi.model.ResultPage;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

/**
 * @author zhouxiaobo
 */
public interface IBaseService<T extends BaseEntity, P extends BaseParam, V extends BaseBean> extends IService<T> {
    /**
     * 分页查询数据
     *
     * @param page  分页参数
     * @param param 查询参数
     * @return 查询结果
     */
    ResultPage<V> selectPage(PageModel page, @Validated P param);

    /**
     * 分页查询数据
     *
     * @param param 查询参数
     * @return 查询结果
     */
    ResultPage<V> selectPage(PageModel page, Wrapper<T> param);

    /**
     * 根据对象查询数据
     *
     * @param param 查询参数
     * @return 查询结果
     */

    List<V> selectList(@Validated P param);

    /**
     * 根据
     *
     * @param wrapper 查询参数
     * @return 查询结果
     */
    List<V> selectList(Wrapper<T> wrapper);

    /**
     * 根据主键批量查询数据
     *
     * @param ids 主键集合
     * @return 查询结果
     */
    List<V> selectByIds(Collection<String> ids);

    /**
     * 查询数据总数
     *
     * @param param 查询参数
     * @return 查询结果
     */
    Long selectCount(@Validated P param);

    /**
     * 根据条件查询数据总数
     *
     * @param wrapper 查询参数
     * @return 查询结果
     */
    Long selectCount(Wrapper<T> wrapper);

    /**
     * 根据条件查询数据
     * @param param 查询参数
     * @return 查询结果
     */
    V selectOne(@Validated P param);

    /**
     * 根据条件查询数据
     *
     * @param wrapper 查询参数
     * @return 查询结果
     */
    V selectOne(Wrapper<T> wrapper);

    /**
     * 根据主键查询数据
     *
     * @param id 数据主键
     * @return 查询结果
     */
    V selectById(String id);

    /**
     * 新增数据
     *
     * @param bean 数据对象
     * @return 操作结果
     */
    boolean insert(V bean);

    /**
     * 批量新增数据
     *
     * @param beans 数据对象集合
     * @return 操作结果
     */
    boolean insertBatch(Collection<V> beans);

    /**
     * 根据主键更新数据
     *
     * @param bean 数据对象
     * @return 操作结果
     */
    boolean update(V bean);

    /**
     * 根据条件更新数据
     *
     * @param bean 数据对象
     * @param wrapper 更新条件
     * @return 操作结果
     */
    boolean update(V bean, UpdateWrapper<T> wrapper);

    /**
     * 批量更新数据
     *
     * @param beans 数据对象集合
     * @return 操作结果
     */
    boolean updateBatch(Collection<V> beans);

    /**
     * 根据id删除数据
     *
     * @param id 数据主键
     * @return 操作结果
     */
    boolean delete(String id);

    /**
     * 根据条件删除数据
     *
     * @param wrapper 查询条件
     * @return 操作结果
     */
    boolean delete(Wrapper<T> wrapper);

    /**
     * 批量删除
     *
     * @param ids 数据主键集合
     */
    void deleteBatch(Collection<String> ids);

    /**
     * 构建查询组建
     *
     * @param param 查询参数
     */
    QueryWrapper<T> buildQueryWrapper(P param);
}
