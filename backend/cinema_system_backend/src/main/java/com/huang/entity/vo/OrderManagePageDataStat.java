package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 订单管理的三个数据统计结果封装
 * 注意： 三个compare开头的属性不再维护，前端已经删除
 */
public class OrderManagePageDataStat {
    private Integer todayPayedOrderCount;
    private BigDecimal compareYesterday1;
    private BigDecimal monthOrderTotalIncome;
    private BigDecimal compareYesterday2;
    private Integer monthRejectOrderCount;
    private BigDecimal compareYesterday3;


    public OrderManagePageDataStat() {
    }

    public OrderManagePageDataStat(Integer todayPayedOrderCount, BigDecimal compareYesterday1, BigDecimal monthOrderTotalIncome, BigDecimal compareYesterday2, Integer monthRejectOrderCount, BigDecimal compareYesterday3) {
        this.todayPayedOrderCount = todayPayedOrderCount;
        this.compareYesterday1 = compareYesterday1;
        this.monthOrderTotalIncome = monthOrderTotalIncome;
        this.compareYesterday2 = compareYesterday2;
        this.monthRejectOrderCount = monthRejectOrderCount;
        this.compareYesterday3 = compareYesterday3;
    }

    /**
     * 获取
     * @return todayPayedOrderCount
     */
    public Integer getTodayPayedOrderCount() {
        return todayPayedOrderCount;
    }

    /**
     * 设置
     * @param todayPayedOrderCount
     */
    public void setTodayPayedOrderCount(Integer todayPayedOrderCount) {
        this.todayPayedOrderCount = todayPayedOrderCount;
    }

    /**
     * 获取
     * @return compareYesterday1
     */
    public BigDecimal getCompareYesterday1() {
        return compareYesterday1;
    }

    /**
     * 设置
     * @param compareYesterday1
     */
    public void setCompareYesterday1(BigDecimal compareYesterday1) {
        this.compareYesterday1 = compareYesterday1;
    }

    /**
     * 获取
     * @return monthOrderTotalIncome
     */
    public BigDecimal getMonthOrderTotalIncome() {
        return monthOrderTotalIncome;
    }

    /**
     * 设置
     * @param monthOrderTotalIncome
     */
    public void setMonthOrderTotalIncome(BigDecimal monthOrderTotalIncome) {
        this.monthOrderTotalIncome = monthOrderTotalIncome;
    }

    /**
     * 获取
     * @return compareYesterday2
     */
    public BigDecimal getCompareYesterday2() {
        return compareYesterday2;
    }

    /**
     * 设置
     * @param compareYesterday2
     */
    public void setCompareYesterday2(BigDecimal compareYesterday2) {
        this.compareYesterday2 = compareYesterday2;
    }

    /**
     * 获取
     * @return monthRejectOrderCount
     */
    public Integer getMonthRejectOrderCount() {
        return monthRejectOrderCount;
    }

    /**
     * 设置
     * @param monthRejectOrderCount
     */
    public void setMonthRejectOrderCount(Integer monthRejectOrderCount) {
        this.monthRejectOrderCount = monthRejectOrderCount;
    }

    /**
     * 获取
     * @return compareYesterday3
     */
    public BigDecimal getCompareYesterday3() {
        return compareYesterday3;
    }

    /**
     * 设置
     * @param compareYesterday3
     */
    public void setCompareYesterday3(BigDecimal compareYesterday3) {
        this.compareYesterday3 = compareYesterday3;
    }

    public String toString() {
        return "OrderManagePageDataStat{todayPayedOrderCount = " + todayPayedOrderCount + ", compareYesterday1 = " + compareYesterday1 + ", monthOrderTotalIncome = " + monthOrderTotalIncome + ", compareYesterday2 = " + compareYesterday2 + ", monthRejectOrderCount = " + monthRejectOrderCount + ", compareYesterday3 = " + compareYesterday3 + "}";
    }
}
