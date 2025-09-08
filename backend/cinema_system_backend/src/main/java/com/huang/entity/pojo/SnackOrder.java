package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 零食订单表
 */
public class SnackOrder extends OrdersFather{
    private Integer id;
    private String ordersNumber;
    private Byte status;
    private Integer userId;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;
    private BigDecimal price;  // 优惠后的价格
    private BigDecimal amount; // 优惠前的价格
    private String payId;
    private String ordersType;
    private String payChannel;
    private LocalDateTime expireTime;  // 订单过期时间
    private Byte finished;  // 是否已完成


    public SnackOrder() {
    }

    public SnackOrder(Integer id, String ordersNumber, Byte status, Integer userId, LocalDateTime createTime, LocalDateTime payTime, BigDecimal price, BigDecimal amount, String payId, String ordersType, String payChannel, LocalDateTime expireTime, Byte finished) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.status = status;
        this.userId = userId;
        this.createTime = createTime;
        this.payTime = payTime;
        this.price = price;
        this.amount = amount;
        this.payId = payId;
        this.ordersType = ordersType;
        this.payChannel = payChannel;
        this.expireTime = expireTime;
        this.finished = finished;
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
     * @return userId
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置
     * @param userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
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
     * @return payId
     */
    public String getPayId() {
        return payId;
    }

    /**
     * 设置
     * @param payId
     */
    public void setPayId(String payId) {
        this.payId = payId;
    }

    /**
     * 获取
     * @return ordersType
     */
    public String getOrdersType() {
        return ordersType;
    }

    /**
     * 设置
     * @param ordersType
     */
    public void setOrdersType(String ordersType) {
        this.ordersType = ordersType;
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
     * @return expireTime
     */
    public LocalDateTime getExpireTime() {
        return expireTime;
    }

    /**
     * 设置
     * @param expireTime
     */
    public void setExpireTime(LocalDateTime expireTime) {
        this.expireTime = expireTime;
    }

    /**
     * 获取
     * @return finished
     */
    public Byte getFinished() {
        return finished;
    }

    /**
     * 设置
     * @param finished
     */
    public void setFinished(Byte finished) {
        this.finished = finished;
    }

    public String toString() {
        return "SnackOrder{id = " + id + ", ordersNumber = " + ordersNumber + ", status = " + status + ", userId = " + userId + ", createTime = " + createTime + ", payTime = " + payTime + ", price = " + price + ", amount = " + amount + ", payId = " + payId + ", ordersType = " + ordersType + ", payChannel = " + payChannel + ", expireTime = " + expireTime + ", finished = " + finished + "}";
    }
}
