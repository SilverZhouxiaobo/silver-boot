package cn.silver.framework.translation.helper.impl;

import cn.silver.framework.core.utils.StringUtils;
import cn.silver.framework.translation.annotation.TranslationType;
import cn.silver.framework.translation.constant.TransConstant;
import cn.silver.framework.translation.helper.TranslationInterface;
import cn.silver.module.configuration.service.DictService;
import lombok.RequiredArgsConstructor;

/**
 * 字典翻译实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@TranslationType(type = TransConstant.DICT_TYPE_TO_LABEL)
public class DictTypeTranslationImpl implements TranslationInterface<String> {

    private final DictService dictService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String dictValue && StringUtils.isNotBlank(other)) {
            return dictService.getDictLabel(other, dictValue);
        }
        return null;
    }
}
