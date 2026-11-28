package cn.silver.module.configuration.service;

import cn.silver.framework.mybatis.service.IBusService;
import cn.silver.module.configuration.domain.SysDictItem;
import cn.silver.module.configuration.bean.DictItemBean;
import cn.silver.module.configuration.param.DictItemParam;

/**
 * 字典 业务层
 *
 * @author Silver Zhou
 */
public interface ISysDictItemService extends IBusService<SysDictItem, DictItemParam, DictItemBean> {

}
