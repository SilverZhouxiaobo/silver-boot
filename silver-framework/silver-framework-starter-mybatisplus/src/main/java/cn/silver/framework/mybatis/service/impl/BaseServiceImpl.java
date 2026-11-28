package cn.silver.framework.mybatis.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.silver.framework.core.exception.ServiceException;
import cn.silver.framework.core.utils.MapstructUtils;
import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.core.utils.reflect.ReflectUtils;
import cn.silver.framework.mybatis.annotation.TableField;
import cn.silver.framework.mybatis.bean.BaseBean;
import cn.silver.framework.mybatis.bean.PageModel;
import cn.silver.framework.mybatis.constant.PageContant;
import cn.silver.framework.mybatis.domain.BaseEntity;
import cn.silver.framework.mybatis.enums.SearchEnums;
import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.framework.mybatis.param.BaseParam;
import cn.silver.framework.mybatis.service.IBaseService;
import cn.silver.framework.mybatis.utils.SqlUtils;
import cn.silver.framework.openapi.model.ResultPage;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.reflect.GenericTypeUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
public abstract class BaseServiceImpl<M extends BaseMapperPlus<T, V>, T extends BaseEntity, P extends BaseParam, V extends BaseBean> extends ServiceImpl<M, T> implements IBaseService<T, P, V> {

    protected final Class<?>[] typeArguments = GenericTypeUtils.resolveTypeArguments(getClass(), ServiceImpl.class);

    protected Class<P> currentParamClass() {
        return (Class<P>) GenericTypeUtils.resolveTypeArguments(getClass(), BaseServiceImpl.class)[2];
    }

    protected Class<V> currentVoClass() {
        return (Class<V>) GenericTypeUtils.resolveTypeArguments(getClass(), BaseServiceImpl.class)[3];
    }

    @Override
    public ResultPage<V> selectPage(PageModel page, P filter) {
        ResultPage<V> result = new ResultPage<>();
        IPage<V> pages = this.baseMapper.selectVoPage(this.build(page), this.buildQueryWrapper(filter));
        result.setTotal(pages.getTotal());
        if (pages.getTotal() > 0) {
            result.setRows(pages.getRecords());
        }
        return result;
    }

    @Override
    public ResultPage<V> selectPage(PageModel page, Wrapper<T> filter) {
        ResultPage<V> result = new ResultPage<>();
        IPage<V> pages = this.baseMapper.selectVoPage(new Page<>(page.getPageNum(), page.getPageSize()), filter);
        result.setTotal(pages.getTotal());
        if (pages.getTotal() > 0) {
            result.setRows(pages.getRecords());
        }
        return result;
    }

    @Override
    public List<V> selectList(P entity) {
        return this.baseMapper.selectVoList(this.buildQueryWrapper(entity));
    }

    @Override
    public List<V> selectList(Wrapper<T> wrapper) {
        return this.baseMapper.selectVoList(wrapper);
    }

    @Override
    public List<V> selectByIds(Collection<String> ids) {
        return this.baseMapper.selectVoBatchIds(ids);
    }

    @Override
    public Long selectCount(P entity) {
        return this.baseMapper.selectCount(this.buildQueryWrapper(entity));
    }

    @Override
    public Long selectCount(Wrapper<T> wrapper) {
        return this.baseMapper.selectCount(wrapper);
    }

    @Override
    public V selectOne(P entity) {
        return this.baseMapper.selectVoOne(this.buildQueryWrapper(entity));
    }

    @Override
    public V selectOne(Wrapper<T> wrapper) {
        return this.baseMapper.selectVoOne(wrapper);
    }

