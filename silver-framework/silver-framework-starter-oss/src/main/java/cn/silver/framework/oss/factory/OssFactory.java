package cn.silver.framework.oss.factory;

import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.oss.constant.OssConstant;
import cn.silver.framework.oss.core.OssClient;
import cn.silver.framework.oss.exception.OssException;
import cn.silver.framework.oss.properties.OssProperties;
import cn.silver.framework.redis.utils.RedisUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 文件上传Factory
 *
 * @author Lion Li
 */
@Slf4j
public class OssFactory {

    private static final Map<String, OssClient> CLIENT_CACHE = new ConcurrentHashMap<>();

    /**
     * 获取默认实例
     */
    public static OssClient instance() {
        // 获取redis 默认类型
        String configKey = RedisUtils.getCacheObject(OssConstant.OSS_CACHE_NAMES, "default");
        if (StringUtils.isEmpty(configKey)) {
            throw new OssException("文件存储服务类型无法找到!");
        }
        return instance(configKey);
    }

    /**
     * 根据类型获取实例
     */
    public static OssClient instance(String configKey) {
//        String json = CacheUtils.get(CacheNames.SYS_OSS_CONFIG, configKey);
//        if (json == null) {
//            throw new OssException("系统异常, '" + configKey + "'配置信息不存在!");
//        }
        OssProperties properties = RedisUtils.getCacheObject(OssConstant.OSS_CACHE_NAMES, configKey);
        // 使用租户标识避免多个租户相同key实例覆盖
        String key = properties.getTenantId() + ":" + configKey;
        OssClient client = CLIENT_CACHE.get(key);
        if (client == null) {
            CLIENT_CACHE.put(key, new OssClient(configKey, properties));
            log.info("创建OSS实例 key => {}", configKey);
            return CLIENT_CACHE.get(key);
        }
        // 配置不相同则重新构建
        if (!client.checkPropertiesSame(properties)) {
            CLIENT_CACHE.put(key, new OssClient(configKey, properties));
            log.info("重载OSS实例 key => {}", configKey);
            return CLIENT_CACHE.get(key);
        }
        return client;
    }

}
