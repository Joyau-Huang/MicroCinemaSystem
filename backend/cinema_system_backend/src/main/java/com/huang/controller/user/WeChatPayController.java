package com.huang.controller.user;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.RandomUtil;
import com.huang.entity.pojo.*;
import com.huang.entity.result.Result;
import com.huang.service.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * 微信支付，模拟
 */
@RestController
@Slf4j
@RequestMapping("/user/wechatPay")
public class WeChatPayController {
    @Resource
    private OrdersService ordersService;
    @Resource
    private MembershipService membershipService;
    @Resource
    private UserService userService;
    @Resource
    private MovieService movieService;
    @Resource
    private BoxService boxService;

    /**
     * 这个方法用于模拟微信支付，其实就相当于是支付宝回调，用于快速测试
     * @param orderType 订单类型
     * @param orderNumber 商户订单号
     * @return result
     */
    @GetMapping("/boxOrder")
    @Transactional
    public Result payedBoxOrder(@RequestParam String orderType, @RequestParam String orderNumber) {
        log.warn("微信支付，接收到参数-> {}, {}", orderType, orderNumber);
        // 由于使用模拟，支付时间和支付编号需要手动指定
        LocalDateTime payTime = LocalDateTime.now();
        String prefix = "weChat";
        String suffix = RandomUtil.randomNumbers(6);
        String tradeNo = prefix + suffix;
        // 根据订单号和订单类型查询刚刚支付的订单数据
        OrdersFather orders =  ordersService.selectOrderByNumberAndType(orderNumber, orderType);
        log.warn("订单为空? -> {}", orders == null);
        if(orders != null){  // 订单不为空
            // 获取订单id
            Integer ordersId = orders.getOrderId();
            log.warn("获取到订单id -> {}", ordersId);
            if(orders instanceof BoxReserveOrders) {
                // 根据订单id，获取唯一订单记录
                BoxReserveOrders bro =  ordersService.getOrdersByBoxOrderId(ordersId);
                bro.setPayChannel("微信支付");
                bro.setStatus(Byte.valueOf("1"));
                bro.setPayTime(payTime);
                bro.setPayId(tradeNo);
                ordersService.updateBro(bro);
                // 更新电影表，给一个movieId所代表的count数量加上1
                Integer movieId = bro.getMovieId();
                movieService.updateCountById(movieId);
                // 更新用户表，给下单用户的观影次数加上1
                Integer userId = bro.getUserId();
                userService.plusViewingById(userId);
                // 更新包厢表，给包厢预定次数加上1
                Integer boxId = bro.getBoxId();
                boxService.plusCountByBoxId(boxId);
            }else if(orders instanceof MembershipOrders){
                MembershipOrders mso = ordersService.getOrdersByMsOrderId(ordersId);
                // 会员订单，还需要操作，会员用户的关联表
                mso.setStatus(Byte.valueOf("1"));
                mso.setPayChannel("微信支付");
                mso.setPayId(tradeNo);
                mso.setPayTime(payTime);
                mso.setFinished(Byte.valueOf("1"));  // 会员订单支付则设为已完成
                ordersService.updateMso(mso);
                // 更新用户与会员的关系
                Integer userId = mso.getUserId();
                Integer msId = mso.getMembershipId();
                MemberShip membershipObj = membershipService.getInfoById(msId);// 根据会员id获取会员详细信息
                // 根据会员id和用户id生成会员号
                String membershipNumber = membershipService.generatorNumberById(msId, userId);
                LocalDateTime pastTime =  membershipService.getPastTimeByPeriod(membershipObj.getPeriod());  // 根据周期计算过期时间
                UserMembership ums = new UserMembership();
                ums.setUserId(userId);
                ums.setMembershipType(membershipObj.getType());
                ums.setMembershipId(msId);
                ums.setPastTime(pastTime);
                ums.setMembershipNumber(membershipNumber);
                membershipService.setRelateWithUser(ums);
            }else {
                // 零食订单
                // 根据订单id，获取唯一的订单记录
                SnackOrder so =  ordersService.getOrdersBySnackOrdersId(ordersId);
                so.setStatus(Byte.valueOf("1"));
                so.setPayTime(payTime);
                so.setPayChannel("支付宝支付");
                so.setPayId(tradeNo);
                // 更新零食表，需要对销量进行累加
                ordersService.updateSnackSaleCount(ordersId);
                // 更新零食订单表
                ordersService.updateSo(so);
            }
        }
        return Result.accomplish();
    }
}
