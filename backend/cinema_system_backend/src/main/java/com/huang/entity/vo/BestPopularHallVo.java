package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 订单管理，最受欢迎影厅前5数据封装
 */
public class BestPopularHallVo {
    private Integer hallId;
    private String pic;
    private String address;
    private BigDecimal income;
    private Integer monthSalesVolume;  // 月销量

    public BestPopularHallVo() {
    }

    public BestPopularHallVo(Integer hallId, String pic, String address, BigDecimal income, Integer monthSalesVolume) {
        this.hallId = hallId;
        this.pic = pic;
        this.address = address;
        this.income = income;
        this.monthSalesVolume = monthSalesVolume;
    }

    /**
     * 获取
     * @return hallId
     */
    public Integer getHallId() {
        return hallId;
    }

    /**
     * 设置
     * @param hallId
     */
    public void setHallId(Integer hallId) {
        this.hallId = hallId;
    }

    /**
     * 获取
     * @return pic
     */
    public String getPic() {
        return pic;
    }

    /**
     * 设置
     * @param pic
     */
    public void setPic(String pic) {
        this.pic = pic;
    }

    /**
     * 获取
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * 设置
     * @param address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * 获取
     * @return income
     */
    public BigDecimal getIncome() {
        return income;
    }

    /**
     * 设置
     * @param income
     */
    public void setIncome(BigDecimal income) {
        this.income = income;
    }

    /**
     * 获取
     * @return monthSalesVolume
     */
    public Integer getMonthSalesVolume() {
        return monthSalesVolume;
    }

    /**
     * 设置
     * @param monthSalesVolume
     */
    public void setMonthSalesVolume(Integer monthSalesVolume) {
        this.monthSalesVolume = monthSalesVolume;
    }

    public String toString() {
        return "BestPopularHallVo{hallId = " + hallId + ", pic = " + pic + ", address = " + address + ", income = " + income + ", monthSalesVolume = " + monthSalesVolume + "}";
    }
}
