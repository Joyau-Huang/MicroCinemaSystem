package com.huang.controller.admin;

import com.huang.entity.result.Result;
import com.huang.entity.vo.AppealVo;
import com.huang.service.AppealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin/appeal")
public class AppealManageController {
    @Autowired
    private AppealService appealService;
    @GetMapping("/all")
    public Result<List<AppealVo>> getAll() {
        List<AppealVo> list = appealService.getAll();
        return Result.success(list);
    }
    @GetMapping("/finish")
    public Result finish(@RequestParam Integer id){
        appealService.update(id);
        return Result.accomplish();
    }
}
