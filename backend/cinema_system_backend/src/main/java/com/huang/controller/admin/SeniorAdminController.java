package com.huang.controller.admin;

import com.huang.entity.dto.LoginAdmin;
import com.huang.entity.pojo.SeniorAdmin;
import com.huang.entity.result.Result;
import com.huang.service.SeniorAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 高级管理员相关操作接口
 */
@RestController
@RequestMapping("/admin/sa")
public class SeniorAdminController {
    @Autowired
    private SeniorAdminService saService;
    /**
     * 登录
     * 三种角色都能通过这个接口进行登录
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginAdmin admin) {
        String token = saService.login(admin);
        return Result.success(token);
    }

    /**
     * 新增高管
     */
    @PostMapping("/add")
    public Result addSa(@RequestBody SeniorAdmin sa) {
        saService.add(sa);
        return Result.accomplish();
    }

    /**
     * 查询全部
     */
    @GetMapping("/list")
    public Result<List<SeniorAdmin>> list() {
        List<SeniorAdmin> list = saService.list();
        return Result.success(list);
    }

    /**
     * 删除一个
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        saService.delete(id);
        return Result.accomplish();
    }
}
