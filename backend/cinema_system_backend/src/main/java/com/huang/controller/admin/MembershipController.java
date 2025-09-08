package com.huang.controller.admin;

import com.huang.entity.pojo.MemberShip;
import com.huang.entity.result.Result;
import com.huang.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController(value = "adminMembership")
@RequestMapping("/admin/membership")
public class MembershipController {
    @Autowired
    private MembershipService membershipService;
    @GetMapping
    public Result<List<MemberShip>> list() {
        List<MemberShip> list =  membershipService.list();
        return Result.success(list);
    }
    @PostMapping("/update")
    public Result update(@RequestBody MemberShip ms) {
        membershipService.update(ms);
        return Result.accomplish();
    }
    @PostMapping("/add")
    public Result add(@RequestBody MemberShip ms) {
        membershipService.add(ms);
        return Result.accomplish();
    }
    /**
     * 判断一种会员有没有被人使用
     */
    @GetMapping("/inUse/{id}")
    public Result<Boolean> inUse(@PathVariable Integer id){
        int count =  membershipService.countUserById(id);
        Boolean flag = count > 0;
        return Result.success(flag);
    }
    /**
     * 删除一条
     */
    @DeleteMapping("/{id}")
    public Result deleteMembershipById(@PathVariable Integer id){
        membershipService.deleteById(id);
        return Result.accomplish();
    }
}
