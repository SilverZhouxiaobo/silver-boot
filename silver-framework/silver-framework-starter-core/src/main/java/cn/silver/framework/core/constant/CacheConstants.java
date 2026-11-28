package cn.silver.framework.core.constant;


import cn.silver.framework.core.model.DictModel;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 缓存的key 常量
 *
 * @author Lion Li
 */
public interface CacheConstants {

    /**
     * 在线用户 redis key
     */
    String ONLINE_TOKEN_KEY = GlobalConstants.GLOBAL_REDIS_KEY + "online_tokens:";

    /**
     * 参数管理 cache key
     */
    String SYS_CONFIG_KEY = "sys_config:";

    /**
     * 字典管理 cache key
     */
    String SYS_DICT_KEY = "sys_dict:";

    Map<String, List<DictModel>> MODEL_MAP = new ConcurrentHashMap<>(150);

}
