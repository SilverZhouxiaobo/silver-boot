package cn.silver.module.demo.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.silver.framework.core.validate.AddGroup;
import cn.silver.framework.core.validate.EditGroup;
import cn.silver.framework.core.validate.QueryGroup;
import cn.silver.framework.log.enums.OperateEnums;
import cn.silver.framework.openapi.model.Result;
import cn.silver.framework.web.controller.ApiController;
import cn.silver.framework.excel.utils.ExcelUtil;
import cn.silver.framework.idempotent.annotation.RepeatSubmit;
import cn.silver.framework.log.annotation.Log;
import cn.silver.module.demo.domain.bo.TestTreeBo;
import cn.silver.module.demo.domain.vo.TestTreeVo;
import cn.silver.module.demo.service.ITestTreeService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.Arrays;
import java.util.List;

/**
 * 测试树表Controller
 *
 * @author Lion Li
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/demo/tree")
public class TestTreeController extends ApiController {

    private final ITestTreeService testTreeService;

    /**
     * 查询测试树表列表
     */
    @SaCheckPermission("demo:tree:list")
    @GetMapping("/list")
    public Result<List<TestTreeVo>> list(@Validated(QueryGroup.class) TestTreeBo bo) {
        List<TestTreeVo> list = testTreeService.queryList(bo);
        return Result.ok(list);
    }

    /**
     * 导出测试树表列表
     */
    @SaCheckPermission("demo:tree:export")
    @Log(title = "测试树表", operate = OperateEnums.OSS_EXPORT)
    @GetMapping("/export")
    public void export(@Validated TestTreeBo bo, HttpServletResponse response) {
        List<TestTreeVo> list = testTreeService.queryList(bo);
        ExcelUtil.exportExcel(list, "测试树表", TestTreeVo.class, response);
    }

    /**
     * 获取测试树表详细信息
     *
     * @param id 测试树ID
     */
    @SaCheckPermission("demo:tree:query")
    @GetMapping("/{id}")
    public Result<TestTreeVo> getInfo(@NotNull(message = "主键不能为空")
                                 @PathVariable("id") Long id) {
        return Result.ok(testTreeService.queryById(id));
    }

    /**
     * 新增测试树表
     */
    @SaCheckPermission("demo:tree:add")
    @Log(title = "测试树表", operate = OperateEnums.ALTER_SAVE)
    @RepeatSubmit
    @PostMapping()
    public Result<Void> add(@Validated(AddGroup.class) @RequestBody TestTreeBo bo) {
        testTreeService.insertByBo(bo);
        return Result.ok();
    }

    /**
     * 修改测试树表
     */
    @SaCheckPermission("demo:tree:edit")
    @Log(title = "测试树表", operate = OperateEnums.ALTER_UPDATE)
    @RepeatSubmit
    @PutMapping()
    public Result<Void> edit(@Validated(EditGroup.class) @RequestBody TestTreeBo bo) {
        testTreeService.updateByBo(bo);
        return Result.ok();
    }

    /**
     * 删除测试树表
     *
     * @param ids 测试树ID串
     */
    @SaCheckPermission("demo:tree:remove")
    @Log(title = "测试树表", operate = OperateEnums.ALTER_DELETE)
    @DeleteMapping("/{ids}")
    public Result<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        testTreeService.deleteWithValidByIds(Arrays.asList(ids), true);
        return Result.ok();
    }
}
