package com.huang.controller.user;

import com.huang.entity.pojo.UserAppeal;
import com.huang.entity.result.Result;
import com.huang.service.AppealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/appeal")
public class AppealController {
    @Autowired
    private AppealService appealService;
    @PostMapping("/add")
    public Result add(@RequestBody UserAppeal appeal){
        appealService.add(appeal);
        return Result.accomplish();
    }

    /**
     * 查询一个用户的全部申诉
     */
    @GetMapping("/list")
    public Result<List<UserAppeal>> list(@RequestParam Integer id) {
        List<UserAppeal> list = appealService.getByUserId(id);
        return Result.success(list);
    }

    /**
     * 撤回
     */
    @GetMapping("/recall")
    public Result recall(@RequestParam Integer id) {
        appealService.logicDelete(id);
        return Result.accomplish();
    }

}
