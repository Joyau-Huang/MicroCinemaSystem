package com.huang.controller.user;

import com.huang.entity.dto.*;
import com.huang.entity.pojo.BoxReserveOrders;
import com.huang.entity.pojo.MembershipOrders;
import com.huang.entity.result.Result;
import com.huang.entity.vo.BaseOrdersVo;
import com.huang.entity.vo.SnackOrderVo;
import com.huang.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/orders")
public class OrdersController {
    @Autowired
    private OrdersService ordersService;
    /**
     * 获取一个用户的所有订单的基础信息
     * 会员订单 + 包厢订单 + 零食订单
     */
    @GetMapping("/list/{id}")
    public Result<List<BaseOrdersVo>> getAllOrders(@PathVariable Integer id){
        List<BaseOrdersVo> list =  ordersService.getUserAllOrdersBaseInfo(id);
        return Result.success(list);
    }

    /**
     * 添加一个会员订单
     */
    @PostMapping("/addMembership")
    public Result addMembershipOrders(@RequestBody AddMembershipOrdersDto dto) {
        ordersService.add(dto);
        return Result.accomplish();
    }

    /**
     * 添加一个包厢预定订单
     */
    @PostMapping("/addBoxReserve")
    public Result addBoxReserve(@RequestBody AddBoxOrdersDto dto){
        ordersService.addBoxOrders(dto);
        return Result.accomplish();
    }

    /**
     * 添加零食订单
     */
    @PostMapping("/addSnackOrders")
    public Result addSnackOrders(@RequestBody AddSnackOrderDto dto){
        System.out.println(dto);
        ordersService.addSnackOrder(dto);
        return Result.accomplish();
    }

    @PostMapping("/cancel")
    public Result cancelOrders(@RequestBody DeleteOrdersDto dto){
        ordersService.cancelByIdAndType(dto);
        return Result.accomplish();
    }

    /**
     * 获取一个包厢订单的详细信息
     */
    @GetMapping("/boxOrderInfo/{id}")
    public Result<BoxReserveOrders> getBoxOrderInfoById(@PathVariable Integer id){
        BoxReserveOrders bro = ordersService.getOrdersByBoxOrderId(id);
        return Result.success(bro);
    }

    /**
     * 获取一个会员订单的详细信息
     */
    @GetMapping("/msOrderInfo/{id}")
    public Result<MembershipOrders> getMsOrderInfo(@PathVariable Integer id){
        MembershipOrders mso = ordersService.getOrderByMsOrderId(id);
        return Result.success(mso);
    }

    @GetMapping("/snackOrderInfo/{id}")
    public Result<SnackOrderVo> getSnackOrderInfo(@PathVariable Integer id) {
        SnackOrderVo sov = ordersService.getOrdersDetailByOrderId(id);
        return Result.success(sov);
    }

    /**
     * 删除一个用户的所有已拒单
     */
    @DeleteMapping("/deleteReject/{ids}")
    public Result deleteRejectOrdersByUserId(@PathVariable List<Integer> ids){
        System.out.println("批量删除ids: " + ids);
        ordersService.batchDeleteBoxOrder(ids);  // 批量删除包厢订单
        return Result.accomplish();
    }
}
