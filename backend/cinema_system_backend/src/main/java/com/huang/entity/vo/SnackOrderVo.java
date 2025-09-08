package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 管理端零食订单详情
 */
public class SnackOrderVo {
    private Integer id;
    private String ordersNumber;
    private Byte status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    private String userName;  // 原来的订单表中不存在的字段
    private String userPhone;
    private BigDecimal price; // 总价， 加上1元服务费， 会员折扣之后
    private BigDecimal amount; // 总价，会员折扣之前
    private String payChannel;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;
    // 零食列表
    private List<SnackVo> snackVoList;


    public SnackOrderVo() {
    }

    public SnackOrderVo(Integer id, String ordersNumber, Byte status, LocalDateTime createTime, String userName, String userPhone, BigDecimal price, BigDecimal amount, String payChannel, LocalDateTime payTime, List<SnackVo> snackVoList) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.status = status;
        this.createTime = createTime;
        this.userName = userName;
        this.userPhone = userPhone;
        this.price = price;
        this.amount = amount;
        this.payChannel = payChannel;
        this.payTime = payTime;
        this.snackVoList = snackVoList;
    }

    /**
     * 获取
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取
     * @return ordersNumber
     */
    public String getOrdersNumber() {
        return ordersNumber;
    }

    /**
     * 设置
     * @param ordersNumber
     */
    public void setOrdersNumber(String ordersNumber) {
        this.ordersNumber = ordersNumber;
    }

    /**
     * 获取
     * @return status
     */
    public Byte getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Byte status) {
        this.status = status;
    }

    /**
     * 获取
     * @return createTime
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * 设置
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 获取
     * @return userPhone
     */
    public String getUserPhone() {
        return userPhone;
    }

    /**
     * 设置
     * @param userPhone
     */
    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    /**
     * 获取
     * @return price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * 设置
     * @param price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * 获取
     * @return amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * 设置
     * @param amount
     */
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    /**
     * 获取
     * @return payChannel
     */
    public String getPayChannel() {
        return payChannel;
    }

    /**
     * 设置
     * @param payChannel
     */
    public void setPayChannel(String payChannel) {
        this.payChannel = payChannel;
    }

    /**
     * 获取
     * @return payTime
     */
    public LocalDateTime getPayTime() {
        return payTime;
    }

    /**
     * 设置
     * @param payTime
     */
    public void setPayTime(LocalDateTime payTime) {
        this.payTime = payTime;
    }

    /**
     * 获取
     * @return snackVoList
     */
    public List<SnackVo> getSnackVoList() {
        return snackVoList;
    }

    /**
     * 设置
     * @param snackVoList
     */
    public void setSnackVoList(List<SnackVo> snackVoList) {
        this.snackVoList = snackVoList;
    }

    public String toString() {
        return "SnackOrderVo{id = " + id + ", ordersNumber = " + ordersNumber + ", status = " + status + ", createTime = " + createTime + ", userName = " + userName + ", userPhone = " + userPhone + ", price = " + price + ", amount = " + amount + ", payChannel = " + payChannel + ", payTime = " + payTime + ", snackVoList = " + snackVoList + "}";
    }
}
