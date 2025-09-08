package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 工作台数据
 */
public class WorkspaceDataVo {
    private BigDecimal todayTotalIncome;  // 今日营收
    private Integer todayPayOrder;
    private Integer userCount;
    private Integer orderNotReceive;
    private Integer orderIsReceive;
    private Integer msOrderCount;
    private Integer snackOrderCount;
    private Integer hallAdd;
    private Integer hallTotal;
    private Integer totalMovie;


    public WorkspaceDataVo() {
    }

    public WorkspaceDataVo(BigDecimal todayTotalIncome, Integer todayPayOrder, Integer userCount, Integer orderNotReceive, Integer orderIsReceive, Integer msOrderCount, Integer snackOrderCount, Integer hallAdd, Integer hallTotal, Integer totalMovie) {
        this.todayTotalIncome = todayTotalIncome;
        this.todayPayOrder = todayPayOrder;
        this.userCount = userCount;
        this.orderNotReceive = orderNotReceive;
        this.orderIsReceive = orderIsReceive;
        this.msOrderCount = msOrderCount;
        this.snackOrderCount = snackOrderCount;
        this.hallAdd = hallAdd;
        this.hallTotal = hallTotal;
        this.totalMovie = totalMovie;
    }

    /**
     * 获取
     * @return todayTotalIncome
     */
    public BigDecimal getTodayTotalIncome() {
        return todayTotalIncome;
    }

    /**
     * 设置
     * @param todayTotalIncome
     */
    public void setTodayTotalIncome(BigDecimal todayTotalIncome) {
        this.todayTotalIncome = todayTotalIncome;
    }

    /**
     * 获取
     * @return todayPayOrder
     */
    public Integer getTodayPayOrder() {
        return todayPayOrder;
    }

    /**
     * 设置
     * @param todayPayOrder
     */
    public void setTodayPayOrder(Integer todayPayOrder) {
        this.todayPayOrder = todayPayOrder;
    }

    /**
     * 获取
     * @return userCount
     */
    public Integer getUserCount() {
        return userCount;
    }

    /**
     * 设置
     * @param userCount
     */
    public void setUserCount(Integer userCount) {
        this.userCount = userCount;
    }

    /**
     * 获取
     * @return orderNotReceive
     */
    public Integer getOrderNotReceive() {
        return orderNotReceive;
    }

    /**
     * 设置
     * @param orderNotReceive
     */
    public void setOrderNotReceive(Integer orderNotReceive) {
        this.orderNotReceive = orderNotReceive;
    }

    /**
     * 获取
     * @return orderIsReceive
     */
    public Integer getOrderIsReceive() {
        return orderIsReceive;
    }

    /**
     * 设置
     * @param orderIsReceive
     */
    public void setOrderIsReceive(Integer orderIsReceive) {
        this.orderIsReceive = orderIsReceive;
    }

    /**
     * 获取
     * @return msOrderCount
     */
    public Integer getMsOrderCount() {
        return msOrderCount;
    }

    /**
     * 设置
     * @param msOrderCount
     */
    public void setMsOrderCount(Integer msOrderCount) {
        this.msOrderCount = msOrderCount;
    }

    /**
     * 获取
     * @return snackOrderCount
     */
    public Integer getSnackOrderCount() {
        return snackOrderCount;
    }

    /**
     * 设置
     * @param snackOrderCount
     */
    public void setSnackOrderCount(Integer snackOrderCount) {
        this.snackOrderCount = snackOrderCount;
    }

    /**
     * 获取
     * @return hallAdd
     */
    public Integer getHallAdd() {
        return hallAdd;
    }

    /**
     * 设置
     * @param hallAdd
     */
    public void setHallAdd(Integer hallAdd) {
        this.hallAdd = hallAdd;
    }

    /**
     * 获取
     * @return hallTotal
     */
    public Integer getHallTotal() {
        return hallTotal;
    }

    /**
     * 设置
     * @param hallTotal
     */
    public void setHallTotal(Integer hallTotal) {
        this.hallTotal = hallTotal;
    }

    /**
     * 获取
     * @return totalMovie
     */
    public Integer getTotalMovie() {
        return totalMovie;
    }

    /**
     * 设置
     * @param totalMovie
     */
    public void setTotalMovie(Integer totalMovie) {
        this.totalMovie = totalMovie;
    }

    public String toString() {
        return "WorkspaceDataVo{todayTotalIncome = " + todayTotalIncome + ", todayPayOrder = " + todayPayOrder + ", userCount = " + userCount + ", orderNotReceive = " + orderNotReceive + ", orderIsReceive = " + orderIsReceive + ", msOrderCount = " + msOrderCount + ", snackOrderCount = " + snackOrderCount + ", hallAdd = " + hallAdd + ", hallTotal = " + hallTotal + ", totalMovie = " + totalMovie + "}";
    }
}
