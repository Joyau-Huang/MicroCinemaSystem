package com.huang.controller.user;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.huang.entity.pojo.*;
import com.huang.entity.result.Result;
import com.huang.entity.vo.SnackSaleCountVo;
import com.huang.properties.AlipayProperty;
import com.huang.service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@RestController
@RequestMapping("/user/alipay")
@Slf4j
public class AlipayController {
    /**
     * 一些固定的参数
     */
    private static final String  GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    private static final String FORMAT = "JSON";
    private static final String CHARSET = "UTF-8";
    private static final String SIGN_TYPE = "RSA2";
    @Autowired
    private AlipayProperty pro;
    @Autowired
    private OrdersService ordersService;
    @Autowired
    private MembershipService membershipService;
    @Autowired
    private UserService userService;
    private static final Lock lock = new ReentrantLock(); // 互斥锁
    private static String globalOrdersType;
    @Autowired
    private MovieService movieService;
    @Autowired
    private BoxService boxService;

    @GetMapping("/getOrdersType")
    public Result getOrdersType(@RequestParam String ordersType) {
        lock.lock();  // 加锁
        try {
            if(ordersType == null) {
                throw new IllegalArgumentException("参数ordersType错误");
            }
            globalOrdersType = ordersType;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            lock.unlock();  // 释放锁
        }
        return Result.accomplish();
    }
    /**
     * 订单支付
     * 参数1：唯一的订单编号
     * 加上锁，否则对全局变量ordersType的修改是不安全的
     */
    @GetMapping("/pay")
    public void pay(String ordersNumber, HttpServletResponse response) throws AlipayApiException, IOException {
        log.warn("执行pay方法, ordersNumber -> {}", ordersNumber);
        // 加锁
        lock.lock();
       try {
           // 根据订单号查询订单信息
           MyOrders orders = ordersService.selectByOrderNoAndType(ordersNumber, globalOrdersType);
           if(orders == null){
               log.warn("支付宝支付，获取订单失败");
               return; // 如果该订单号代表的订单不存在，则不执行支付操作
           }
           log.warn("获取到全局订单类型 -> {}", globalOrdersType);
           // 创建client,通用SDK提供的client,负责调用支付宝的api
           AlipayClient alipayClient = new DefaultAlipayClient(GATEWAY_URL,
                   pro.getAppId(),
                   pro.getAppPrivateKey(),
                   FORMAT,
                   CHARSET,
                   pro.getAlipayPublicKey(),
                   SIGN_TYPE
           );
           // 创建request并设置request参数
           AlipayTradePagePayRequest request = new AlipayTradePagePayRequest(); // 发送请求的request类
           request.setNotifyUrl(pro.getNotifyUrl()); // 设置回调接口
           JSONObject bizContent = new JSONObject(); // 创建一个JSON对象，封装请求的数据
           bizContent.put("out_trade_no", orders.getOrdersNumber());  // 我们自己生成的订单编号
           bizContent.put("total_amount", orders.getPrice()); // 订单的总金额
           bizContent.put("subject", orders.getGoodsName());   // 支付的名称
           bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY"); // 固定配置
           request.setBizContent(bizContent.toString());
           request.setReturnUrl("http://localhost:5174/paySuccess"); // 本次请求执行完成之后，跳转到哪个页面地址
           // 执行请求，拿到响应的结果，返回给浏览器
           String form = "";
                // 这里的异常捕获放到上层了，方便释放锁
               form = alipayClient.pageExecute(request).getBody(); // 调用SDK生成表单，这里client调用pageExecute之后返回的是repsonse对象

           response.setContentType("text/html;charset=" + CHARSET);  // 设置响应格式是一个html页面
           PrintWriter pw = response.getWriter();  // 从HTTPServletResponse对象中获取一个流
           pw.write(form); // 把生成的表单通过流渲染到浏览器中
           pw.flush(); // 刷新页面
           pw.close(); // 释放资源
       }catch (Exception e) {
           e.printStackTrace();
       }finally {
           lock.unlock();  // 释放锁
       }
    }

    /**
     * 调用支付宝进行支付之后的通知处理
     */
    @Transactional
    @PostMapping("/notify")  // 注意这个地址就是在配置文件中配置的notifyUrl
    public void payNotify(HttpServletRequest request) throws AlipayApiException {
        if(request.getParameter("trade_status").equals("TRADE_SUCCESS")) {   // 注意，这个请求是支付宝对我们的这个接口发起的，支付宝向我们发送的这条请求携带了很多参数，其中，如果trade_status这个键所对应的值是TRADE_SUCCESS，就表示交易成功，交易成功，我们才执行回调，否则不执行，所以我们需要在这里进行判断
            System.out.println("---------支付宝异步回调-----------");
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                params.put(name, request.getParameter(name));
            }
            String sign = params.get("sign");
            String content = AlipaySignature.getSignCheckContentV1(params);
            boolean checkSignature = AlipaySignature.rsa256CheckContent(content, sign,pro.getAlipayPublicKey(), "UTF-8" );
            // 支付宝验签
            if(checkSignature) {
                // 验签通过
                System.out.println("交易名称： " + params.get("subject"));
                System.out.println("交易状态： " + params.get("trade_status"));
                System.out.println("支付宝交易凭证号： " + params.get("trade_no"));
                System.out.println("商户订单号： " + params.get("out_trade_no"));
                System.out.println("交易金额： " + params.get("total_amount"));
                System.out.println("买家在支付宝唯一id： " + params.get("buyer_id"));
                System.out.println("买家付款时间： " + params.get("gmt_payment"));
                System.out.println("买家付款金额： " + params.get("buyer_pay_amount"));

                String outTradeNo = params.get("out_trade_no");
                String gmtPayment = params.get("gmt_payment");
                LocalDateTime payTime = StringToLocalDateTime(gmtPayment); // 将字符串的日期格式进行转化
                String tradeNo = params.get("trade_no");
                System.out.println("全局订单类型 -> " + globalOrdersType);
                // 更新订单状态为已支付，设置支付信息
                // 根据订单号和订单类型查询刚刚支付的订单数据
                OrdersFather orders =  ordersService.selectOrderByNumberAndType(outTradeNo, globalOrdersType);
                log.warn("订单为空? -> {}", orders == null);
                if(orders != null){  // 订单不为空
                    // 获取订单id
                    Integer ordersId = orders.getOrderId();
                    log.warn("获取到订单id -> {}", ordersId);
                    if(orders instanceof BoxReserveOrders) {
                        // 根据订单id，获取唯一订单记录
                        BoxReserveOrders bro =  ordersService.getOrdersByBoxOrderId(ordersId);
                        bro.setPayChannel("支付宝支付");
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
                        mso.setPayChannel("支付宝支付");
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
                        // todo: 未进行测试
                        ordersService.updateSnackSaleCount(ordersId);
                        // 更新零食订单表
                        ordersService.updateSo(so);
                    }
                }
            }
        }
    }



    /**
     * 把字符串类型的日期转换成LocalDateTime类型
     * 这里的String类型的time格式为yyyy-MM-dd HH:mm:ss
     * 这个方法使用了Hutools包的方法
     */
    private LocalDateTime StringToLocalDateTime(String time) {
        DateTime dt = DateUtil.parse(time);
        // Date对象转换为LocalDateTime
        return LocalDateTimeUtil.of(dt);
    }

}