    @Override
    public V selectById(String id) {
        return this.baseMapper.selectVoById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean insert(V model) {
        T entity = MapstructUtils.convert(model, getEntityClass());
        if (entity == null) {
            return false;
        }
        T exists = StringUtils.isNotBlank(model.getId()) ? this.baseMapper.selectById(model.getId()) : null;
        if (exists != null) {
            entity.preUpdate();
            return SqlHelper.retBool(this.baseMapper.updateById(entity));
        } else {
            entity.preInsert();
            return SqlHelper.retBool(this.baseMapper.insert(entity));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean insertBatch(Collection<V> models) {
        List<String> ids = models.stream().map(V::getId).filter(StringUtils::isNotBlank).collect(java.util.stream.Collectors.toList());
        List<T> exists = CollUtil.isNotEmpty(ids) ? this.baseMapper.selectBatchIds(ids) : Collections.emptyList();
        List<String> existIds = exists.stream().map(T::getId).collect(java.util.stream.Collectors.toList());
        List<T> newEntitys = models.stream().filter(item -> !existIds.contains(item.getId())).map(item -> MapstructUtils.convert(item, getEntityClass())).collect(java.util.stream.Collectors.toList());
        List<T> updateEntitys = models.stream().filter(item -> existIds.contains(item.getId())).map(item -> MapstructUtils.convert(item, getEntityClass())).collect(java.util.stream.Collectors.toList());
        if (CollectionUtils.isNotEmpty(newEntitys)) {
            newEntitys.forEach(BaseEntity::preInsert);
            this.baseMapper.insertBatch(newEntitys);
        }
        if (CollectionUtils.isNotEmpty(updateEntitys)) {
            updateEntitys.forEach(BaseEntity::preUpdate);
            this.baseMapper.updateBatchById(updateEntitys);
        }
        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean update(V model) {
        T entity = MapstructUtils.convert(model, getEntityClass());
        if (entity == null) {
            return false;
        }
        entity.preUpdate();
        return SqlHelper.retBool(this.baseMapper.updateById(entity));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean update(V model, UpdateWrapper<T> wrapper) {
        T entity = MapstructUtils.convert(model, getEntityClass());
        if (entity == null) {
            return false;
        }
        entity.preUpdate();
        return SqlHelper.retBool(this.baseMapper.update(MapstructUtils.convert(entity, getEntityClass()), wrapper));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean updateBatch(Collection<V> models) {
        List<T> entities = models.stream().map(item -> MapstructUtils.convert(item, getEntityClass())).collect(java.util.stream.Collectors.toList());
        entities.forEach(BaseEntity::preUpdate);
        return this.baseMapper.updateBatchById(entities);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean delete(String id) {
        return SqlHelper.retBool(this.baseMapper.deleteById(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public boolean delete(Wrapper<T> wrapper) {
        return SqlHelper.retBool(this.baseMapper.delete(wrapper));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public void deleteBatch(Collection<String> ids) {
        this.baseMapper.deleteByIds(ids);
    }

    public IPage<T> build(PageModel domain) {
        Integer pageNum = ObjectUtil.defaultIfNull(domain.getPageNum(), PageContant.DEFAULT_PAGE_NUM);
        Integer pageSize = ObjectUtil.defaultIfNull(domain.getPageSize(), PageContant.DEFAULT_PAGE_SIZE);
        if (pageNum <= 0) {
            pageNum = PageContant.DEFAULT_PAGE_NUM;
        }
        Page<T> page = new Page<>(pageNum, pageSize);
        List<OrderItem> orderItems = buildOrderItem(domain);
        if (CollUtil.isNotEmpty(orderItems)) {
            page.addOrder(orderItems);
        }
        return page;
    }

    public List<OrderItem> buildOrderItem(PageModel domain) {
        if (org.apache.commons.lang3.StringUtils.isBlank(domain.getOrderByColumn()) || org.apache.commons.lang3.StringUtils.isBlank(domain.getIsAsc())) {
            return Collections.emptyList();
        }
        String orderBy = SqlUtils.escapeOrderBySql(domain.getOrderByColumn());
        orderBy = StringUtils.toUnderScoreCase(orderBy);
        // 兼容前端排序类型
        String isAsc = StringUtils.replaceEach(domain.getIsAsc(), new String[]{"ascending", "descending"}, new String[]{"asc", "desc"});
        String[] orderByArr = orderBy.split(StringUtils.SEPARATOR);
        String[] isAscArr = isAsc.split(StringUtils.SEPARATOR);
        if (isAscArr.length != 1 && isAscArr.length != orderByArr.length) {
            throw new ServiceException("排序参数有误");
        }
        List<OrderItem> list = new ArrayList<>();
        // 每个字段各自排序
        for (int i = 0; i < orderByArr.length; i++) {
            String orderByStr = orderByArr[i];
            String isAscStr = isAscArr.length == 1 ? isAscArr[0] : isAscArr[i];
            if ("asc".equals(isAscStr)) {
                list.add(OrderItem.asc(orderByStr));
            } else if ("desc".equals(isAscStr)) {
                list.add(OrderItem.desc(orderByStr));
            } else {
                throw new ServiceException("排序参数有误");
            }
        }
        return list;
    }

    /**
     * 构建查询条件
     *
     * @param param 查询对象
     */
    @Override
    public QueryWrapper<T> buildQueryWrapper(P param) {
        QueryWrapper<T> lqw = new QueryWrapper<>();
        JSONObject params = param.getParams();
        List<Field> fields = Arrays.stream(param.getClass().getDeclaredFields()).filter(field -> field.isAnnotationPresent(TableField.class)).collect(java.util.stream.Collectors.toList());
        for (Field field : fields) {
            TableField column = field.getAnnotation(TableField.class);
            Object value = ReflectUtils.invokeGetter(param, field.getName());
            if (column.searchType().equals(SearchEnums.EQ)) {
                lqw.eq(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.NE)) {
                lqw.ne(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.GT)) {
                lqw.gt(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.GE)) {
                lqw.ge(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.LT)) {
                lqw.lt(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.LE)) {
                lqw.le(ObjectUtils.isNotEmpty(value), column.name(), value);
            } else if (column.searchType().equals(SearchEnums.LIKE)) {
                lqw.like(ObjectUtils.isNotEmpty(value), column.name(), String.valueOf(value).trim());
            } else if (column.searchType().equals(SearchEnums.IN)) {
                lqw.eq(ObjectUtils.isNotEmpty(value), column.name(), value);
                lqw.in(params.containsKey(field.getName()), column.name(), params.getJSONArray(column.name()).toList(field.getType()));
            } else if (column.searchType().equals(SearchEnums.BETWEEN)) {
                if (value != null) {
                    LocalDateTime[] between = (LocalDateTime[]) value;
                    lqw.between(column.name(), between[0], between[1]);
                }
            }
        }
        return lqw;
    }
}
