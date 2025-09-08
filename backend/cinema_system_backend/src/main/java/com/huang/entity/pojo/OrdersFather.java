package com.huang.entity.pojo;

/**
 * 三种订单的父类，订单子类必须继承该类，用于支付时，传递订单号
 */
public class OrdersFather {
    private Integer orderId;


    public OrdersFather() {
    }

    public OrdersFather(Integer orderId) {
        this.orderId = orderId;
    }

    /**
     * 获取
     * @return orderId
     */
    public Integer getOrderId() {
        return orderId;
    }

    /**
     * 设置
     * @param orderId
     */
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String toString() {
        return "OrdersFather{orderId = " + orderId + "}";
    }
}
