package com.huang.controller.user;

import com.huang.entity.pojo.MemberShip;
import com.huang.entity.result.Result;
import com.huang.entity.vo.MemberShipVo;
import com.huang.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController(value = "userMembership")
@RequestMapping("/user/membership")
public class MembershipController {
    @Autowired
    private MembershipService membershipService;
    @GetMapping
    public Result<List<MemberShip>> list() {
        List<MemberShip> list =  membershipService.list();
        return Result.success(list);
    }

    /**
     * 获取一个用户的所有未过期会员
     */
    @GetMapping("/self/{id}")
    public Result<List<MemberShipVo>> getSelf(@PathVariable Integer id) {
        List<MemberShipVo> list = membershipService.getAllByUserId(id);
        return Result.success(list);
    }
}
