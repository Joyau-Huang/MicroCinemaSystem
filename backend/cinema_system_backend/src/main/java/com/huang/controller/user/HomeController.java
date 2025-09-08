package com.huang.controller.user;

import com.huang.entity.dto.LbtDto;
import com.huang.entity.pojo.Notice;
import com.huang.entity.result.Result;
import com.huang.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/home")
public class HomeController {
    @Autowired
    private SettingService settingService;
    @GetMapping("/lbt")
    public Result<List<LbtDto>> getAll(){
        List<LbtDto> list = settingService.getAllLbt();
        return Result.success(list);
    }
    @GetMapping("/notices")
    public Result<List<Notice>> getNotices() {
        List<Notice> list = settingService.getAllNotice();
        return Result.success(list);
    }
}
