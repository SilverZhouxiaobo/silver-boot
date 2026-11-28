package cn.silver.framework.translation.helper.impl;

import cn.silver.framework.translation.annotation.TranslationType;
import cn.silver.framework.translation.constant.TransConstant;
import cn.silver.framework.translation.helper.TranslationInterface;
import cn.silver.module.system.service.UserService;
import lombok.RequiredArgsConstructor;

/**
 * 用户名翻译实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@TranslationType(type = TransConstant.USER_ID_TO_NAME)
public class UserNameTranslationImpl implements TranslationInterface<String> {

    private final UserService userService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String id) {
            return userService.selectUserNameById(id);
        }
        return null;
    }
}
