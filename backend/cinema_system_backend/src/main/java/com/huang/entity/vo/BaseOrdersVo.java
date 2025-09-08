package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单基础信息
 */
public class BaseOrdersVo {
    private Integer id;  // 订单id
    private String ordersNumber;  // 订单号
    private String ordersType;  // 订单类型，搭配订单id可以唯一定位一条记录
    private BigDecimal price; // 订单金额
    private Byte status;  // 订单支付状态
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;  // 下单时间
    private Byte checking;  // 审核状态
    private String goodsName; // 商品名称
    private LocalDateTime expireTime;  // 订单超时时间
    private Byte finished; // 订单完成状态


    public BaseOrdersVo() {
    }

    public BaseOrdersVo(Integer id, String ordersNumber, String ordersType, BigDecimal price, Byte status, LocalDateTime createTime, Byte checking, String goodsName, LocalDateTime expireTime, Byte finished) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.ordersType = ordersType;
        this.price = price;
        this.status = status;
        this.createTime = createTime;
        this.checking = checking;
        this.goodsName = goodsName;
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
     * @return checking
     */
    public Byte getChecking() {
        return checking;
    }

    /**
     * 设置
     * @param checking
     */
    public void setChecking(Byte checking) {
        this.checking = checking;
    }

    /**
     * 获取
     * @return goodsName
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * 设置
     * @param goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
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
        return "BaseOrdersVo{id = " + id + ", ordersNumber = " + ordersNumber + ", ordersType = " + ordersType + ", price = " + price + ", status = " + status + ", createTime = " + createTime + ", checking = " + checking + ", goodsName = " + goodsName + ", expireTime = " + expireTime + ", finished = " + finished + "}";
    }
}
