package cn.silver.framework.core.enums;

import cn.silver.framework.core.model.DictModel;
import cn.silver.framework.core.utils.StreamUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author zhouxiaobo
 */
@Getter
@AllArgsConstructor
public enum SystemResultEnums {
    /**
     * 正常
     */
    SUCCESS("00", "成功"),

    FAIL("01", "失败");

    private final String code;
    private final String name;

    public static List<DictModel> getModels() {
        return StreamUtils.toList(Arrays.asList(values()), item -> new DictModel(item.name, item.code));
    }
}
