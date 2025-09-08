package com.huang.service.impl;

import com.huang.constant.ErrorMessage;
import com.huang.constant.MembershipPrefixConstants;
import com.huang.constant.OrdersTypeConstants;
import com.huang.controller.SseController;
import com.huang.entity.dto.*;
import com.huang.entity.pojo.*;
import com.huang.entity.vo.*;
import com.huang.exception.EmployeeStatusException;
import com.huang.exception.OrderStatusException;
import com.huang.mapper.*;
import com.huang.service.OrdersService;
import com.huang.utils.DateUtil;
import com.huang.utils.OrdersNumberUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class OrdersServiceImpl implements OrdersService {
    @Autowired
    private OrdersMapper ordersMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private MembershipMapper msMapper;
    @Autowired
    private EmployeeMapper empMapper;
    @Autowired
    private DataStatMapper dataStatMapper;
    @Autowired
    private SnackMapper snackMapper;
    // 接单或拒单后给用户的sse通知和用户下单后给影厅管理员的通知
    @Autowired
    private SseController sseController;
    @Autowired
    private MovieHallMapper mhMapper;
    @Autowired
    private BoxMapper boxMapper;

    @Override
    public List<BaseOrdersVo> getUserAllOrdersBaseInfo(Integer id) {
        List<BaseOrdersVo> list = new ArrayList<>();
        // 获取该用户的所有会员订单
        List<BaseOrdersVo> msList =  ordersMapper.getMembershipOrdersByUserId(id);
        // 获取该用户的所有包厢订单
        List<BaseOrdersVo> boxList = ordersMapper.getBoxOrdersByUserId(id);
        // 获取该用户的所有零食订单
        List<BaseOrdersVo> snackList =  ordersMapper.getSnackOrdersByUserId(id);
        // 零食订单没有商品名称，全部补全为“自选零食”
        if(snackList != null && snackList.size() != 0) {
            for (BaseOrdersVo baseOrdersVo : snackList) {
                baseOrdersVo.setGoodsName("自选零食...");
            }
        }
        list.addAll(msList);
        list.addAll(boxList);
        list.addAll(snackList);
        return list;
    }

    /**
     * 添加一个会员订单
     */
    @Override
    public void add(AddMembershipOrdersDto dto) {
        // 属性拷贝
        MembershipOrders mo = new MembershipOrders();
        BeanUtils.copyProperties(dto, mo);
        // 补全字段
        mo.setFinished(Byte.valueOf("0"));
        // 订单号
        String ordersNumber = OrdersNumberUtil.generateOrderNo();
        mo.setOrdersNumber(ordersNumber);
        mo.setStatus(Byte.valueOf("0"));
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expireTime = now.plusMinutes(15L);
        mo.setCreateTime(now);
        mo.setExpireTime(expireTime);
        // 向订单表插入数据
        ordersMapper.insertToMembership(mo);
    }

    /**
     * 添加一个包厢预定的订单
     */
    @Override
    public void addBoxOrders(AddBoxOrdersDto dto) {
        // 属性拷贝
        BoxReserveOrders bro = new BoxReserveOrders();
        BeanUtils.copyProperties(dto, bro);
        // 解析开始时间
        String startTime_str = dto.getStartTime();  // 前端设置了该参数必传，这里不再校验
        LocalDateTime startTime = DateUtil.convertMillisToEastEightZone(startTime_str);  // 转换成LocalDateTime时间
        bro.setStartTime(startTime);
        // 计算总价
        BigDecimal singlePrice = dto.getPrice();
        BigDecimal span = dto.getSpan();
        BigDecimal totalPriceTemp = singlePrice.multiply(span);
        BigDecimal totalPrice = totalPriceTemp.setScale(2, RoundingMode.FLOOR);  // 向下舍入，保留两位小数
        bro.setAmount(totalPrice);  // 设置未优惠前的价格
        BigDecimal realPrice = calcRealPrice(totalPrice, dto.getUserId(), OrdersTypeConstants.boxOrderType);
        bro.setPrice(realPrice);
        // 设置审核状态
        bro.setChecking(Byte.valueOf("0"));
        // 设置其它属性
        bro.setFinished(Byte.valueOf("0"));
        bro.setStatus(Byte.valueOf("0"));
        bro.setOrdersNumber(OrdersNumberUtil.generateOrderNo());
        LocalDateTime now = LocalDateTime.now();
        bro.setCreateTime(now);  // 注意：包厢订单的过期时间再审核通过之后进行设置，而不是一下单就设置过期时间
        // 插入数据
        ordersMapper.insertToBoxOrder(bro);

        // 下单成功之后，对该影厅的管理员进行通知，注意，这里即使管理员请假也能接收到通知，只要前端不主动关闭管理系统
        Integer movieHall = dto.getMovieHall();
        Integer boxId = dto.getBoxId();
        // 获取包厢名
        Box box = boxMapper.getByBoxId(boxId);
        String boxName = box.getName();
        String msg = "您所在的影厅有新订单需要审核，包厢为 " + boxName + " ，请及时处理";
        // 获得该影厅管理员的id
        Integer adminId = mhMapper.getAdminId(movieHall);
        sseController.sendMsgToEmp(String.valueOf(adminId), msg);
    }

    /**
     * 根据订单号和订单类型，查询唯一的订单记录，返回三种订单的共同属性
     * @return  MyOrders
     */
    @Override
    public MyOrders selectByOrderNoAndType(String ordersNumber, String ordersType) {
        MyOrders orders = new MyOrders();
        // 判断查询哪张表
        if(OrdersTypeConstants.membershipOrderType.equals(ordersType)) {
            // 会员订单
            orders =  ordersMapper.selectByMembershipOrderNumber(ordersNumber);
        }else if (OrdersTypeConstants.boxOrderType.equals(ordersType)){
            // 包厢订单
            orders =  ordersMapper.selectByBoxOrderNumber(ordersNumber);
        }else {
            // 零食订单
            MyOrders snack =  ordersMapper.selectBySnackOrderNumber(ordersNumber);
            if(snack != null) {
                snack.setGoodsName("自选零食...");
            }
             orders = snack;
        }
        return orders;
    }

    /**
     * 根据订单号和订单类型，查询唯一的一条订单的订单id
     * @return 参数传递上面类型的订单，就返回什么类型的订单对象
     */
    @Override
    public OrdersFather selectOrderByNumberAndType(String outTradeNo, String globalOrdersType) {
        OrdersFather of = null;
        // 设置返回的对象类型
        if(OrdersTypeConstants.membershipOrderType.equals(globalOrdersType)) {
            of = new MembershipOrders();
            // 直接根据订单号查询订单id
            Integer orderId =  ordersMapper.getMSOrderIdByOrdersNumber(outTradeNo);
            of.setOrderId(orderId);
        }else if(OrdersTypeConstants.boxOrderType.equals(globalOrdersType)) {
            of = new BoxReserveOrders();
            Integer orderId =  ordersMapper.getBoxOrderIdByOrdersNumber(outTradeNo);
            of.setOrderId(orderId);
        }else {
            of = new SnackOrder();
            Integer orderId = ordersMapper.getSnackOrdersByNumber(outTradeNo);  // 根据订单号查询零食订单的id
            of.setOrderId(orderId);
        }
        return of;
    }

    /**
     * 根据id获取整条包厢订单数据
     */
    @Override
    public BoxReserveOrders getOrdersByBoxOrderId(Integer ordersId) {
        return ordersMapper.queryBoxOrdersById(ordersId);
    }

    /**
     * 根据id获取整条会员订单数据
     */
    @Override
    public MembershipOrders getOrdersByMsOrderId(Integer ordersId) {
        return ordersMapper.queryMsOrdersById(ordersId);
    }

    /**
     * 更新包厢订单的信息
     */
    @Override
    public void updateBro(BoxReserveOrders bro) {
        ordersMapper.updateBro(bro);
    }

    /**
     * 更新会员订单的信息
     */
    @Override
    public void updateMso(MembershipOrders mso) {
        ordersMapper.updateMso(mso);
    }
    /**
     * 更新零食订单表的信息
     */
    @Override
    public void updateSo(SnackOrder so) {
        ordersMapper.updateSo(so);
    }

    /**
     * 根据订单类型和订单id取消订单
     * 前端在还没有支付之前都可以取消订单
     */
    @Override
    @Transactional
    public void cancelByIdAndType(DeleteOrdersDto dto) {
        String ordersType = dto.getOrdersType();
        if(OrdersTypeConstants.boxOrderType.equals(ordersType)) {
            // 取消包厢订单
            ordersMapper.deleteBoxOrderById(dto.getId());
        }else if(OrdersTypeConstants.membershipOrderType.equals(ordersType)){
            // 取消会员订单
            ordersMapper.deleteMembershipOrdersById(dto.getId());
        }else {
            //取消零食订单
            // 删除订单明细表中的数据
            ordersMapper.deleteOrderDetailBySnackOrderId(dto.getId());
            // 删除零食订单表
            ordersMapper.deleteSnackOrderById(dto.getId());
        }
    }

    /**
     * 条件查询全部符合条件的包厢订单数据
     */
    @Override
    public List<BaseOrdersVo> getAllBoxOrderByFilter(OrderQueryParams parma) {
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        if(parma.getDateRange() != null && parma.getDateRange().length != 0) {
            String[] dateRange = parma.getDateRange();
            String startTimeMill = dateRange[0];
            String endTimeMill = dateRange[1];
            // long转LocalDateTime
            startTime = DateUtil.convertMillisToEastEightZone(startTimeMill);
            endTime = DateUtil.convertMillisToEastEightZone(endTimeMill);
        }
        return ordersMapper.queryBoxOrdersByFilter(parma.getOrdersNumber(), parma.getStatus(), parma.getFinished() , startTime, endTime);
    }

    /**
     * 会员订单条件查询
     */
    @Override
    public List<BaseOrdersVo> getAllMsOrderByFilter(OrderQueryParams params) {
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        if(params.getDateRange() != null && params.getDateRange().length != 0) {
            String[] dateRange = params.getDateRange();
            String startTimeMill = dateRange[0];
            String endTimeMill = dateRange[1];
            // long转LocalDateTime
            startTime = DateUtil.convertMillisToEastEightZone(startTimeMill);
            endTime = DateUtil.convertMillisToEastEightZone(endTimeMill);
        }
        return ordersMapper.queryMsOrdersByFilter(params.getOrdersNumber(), params.getStatus(), params.getFinished() , startTime, endTime);
    }

    /**
     * 根据会员订单id获取详细信息
     */
    @Override
    public MembershipOrders getOrderByMsOrderId(Integer id) {
        return ordersMapper.queryMsOrdersById(id);
    }

    /**
     * 条件查询全部零食订单的基础数据
     */
    @Override
    public List<BaseOrdersVo> getAllSncackOrderByFilter(OrderQueryParams params) {
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        if(params.getDateRange() != null && params.getDateRange().length != 0) {
            String[] dateRange = params.getDateRange();
            String startTimeMill = dateRange[0];
            String endTimeMill = dateRange[1];
            // long转LocalDateTime
            startTime = DateUtil.convertMillisToEastEightZone(startTimeMill);
            endTime = DateUtil.convertMillisToEastEightZone(endTimeMill);
        }
        return ordersMapper.querySnackOrdersByFilter(params.getOrdersNumber(), params.getStatus(), params.getFinished() , startTime, endTime);
    }

    /**
     * 根据订单id获取零食订单详细数据
     */
    @Override
    public SnackOrderVo getOrdersDetailByOrderId(Integer orderId) {
        SnackOrderVo sov = new SnackOrderVo();
        // 根据订单编号获取一些订单信息
        SnackOrder snackOrder = ordersMapper.querySnackOrdersById(orderId);
        sov.setId(snackOrder.getId());
        sov.setOrdersNumber(snackOrder.getOrdersNumber());
        sov.setCreateTime(snackOrder.getCreateTime());
        sov.setPrice(snackOrder.getPrice());   // 设置优惠后的价格
        sov.setPayChannel(snackOrder.getPayChannel());
        sov.setPayTime(snackOrder.getPayTime());
        sov.setStatus(snackOrder.getStatus());
        sov.setAmount(snackOrder.getAmount());  // 设置优惠前的价格
        // 根据订单id获取用户id
        Integer userId = ordersMapper.getUserIdBySnackOrderId(orderId);
        User user = userMapper.getById(userId);
        // 获取用户名和手机号
        sov.setUserName(user.getNickname());
        sov.setUserPhone(user.getPhone());
        // 查询订单明细表
        List<SnackVo> list = ordersMapper.querySnackDetailByOrderId(orderId);
        sov.setSnackVoList(list);
        return sov;
    }

    /**
     * 查询一个包厢的所有未接单
     */
    @Override
    public List<ReceiveOrderVo> queryBoxOrderByBoxId(Integer boxId) {
        LocalDate today = LocalDate.now();
        LocalDateTime startToday = LocalDateTime.of(today, LocalTime.MIN);
        LocalDateTime endToday = LocalDateTime.of(today, LocalTime.MAX);
        return ordersMapper.selectByBoxIdAndChecking(boxId, startToday, endToday);
    }

    /**
     * 获取一个影厅的所有未接单，排除已拒单
     */
    @Override
    public List<ReceiveOrderVo> getAllIngOrdersByHall(Integer id) {
        return ordersMapper.getAllIngOrderByHall(id);
    }

    /**
     * 接单
     * 为该订单分配接待人员（属于该影厅，且未请假的员工，包括管理员）
     * 接单成功之后，进行sse通知
     */
    @Override
    public void receiveOrderById(Integer id) {
        // 根据订单id查询该订单所属的影厅id
        Integer mhId = ordersMapper.getMovieHallIdByBoxOrderId(id);
        if(mhId == null) {
            throw new OrderStatusException(ErrorMessage.orderStatusIsError);
        }
        // 查询该影厅所有未请假的员工，包括管理员,这里只返回符合条件的员工id，注意，这里需要查询角色数据
        List<EmpIdAndRole> employees =  empMapper.selectAllNormalEmpByMovieHall(mhId);
        if(employees == null || employees.size() == 0) {
            throw new EmployeeStatusException(ErrorMessage.employeeStatusIsError);
        }
        // 查询出的员工数据不为空，比较谁的订单量最少（这里数据库中没有维护员工当前的订单数量，故简化为随机分配）
        Collections.shuffle(employees);
        EmpIdAndRole eir = employees.get(0);
        log.warn("orderService, 开始接单, 系统随机分配服务人员,id -> {}, role -> {}", eir.getId(), eir.getRole() == 2 ? "管理员" : "普通员工" );
        LocalDateTime expireTime = LocalDateTime.now().plusMinutes(15L);  // 设置过期时间
        ordersMapper.updateOrderCheckingById(id, expireTime,eir.getId(), eir.getRole());
        // 发送sse消息，需要一个客户端id和一个消息
        // 在sseController中已经设置了客户端id就是用户的id的字符串形式
        // 先根据包厢订单id获取这个订单对应的用户id
        Integer userId = ordersMapper.getUserIdByBoxOrderId(id);
        String message = "您有包厢订单审核通过了";
        sseController.sendMessageToClient(userId.toString(), message);
    }

    /**
     * 拒单
     * 拒单之后也需要进行sse通知
     */
    @Override
    public void rejectOrderById(RejectOrderDto dto) {
        ordersMapper.receiveOrderById(dto);
        // 进行sse通知
        Integer userId = ordersMapper.getUserIdByBoxOrderId(dto.getId());
        String message = "您有一个包厢订单被拒接，原因为：" + dto.getReason() + " 对此我们深感抱歉";
        sseController.sendMessageToClient(userId.toString(), message);
    }

    /**
     * 批量删除包厢订单
     */
    @Override
    public void batchDeleteBoxOrder(List<Integer> ids) {
        if(ids != null && ids.size() > 0) {
            for (Integer id : ids) {
                ordersMapper.deleteBoxOrderById(id);
            }
        }
    }

    /**
     * 查询工作台需要的全部数据
     */
    private BigDecimal getRealBigDecimal(BigDecimal number){  // 处理BigDecimal为null时，转为0
        if(number == null) {
            return BigDecimal.ZERO;
        }
        return number;
    }
    @Override
    public WorkspaceDataVo getAllWorkSpaceData() {
        WorkspaceDataVo vo = new WorkspaceDataVo();
        // 今日营收
        LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        BigDecimal boxIncome =  ordersMapper.calcTodayBoxIncome(startTime, endTime);  // 包厢营收
        BigDecimal snackIncome =  ordersMapper.calcTodaySnackIncome(startTime, endTime);  // 零食营收
        BigDecimal msIncome =  ordersMapper.calcTodayMsIncome(startTime, endTime);  // 会员营收
        BigDecimal todayTotalIncome = getRealBigDecimal(boxIncome).add(getRealBigDecimal(snackIncome)).add(getRealBigDecimal(msIncome));
        vo.setTodayTotalIncome(todayTotalIncome);
        // 今日订单已付款订单
        Integer todayTotalBoxOrder = ordersMapper.getTodayAllBoxOrdersNumber(startTime, endTime);
        Integer todayTotalSnackOrder = ordersMapper.getTodayAllSnackOrdersNumber(startTime, endTime);
        Integer todayTotalMsOrder = ordersMapper.getTodayAllMsOrdersNumber(startTime, endTime);
        Integer todayPayOrder = todayTotalBoxOrder + todayTotalSnackOrder + todayTotalMsOrder;
        vo.setTodayPayOrder(todayPayOrder);
        // 今日新增用户
        Integer userCount = userMapper.selectUserIncreByTimeScope(startTime, endTime);
        vo.setUserCount(userCount);
        // 当前待接单
        Integer orderNotReceive = ordersMapper.selectAllNotReceiveOrders();
        vo.setOrderNotReceive(orderNotReceive);
        // 今日已接单(指预定的开始时间在今日)
        Integer orderIsReceive = ordersMapper.selectToayAllReceiveOrders(startTime, endTime);
        vo.setOrderIsReceive(orderIsReceive);
        // 会员订单数（今日）
        vo.setMsOrderCount(todayTotalMsOrder);
        // 零食订单数（今日）
        vo.setSnackOrderCount(todayTotalSnackOrder);
        // 今日新增影厅数
        Integer hallAdd = dataStatMapper.selectTodayIncreMovieHall(startTime, endTime);
        // 当前影厅总数
        Integer hallTotal = dataStatMapper.selectMovieHallCount();
        // 当前电影总数
        Integer totalMovie = dataStatMapper.selectMovieCount();
        vo.setHallAdd(hallAdd);
        vo.setHallTotal(hallTotal);
        vo.setTotalMovie(totalMovie);
        return vo;
    }

    /**
     * 修改零食销量
     */
    @Override
    public void updateSnackSaleCount(Integer orderId) {
        List<SnackSaleCountVo> results = ordersMapper.selectSnackIdAndCountByOrderId(orderId);
        for (SnackSaleCountVo result : results) {
            Integer sid = result.getSid();
            Integer number = result.getNumber();
            // 查询该零食当前的总销量，在数据库中已经维护了销量最小为0，所以不会出现null值的情况
            Integer currentSaleCount =  snackMapper.getCurrentSaleCount(sid);  // 根据id获取一个零食的当前销量
            currentSaleCount += number;  // 更新销量
            snackMapper.updateSaleCountById(sid, currentSaleCount);
        }
    }

    /**
     * 根据服务人员id和角色查询订单列表
     */
    @Override
    public List<BoxReserveOrders> getAllBoxOrderByEmp(Integer id, Byte role) {
        return ordersMapper.getAllBoxOrderByEmp(id, role);
    }

    /**
     * 查询一个用户的所有未完成的零食订单
     */
    @Override
    public List<SnackOrder> getAllSnackOrderByUser(Integer userId) {
        return ordersMapper.getAllSnackOrderByUser(userId);
    }

    /**
     * 根据零食订单的id获取这个订单的零食明细数据
     */
    @Override
    public List<SnackOrdersDetail> getDetailBySnackOrderId(Integer orderId) {
        return ordersMapper.getDetailBySnackOrderId(orderId);
    }

    /**
     * 设置一个零食订单为已完成
     */
    @Override
    public void updateSnackFinishedById(Integer orderId) {
        ordersMapper.updateSnackFinishedById(orderId);
    }

    /**
     * 设置一个包厢订单为已完成
     */
    @Override
    public void updateBoxFinishedById(Integer orderId) {
        ordersMapper.updateBoxFinishedById(orderId);
    }

    /**
     * 添加一个零食订单，并补充订单明细表
     */
    @Override
    @Transactional
    public void addSnackOrder(AddSnackOrderDto dto) {
        SnackOrder so = new SnackOrder();
        so.setOrdersNumber(OrdersNumberUtil.generateOrderNo());
        so.setStatus(Byte.valueOf("0"));
        so.setUserId(dto.getUserId());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expireTime = now.plusMinutes(15L);
        so.setCreateTime(now);
        so.setExpireTime(expireTime);
        // 注意，需要计算会员优惠,另外需要收取固定值1元服务费
        BigDecimal totalPrice = dto.getPrice();
        so.setAmount(totalPrice);  // 设置优惠前的价格，这里对应前端的小计，所有先不加服务费
        // 收取服务费1元
        totalPrice = totalPrice.add(BigDecimal.ONE);
        BigDecimal realPrice = calcRealPrice(totalPrice, dto.getUserId(), OrdersTypeConstants.snackOrderType);
        so.setPrice(realPrice);
        so.setOrdersType(OrdersTypeConstants.snackOrderType);
        // 设置是否完成
        so.setFinished(Byte.valueOf("0"));
        // 向零食订单表插入一条数据，并返回自增id
        ordersMapper.insertSnackOrders(so);
        Integer orderId = so.getId();
        System.out.println("零食订单表插入成功，返回订单id" + so.getId());
        // 向订单明细表批量循环数据
        List<SnackOrdersDetailDto> snackDetail = dto.getSnackDetail();
        if(snackDetail == null || snackDetail.size() == 0) {
            throw new IllegalArgumentException("该订单未添加任何商品");
        }
        for (SnackOrdersDetailDto snack : snackDetail) {
            SnackOrdersDetail sod = new SnackOrdersDetail();
            sod.setName(snack.getName());
            sod.setPic(snack.getPic());
            sod.setOrderId(orderId);
            sod.setSnackId(snack.getId());
            sod.setNumber(snack.getMyCount());
            sod.setSmallTotal(snack.getSmallTotal());
            sod.setPrice(snack.getPrice());
            ordersMapper.insertSnackToSnackDetail(sod);
        }
    }

    /**
     * 根据零食订单id获取该条订单的全部信息
     */
    @Override
    public SnackOrder getOrdersBySnackOrdersId(Integer ordersId) {
        return ordersMapper.querySnackOrdersById(ordersId);
    }


    /**
     * 根据传入的价格和用户id以及订单类型来返回会员抵消之后的价格
     */
    public BigDecimal calcRealPrice(BigDecimal totalPrice, Integer userId, String ordersType) {
        BigDecimal discount = BigDecimal.ONE; // 暂存折扣, 默认折扣为1
        // 有联合会员先使用联合会员
        List<String> unions = msMapper.getAllUnionMsByUserId(userId, LocalDateTime.now());
        if (unions != null && unions.size() > 0) {
            String temp_prefix = unions.get(0).substring(4, 7);
            Integer temp = Integer.valueOf(temp_prefix);  // 假设集合中第一个元素的优惠力度最大
            // 拥有联合会员
            for (String union : unions) {
                String unionBody_str = union.substring(4, 7);
                Integer unionBody = Integer.valueOf(unionBody_str);  // 只截取中间有效的三位数字
                if (unionBody > temp) {
                    temp = unionBody;
                    temp_prefix = unionBody_str;
                }
            }
            // 找到了优惠力度最大的会员号前缀
            discount = msMapper.getDisCountByMembershipNumberPrefix(MembershipPrefixConstants.union_prefix + temp_prefix);
            if(discount != null) {
                BigDecimal product = totalPrice.multiply(discount);
                return product.setScale(2, RoundingMode.FLOOR);  // 保留两位小数，向下取整
            }
        } else {
            // 没有联合会员，零食和包厢分开考虑
            if(ordersType.equals(OrdersTypeConstants.boxOrderType)) {
                // 包厢预定
                List<String> boxs = msMapper.getAllBoxMsByUserId(userId, LocalDateTime.now());
                if(boxs != null && boxs.size() > 0) {
                    String temp_prefix = boxs.get(0).substring(4,7);
                    Integer temp = Integer.valueOf(temp_prefix);
                    for (String box : boxs) {
                        String boxBody_prefix = box.substring(4,7);
                        Integer boxBody = Integer.valueOf(boxBody_prefix);
                        if(boxBody > temp) {
                            temp = boxBody;
                            temp_prefix = boxBody_prefix;
                        }
                    }
                    discount = msMapper.getDisCountByMembershipNumberPrefix(MembershipPrefixConstants.box_prefix + temp_prefix);
                    if(discount != null) {
                        BigDecimal product = totalPrice.multiply(discount);
                        return product.setScale(2, RoundingMode.FLOOR);
                    }
                }
            }else {
                // 零食购买
                List<String> snacks = msMapper.getAllSnackMsByUserId(userId, LocalDateTime.now());
                if(snacks != null && snacks.size() > 0) {
                    String temp_prefix = snacks.get(0).substring(4,7);  // 前缀(001这种)需要暂存，否则转化为Integer之后前面的0可能会被自动删除，导致会员号拼接出错
                    Integer temp = Integer.valueOf(temp_prefix);
                    for (String snack : snacks) {
                        String snackBody_prefix = snack.substring(4,7);
                        Integer snackBody = Integer.valueOf(snackBody_prefix);
                        if(snackBody > temp) {
                            temp = snackBody;
                            temp_prefix = snackBody_prefix;
                        }
                    }
                    discount = msMapper.getDisCountByMembershipNumberPrefix(MembershipPrefixConstants.snack_prefix + temp_prefix);
                    if(discount != null) {  // 折扣不能为null，否则会计算出错
                        BigDecimal product = totalPrice.multiply(discount);
                        return product.setScale(2, RoundingMode.FLOOR);
                    }
                }
            }
        }
        return totalPrice;   // 没有会员，直接返回原价
    }


}
