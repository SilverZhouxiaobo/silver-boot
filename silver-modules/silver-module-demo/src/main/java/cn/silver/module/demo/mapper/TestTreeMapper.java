package cn.silver.module.demo.mapper;

import cn.silver.framework.mybatis.annotation.DataColumn;
import cn.silver.framework.mybatis.annotation.DataPermission;
import cn.silver.framework.mybatis.mapper.BaseMapperPlus;
import cn.silver.module.demo.domain.TestTree;
import cn.silver.module.demo.domain.vo.TestTreeVo;

/**
 * 测试树表Mapper接口
 *
 * @author Lion Li
 */
@DataPermission({
    @DataColumn(key = "deptName", value = "dept_id"),
    @DataColumn(key = "userName", value = "user_id")
})
public interface TestTreeMapper extends BaseMapperPlus<TestTree, TestTreeVo> {

}
