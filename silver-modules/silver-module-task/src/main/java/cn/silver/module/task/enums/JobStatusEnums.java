package cn.silver.module.task.enums;

import cn.silver.framework.core.model.DictModel;
import cn.silver.framework.core.utils.StreamUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * @author zhouxiaobo
 */

@Getter
@AllArgsConstructor
public enum QuartzStatusEnums {
	/**
	 * 正常
	 */
	QUARTZ_NORMAL("00", "正常"),
	/**
	 * 暂停
	 */
	QUARTZ_PAUSE("01", "暂停"),
	;
	private final String code;
	private final String name;
	
	public static List<DictModel> getModels() {
		return StreamUtils.toList(Arrays.asList(values()), item -> new DictModel(item.name, item.code));
	}
}
