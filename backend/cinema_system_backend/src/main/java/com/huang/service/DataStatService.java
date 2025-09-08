package com.huang.service;

import com.huang.entity.vo.*;

import java.time.LocalDate;
import java.util.List;

public interface DataStatService {
    BoxTurnoverReportVO getBoxTurnover(LocalDate begin, LocalDate end);

    UserReportVo getUserIncrData(LocalDate begin, LocalDate end);

    MovieCountReportVo getMovieRankData(LocalDate begin, LocalDate end);

    OrderNumberCountVo getOrderNumberData(LocalDate begin, LocalDate end);

    OrderSumReportVo getOrderSumData(LocalDate begin, LocalDate end);

    OrderNumberCategoryReportVo getCateGoryOrderData(LocalDate today);

    List<BoxOrderTop10Vo> getBoxOrderTop10();

    List<BestPopularHallVo> getBestPopularHallTop5();

    OrderManagePageDataStat getOrderManageDataStat();
}
