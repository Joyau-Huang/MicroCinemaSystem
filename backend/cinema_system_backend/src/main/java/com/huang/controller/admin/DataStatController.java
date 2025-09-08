package com.huang.controller.admin;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.huang.constant.ErrorMessage;
import com.huang.constant.RedisKeyConstants;
import com.huang.entity.result.Result;
import com.huang.entity.vo.*;
import com.huang.exception.CustomException;
import com.huang.service.DataStatService;
import com.huang.service.MovieHallService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/admin/dataStat")
@Slf4j
public class DataStatController {
    @Autowired
    private DataStatService dsService;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private MovieHallService mhService;
    @GetMapping("/boxTurnover")
    public Result<BoxTurnoverReportVO> getBoxDataStat(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                      LocalDate begin,
                                                      @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                      LocalDate end) {
        log.warn("数据统计接收到参数 -> {}, {}",begin, end );
        BoxTurnoverReportVO vo =  dsService.getBoxTurnover(begin, end);
        return Result.success(vo);
    }

    @GetMapping("/userIncrease")
    public Result<UserReportVo> getUserReportVo(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                    LocalDate begin,
                                                @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                    LocalDate end) {
        UserReportVo urv = dsService.getUserIncrData(begin, end);
        return Result.success(urv);
    }

    @GetMapping("/movieRank")
    public Result<MovieCountReportVo> getMovieRankData(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                           LocalDate begin,
                                                       @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                           LocalDate end) {
        MovieCountReportVo vo =  dsService.getMovieRankData(begin, end);
        return Result.success(vo);
    }

    @GetMapping("/orderCount")
    public Result<OrderNumberCountVo> getOrderNumberData(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                             LocalDate begin,
                                                         @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                             LocalDate end) {
        OrderNumberCountVo vo = dsService.getOrderNumberData(begin, end);
        return Result.success(vo);
    }

    @GetMapping("/orderSum")
    public Result<OrderSumReportVo> getOrderSumData(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                        LocalDate begin,
                                                    @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                        LocalDate end) {
        OrderSumReportVo vo = dsService.getOrderSumData(begin, end);
        return Result.success(vo);
    }

    @GetMapping("/orderFenLei")
    public Result<OrderNumberCategoryReportVo> getCateGoryOrderData(@DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate today){
        OrderNumberCategoryReportVo vo = dsService.getCateGoryOrderData(today);
        return Result.success(vo);
    }

    /**
     * 获取当前各个省的影厅数量，省份信息根据影厅的详细地址来分，且只统计正常营业的影厅
     * 这里使用了redis进行缓存数据
     */
    @GetMapping("/provinceHallNumber")
    public Result<List<ChinaMapDataVo>> getProvinceHallNumber(){
        // 判断redis中是否存在
        String keySuffix = "chinaMap";
        ObjectMapper objectMapper = new ObjectMapper();
        String key = RedisKeyConstants.dataStatisticsKeyPrefix + keySuffix;
        String jsonData = redisTemplate.opsForValue().get(key);
        List<ChinaMapDataVo> list = null;
        if(jsonData != null && !"".equals(jsonData)) {
            try {
                // 反序列化
                list = objectMapper.readValue(jsonData, objectMapper.getTypeFactory().constructCollectionType(List.class, ChinaMapDataVo.class));
                log.warn("从redis中获取chinaMap数据 -> {}", list);
                return Result.success(list);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
                throw new CustomException(ErrorMessage.getCacheError);
            }
        }else {
            list = mhService.getCountGroupByProvince();
            try {
                redisTemplate.opsForValue().set(key, objectMapper.writeValueAsString(list));
            } catch (JsonProcessingException e) {
                e.printStackTrace();
                throw new CustomException(ErrorMessage.setCacheError);
            }
        }
        return Result.success(list);
    }

    /**
     * 获取包厢下单top10的用户数据
     */
    @GetMapping("/boxOrderTop10")
    public Result<List<BoxOrderTop10Vo>> getBoxOrderTop10() {
        List<BoxOrderTop10Vo> list = dsService.getBoxOrderTop10();
        return Result.success(list);
    }

    /**
     * 影厅订单量排行top5
     */
    @GetMapping("/bestPopularHallTop5")
    public Result<List<BestPopularHallVo>> getBestPopularHallTop5() {
        List<BestPopularHallVo> list = dsService.getBestPopularHallTop5();
        return Result.success(list);
    }

    /**
     * 订单管理三个数据统计接口设计
     */
    @GetMapping("/todayOrder")
    public Result<OrderManagePageDataStat> getDataStat() {
        OrderManagePageDataStat ompds = dsService.getOrderManageDataStat();
        return Result.success(ompds);
    }

}
