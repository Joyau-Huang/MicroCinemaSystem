package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 三种订单的共同属性
 * 支付宝支付时需要使用
 */
public class MyOrders {
    private Integer id;  // 订单id
    private String ordersNumber;
    private BigDecimal price;  // 订单总金额
    private String goodsName;  // 商品名称，或者说是支付的名称


    public MyOrders() {
    }

    public MyOrders(Integer id, String ordersNumber, BigDecimal price, String goodsName) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.price = price;
        this.goodsName = goodsName;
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

    public String toString() {
        return "MyOrders{id = " + id + ", ordersNumber = " + ordersNumber + ", price = " + price + ", goodsName = " + goodsName + "}";
    }
}
