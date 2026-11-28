package cn.silver.framework.translation.helper.impl;

import cn.silver.framework.translation.annotation.TranslationType;
import cn.silver.framework.translation.constant.TransConstant;
import cn.silver.framework.translation.helper.TranslationInterface;
import cn.silver.module.system.service.DeptService;
import lombok.RequiredArgsConstructor;

/**
 * 部门翻译实现
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@TranslationType(type = TransConstant.DEPT_ID_TO_NAME)
public class DeptNameTranslationImpl implements TranslationInterface<String> {

    private final DeptService deptService;

    @Override
    public String translation(Object key, String other) {
        if (key instanceof String ids) {
            return deptService.selectDeptNameByIds(ids);
        }
        return null;
    }
}
