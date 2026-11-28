package cn.silver.framework.translation.helper.impl;

import cn.silver.framework.translation.annotation.TranslationType;
import cn.silver.framework.translation.constant.TransConstant;
import cn.silver.framework.translation.helper.TranslationInterface;
import cn.silver.module.oss.service.OssService;
import lombok.RequiredArgsConstructor;

/**
 * OSS翻译实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@TranslationType(type = TransConstant.OSS_ID_TO_URL)
public class OssUrlTranslationImpl implements TranslationInterface<String> {

    private final OssService ossService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String ids) {
            return ossService.selectUrlByIds(ids);
        } else if (key instanceof Long id) {
            return ossService.selectUrlByIds(id.toString());
        }
        return null;
    }
}
