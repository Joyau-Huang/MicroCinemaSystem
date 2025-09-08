package com.huang.service.impl;

import com.huang.entity.pojo.Movie;
import com.huang.entity.result.Result;
import com.huang.entity.vo.*;
import com.huang.mapper.DataStatMapper;
import com.huang.mapper.OrdersMapper;
import com.huang.service.DataStatService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DataStatServiceImpl implements DataStatService {
    @Autowired
    private DataStatMapper dsMapper;
    @Autowired
    private OrdersMapper ordersMapper;

    /**
     * 返回包厢订单营业额数据
     */
    @Override
    public BoxTurnoverReportVO getBoxTurnover(LocalDate begin, LocalDate end) {
        // 获取开始时间到结束时间内的每一天的日期数据，x轴
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)){
            begin = begin.plusDays(1);//日期计算，获得指定日期后1天的日期
            dateList.add(begin);
        }
        // 查询每日的营业额
        List<Double> turnoverList = new ArrayList<>();
        for (LocalDate date : dateList) {
            // 获取每日的开始时间与结束时间
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            Map<String, Object> map = new HashMap<>();  // mybatis查询参数封装
            map.put("begin", beginTime);
            map.put("end", endTime);
            map.put("status", 1);   // 获取已经支付的订单数据
            Double turnover = dsMapper.sumBoxDayTurnoverByMap(map);  // 查询包厢订单表每日的交易金额
            // 健壮性判断
            turnover = turnover == null ? 0.0 : turnover;
            turnoverList.add(turnover);
        }
        // 转化为正确的数据格式
        String[] dateJoinArr = StringUtils.join(dateList, ",").split(",");
        String[] turnoverJoinArr = StringUtils.join(turnoverList, ",").split(",");
        // 封装返回数据
        BoxTurnoverReportVO vo = new BoxTurnoverReportVO();
        vo.setDateList(dateJoinArr);
        vo.setTurnoverList(turnoverJoinArr);
        return vo;
    }

    /**
     * 用户增量统计
     */
    @Override
    public UserReportVo getUserIncrData(LocalDate begin, LocalDate end) {
        // 获取开始时间到结束时间内的每一天的日期数据，x轴
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)){
            begin = begin.plusDays(1);//日期计算，获得指定日期后1天的日期
            dateList.add(begin);
        }
        List<Integer> newUserList = new ArrayList<>(); //新增用户数
        List<Integer> totalUserList = new ArrayList<>(); //总用户数
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            //新增用户数量 select count(id) from user where create_time > ? and create_time < ?
            Integer newUser = getUserCount(beginTime, endTime);
            //总用户数量 select count(id) from user where  create_time < ?
            Integer totalUser = getUserCount(null, endTime);
            newUserList.add(newUser);
            totalUserList.add(totalUser);
        }
        // 转换数据格式
        String[] dateListArr = StringUtils.join(dateList, ",").split(",");
        String[] newUserListArr = StringUtils.join(newUserList, ",").split(",");
        String[] totalUserListArr = StringUtils.join(totalUserList, ",").split(",");
        // 封装数据
        UserReportVo urv = new UserReportVo();
        urv.setDateList(dateListArr);
        urv.setNewUserList(newUserListArr);
        urv.setTotalUserList(totalUserListArr);
        return urv;
    }

    /**
     * 电影销量排行榜
     * 只要下单了就统计，而不是统计付款了的数据
     */
    @Override
    public MovieCountReportVo getMovieRankData(LocalDate begin, LocalDate end) {
        // 获取统计的时间范围
        LocalDateTime beginTime = LocalDateTime.of(begin, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(end, LocalTime.MAX);
        List<MovieCountVo> movies = dsMapper.getMovieRank(beginTime, endTime);
        // 收集数据
        List<String> nameList = movies.stream().map(MovieCountVo::getName).collect(Collectors.toList());
        List<Integer> numberList = movies.stream().map(MovieCountVo::getNumber).collect(Collectors.toList());
        // 数据转换
        String[] nameListArr = StringUtils.join(nameList, ",").split(",");
        String[] numberListArr = StringUtils.join(numberList, ",").split(",");
        // 封装返回值
        MovieCountReportVo vo = new MovieCountReportVo();
        vo.setNameList(nameListArr);
        vo.setNumberList(numberListArr);
        return vo;
    }

    /**
     * 每天各种订单的数量统计，统计下单量，而不是支付数量
     */
    @Override
    public OrderNumberCountVo getOrderNumberData(LocalDate begin, LocalDate end) {
        // 获取开始时间到结束时间内的每一天的日期数据，x轴
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)){
            begin = begin.plusDays(1);//日期计算，获得指定日期后1天的日期
            dateList.add(begin);
        }
        List<Integer> boxNumberList = new ArrayList<>();
        List<Integer> snackNumberList = new ArrayList<>();
        List<Integer> msNumberList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            // 计算该日期内的下单量
            Integer boxCount = dsMapper.countBoxOrderNumber(beginTime, endTime);
            Integer snackCount = dsMapper.countSnackOrderNumber(beginTime, endTime);
            Integer msCount = dsMapper.countMsOrderNumber(beginTime, endTime);
            boxNumberList.add(boxCount);
            snackNumberList.add(snackCount);
            msNumberList.add(msCount);
        }
        // 转换数据格式
        String[] dateListArr = StringUtils.join(dateList, ",").split(",");
        String[] boxOrderListArr = StringUtils.join(boxNumberList, ",").split(",");
        String[] snackOrderListArr = StringUtils.join(snackNumberList, ",").split(",");
        String[] msOrderListArr = StringUtils.join(msNumberList, ",").split(",");
        OrderNumberCountVo vo = new OrderNumberCountVo();
        vo.setDateList(dateListArr);
        vo.setBoxList(boxOrderListArr);
        vo.setSnackList(snackOrderListArr);
        vo.setMsList(msOrderListArr);
        return vo;
    }

    /**
     * 查询三种订单的总量
     */
    @Override
    public OrderSumReportVo getOrderSumData(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)){
            begin = begin.plusDays(1);//日期计算，获得指定日期后1天的日期
            dateList.add(begin);
        }
        List<Integer> numberList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            // 计算该日期内的下单量
            Integer boxCount = dsMapper.countBoxOrderNumber(beginTime, endTime);
            Integer snackCount = dsMapper.countSnackOrderNumber(beginTime, endTime);
            Integer msCount = dsMapper.countMsOrderNumber(beginTime, endTime);
            Integer daySum = boxCount + snackCount + msCount;
            numberList.add(daySum);
        }
        String[] dateListArr = StringUtils.join(dateList, ",").split(",");
        String[] numberListArr = StringUtils.join(numberList, ",").split(",");
        OrderSumReportVo vo = new OrderSumReportVo();
        vo.setDateList(dateListArr);
        vo.setNumberList(numberListArr);
        return vo;
    }

    /**
     * 各种类订单数量统计,今日
     */
    @Override
    public OrderNumberCategoryReportVo getCateGoryOrderData(LocalDate today) {
        LocalDateTime beginTime = LocalDateTime.of(today, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(today, LocalTime.MAX);
        Integer boxCount = dsMapper.countBoxOrderNumber(beginTime, endTime);
        Integer snackCount = dsMapper.countSnackOrderNumber(beginTime, endTime);
        Integer msCount = dsMapper.countMsOrderNumber(beginTime, endTime);
        OrderNumberCategoryReportVo vo = new OrderNumberCategoryReportVo();
        Map<String, Object> box = new HashMap<>();
        box.put("name", "包厢订单");
        box.put("value", boxCount);
        Map<String, Object> snack = new HashMap<>();
        snack.put("name", "零食订单");
        snack.put("value", snackCount);
        Map<String, Object> ms = new HashMap<>();
        ms.put("name", "会员订单");
        ms.put("value", msCount);
        vo.setBox(box);
        vo.setMembership(ms);
        vo.setSnack(snack);
        return vo;
    }

    /**
     * 获取包厢下单top10的用户数据
     */
    @Override
    public List<BoxOrderTop10Vo> getBoxOrderTop10() {
        return dsMapper.getBoxOrderTop10();
    }

    /**
     * 最近一个月订单量前top5的影厅信息
     */
    @Override
    public List<BestPopularHallVo> getBestPopularHallTop5() {
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.plusDays(-30);
        return dsMapper.getBestPopularHallTop5(startTime, endTime);
    }

    /**
     * 订单管理三个数据统计接口设计
     * 增量计算公式：
     * 如果今日大： （今日/昨日） * 100% -100%
     * 如果今日小： 100% - （今日/昨日） * 100%  再然后加上负号
     */
    @Override
    public OrderManagePageDataStat getOrderManageDataStat() {
        OrderManagePageDataStat vo = new OrderManagePageDataStat();
        LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        // 今日付款订单量
        Integer todayTotalBoxOrder = ordersMapper.getTodayAllBoxOrdersNumber(startTime, endTime);
        Integer todayTotalSnackOrder = ordersMapper.getTodayAllSnackOrdersNumber(startTime, endTime);
        Integer todayTotalMsOrder = ordersMapper.getTodayAllMsOrdersNumber(startTime, endTime);
        Integer todayPayOrder = todayTotalBoxOrder + todayTotalSnackOrder + todayTotalMsOrder;
        vo.setTodayPayedOrderCount(todayPayOrder);
        // 今日订单总金额
        BigDecimal boxIncome =  ordersMapper.calcTodayBoxIncome(startTime, endTime);  // 包厢营收
        BigDecimal snackIncome =  ordersMapper.calcTodaySnackIncome(startTime, endTime);  // 零食营收
        BigDecimal msIncome =  ordersMapper.calcTodayMsIncome(startTime, endTime);  // 会员营收
        BigDecimal todayTotalIncome = getRealBigDecimal(boxIncome).add(getRealBigDecimal(snackIncome)).add(getRealBigDecimal(msIncome));
        vo.setMonthOrderTotalIncome(todayTotalIncome);
        // 今日拒单量
        Integer count = ordersMapper.countTodayRejectOrder(startTime, endTime);
        vo.setMonthRejectOrderCount(count);
        return vo;
    }

    /**
     * 根据时间区间统计用户数量
     */
    private Integer getUserCount(LocalDateTime beginTime, LocalDateTime endTime) {
        Map<String, Object> map = new HashMap<>();
        map.put("begin",beginTime);
        map.put("end", endTime);
        return dsMapper.countUserByMap(map);
    }

    private BigDecimal getRealBigDecimal(BigDecimal number){  // 处理BigDecimal为null时，转为0
        if(number == null) {
            return BigDecimal.ZERO;
        }
        return number;
    }

}
