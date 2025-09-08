package com.huang.controller.admin;

import com.huang.annotation.AutoLog;
import com.huang.entity.pojo.Box;
import com.huang.entity.result.Result;
import com.huang.enumeration.OperationType;
import com.huang.service.BoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/box")
public class BoxController {
    @Autowired
    private BoxService boxService;

    /**
     * 获取一个影厅的全部包厢信息
     */
    @GetMapping("/{id}")
    public Result<List<Box>> getById(@PathVariable Integer id) {
        List<Box> list = boxService.getById(id);
        return Result.success(list);
    }

    @AutoLog(value = OperationType.update, operationModule = "影厅模块", description = "修改包厢信息")
    @PostMapping("/update")
    public Result update(@RequestBody Box box) {
        boxService.update(box);
        return Result.accomplish();
    }

    /**
     * 添加包厢信息
     */
    @AutoLog(value = OperationType.insert, operationModule = "影厅模块", description = "新增包厢")
    @PostMapping("/add")
    public Result addBox(@RequestBody Box box) {
        boxService.add(box);
        return Result.accomplish();
    }

    /**
     * 删除包厢信息
     */
    @AutoLog(value = OperationType.delete, operationModule = "影厅模块", description = "删除一个包厢")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        boxService.delete(id);
        return Result.accomplish();
    }
}
