package com.huang.service;

import com.huang.entity.dto.*;
import com.huang.entity.pojo.*;
import com.huang.entity.vo.*;

import java.util.List;
import java.util.Map;

public interface OrdersService {
    List<BaseOrdersVo> getUserAllOrdersBaseInfo(Integer id);

    void add(AddMembershipOrdersDto dto);

    void addBoxOrders(AddBoxOrdersDto dto);

    MyOrders selectByOrderNoAndType(String ordersNumber, String ordersType);

    OrdersFather selectOrderByNumberAndType(String outTradeNo, String globalOrdersType);

    BoxReserveOrders getOrdersByBoxOrderId(Integer ordersId);

    MembershipOrders getOrdersByMsOrderId(Integer ordersId);

    void updateBro(BoxReserveOrders bro);

    void updateMso(MembershipOrders mso);

    void addSnackOrder(AddSnackOrderDto dto);

    SnackOrder getOrdersBySnackOrdersId(Integer ordersId);

    void updateSo(SnackOrder so);

    void cancelByIdAndType(DeleteOrdersDto dto);

    List<BaseOrdersVo> getAllBoxOrderByFilter(OrderQueryParams parma);

    List<BaseOrdersVo> getAllMsOrderByFilter(OrderQueryParams params);

    MembershipOrders getOrderByMsOrderId(Integer id);

    List<BaseOrdersVo> getAllSncackOrderByFilter(OrderQueryParams params);

    SnackOrderVo getOrdersDetailByOrderId(Integer orderId);

    List<ReceiveOrderVo> queryBoxOrderByBoxId(Integer boxId);

    List<ReceiveOrderVo> getAllIngOrdersByHall(Integer id);

    void receiveOrderById(Integer id);

    void rejectOrderById(RejectOrderDto dto);

    void batchDeleteBoxOrder(List<Integer> ids);

    WorkspaceDataVo getAllWorkSpaceData();

    void updateSnackSaleCount(Integer orderId);

    List<BoxReserveOrders> getAllBoxOrderByEmp(Integer id, Byte role);

    List<SnackOrder> getAllSnackOrderByUser(Integer userId);

    List<SnackOrdersDetail> getDetailBySnackOrderId(Integer orderId);

    void updateSnackFinishedById(Integer orderId);

    void updateBoxFinishedById(Integer orderId);
}
