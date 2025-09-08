package com.huang.controller.user;

import com.huang.entity.pojo.Snack;
import com.huang.entity.result.Result;
import com.huang.service.SnackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/snack")
public class UserSnackController {
    @Autowired
    private SnackService snackService;
    @GetMapping
    public Result getAllSnackData() {
        // 查询售卖中的零食
        List<Snack> list = snackService.listStatusNormal();
        return Result.success(list);
    }
}
