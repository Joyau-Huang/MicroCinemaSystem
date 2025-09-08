package com.huang.controller.admin;

import com.huang.annotation.AutoLog;
import com.huang.entity.dto.OrderQueryParams;
import com.huang.entity.dto.RejectOrderDto;
import com.huang.entity.pojo.*;
import com.huang.entity.result.Result;
import com.huang.entity.vo.BaseOrdersVo;
import com.huang.entity.vo.ReceiveOrderVo;
import com.huang.entity.vo.SnackOrderVo;
import com.huang.entity.vo.WorkspaceDataVo;
import com.huang.enumeration.OperationType;
import com.huang.service.OrdersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
@Slf4j
public class OrderManageController {
    @Autowired
    private OrdersService ordersService;
    @PostMapping("/boxOrderList")
    public Result<List<BaseOrdersVo>> getAllBoxOrders(@RequestBody OrderQueryParams parma) {
        log.warn("param -> {}", parma);
        List<BaseOrdersVo> list = ordersService.getAllBoxOrderByFilter(parma);
        return Result.success(list);
    }
    @PostMapping("/msList")
    public Result<List<BaseOrdersVo>> getAllMsOrders(@RequestBody OrderQueryParams params) {
        List<BaseOrdersVo> list = ordersService.getAllMsOrderByFilter(params);
        return Result.success(list);
    }
    @PostMapping("/snackList")
    public Result<List<BaseOrdersVo>> getAllSnackOrders(@RequestBody OrderQueryParams params) {
        List<BaseOrdersVo> list = ordersService.getAllSncackOrderByFilter(params);
        return Result.success(list);
    }

    @GetMapping("/boxOrderInfo/{id}")
    public Result<BoxReserveOrders> getBoxOrderInfo(@PathVariable Integer id) {
        BoxReserveOrders bro = ordersService.getOrdersByBoxOrderId(id);
        return Result.success(bro);
    }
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
     * 根据包厢id查询开始时间在今天且审核通过的订单
     */
    @GetMapping("/queryByBoxId")
    public Result<List<ReceiveOrderVo>> queryByBoxId(@RequestParam Integer boxId){
        List<ReceiveOrderVo> list = ordersService.queryBoxOrderByBoxId(boxId);
        return Result.success(list);
    }

    /**
     * 获取一个影厅的所有未接单（不包括已拒单）
     */
    @GetMapping("/ingOrder/{id}")
    public Result<List<ReceiveOrderVo>> getAllIngOrdersByHall(@PathVariable Integer id) {
        List<ReceiveOrderVo> list  =ordersService.getAllIngOrdersByHall(id);
        return Result.success(list);
    }

    /**
     * 根据订单id接单
     */
    @AutoLog(value = OperationType.inject, operationModule = "订单模块", description = "接单")
    @GetMapping("/receive")
    public Result receiveOrder(@RequestParam Integer id) {
        ordersService.receiveOrderById(id);
        return Result.accomplish();
    }

    /**
     * 拒单
     */
    @AutoLog(value = OperationType.reject, operationModule = "订单模块", description = "拒单")
    @PostMapping("/reject")
    public Result rejectOrders(@RequestBody RejectOrderDto dto){
        ordersService.rejectOrderById(dto);
        return Result.accomplish();
    }
    /**
     * 查询工作台需要的全部数据
     */
    @GetMapping("/workspaceData")
    public Result<WorkspaceDataVo> getWorkspaceData() {
        WorkspaceDataVo vo = ordersService.getAllWorkSpaceData();
        return Result.success(vo);
    }

    /**
     * 查询某个员工（或管理员）手上的全部（包厢）订单数据
     */
    @GetMapping("/getAllBoxOrderByEmp")
    public Result<List<BoxReserveOrders>> getAllBoxOrderByEmp(@RequestParam Integer id, @RequestParam Byte role) {
        List<BoxReserveOrders> list = ordersService.getAllBoxOrderByEmp(id, role);
        return Result.success(list);
    }

    /**
     * 查询一个用户的所有未完成的零食订单
     */
    @GetMapping("/allSnackOrderByUser")
    public Result<List<SnackOrder>> allSnackOrderByUser(@RequestParam Integer userId) {
        List<SnackOrder> list = ordersService.getAllSnackOrderByUser(userId);
        return Result.success(list);
    }

    /**
     * 根据零食订单的id获取这个订单的零食明细数据
     */
    @GetMapping("/snackDetailByOrderId")
    public Result<List<SnackOrdersDetail>> getDetailBySnackOrderId(@RequestParam Integer orderId){
        List<SnackOrdersDetail> list = ordersService.getDetailBySnackOrderId(orderId);
        return Result.success(list);
    }

    /**
     * 完成一个零食订单
     */
    @AutoLog(value = OperationType.finish, operationModule = "跟单模块", description = "完成一个零食订单")
    @GetMapping("/finishedSnackOrder")
    public Result finishedSnackOrder(@RequestParam Integer orderId) {
        ordersService.updateSnackFinishedById(orderId);
        return Result.accomplish();
    }

    /**
     * 完成一个包厢订单
     */
    @AutoLog(value = OperationType.finish, operationModule = "跟单模块", description = "完成一个包厢订单")
    @GetMapping("/finishedBoxOrder")
    public Result finishedBoxOrder(@RequestParam Integer orderId){
        ordersService.updateBoxFinishedById(orderId);
        return Result.accomplish();
    }

}
