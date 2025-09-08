package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 零食订单明细表
 */
public class SnackOrdersDetail {
    private Integer id;
    private String name;
    private String pic;
    private Integer orderId;
    private Integer snackId;
    private Integer number;
    private BigDecimal smallTotal;
    private BigDecimal price;

    public SnackOrdersDetail() {
    }

    public SnackOrdersDetail(Integer id, String name, String pic, Integer orderId, Integer snackId, Integer number, BigDecimal smallTotal, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.pic = pic;
        this.orderId = orderId;
        this.snackId = snackId;
        this.number = number;
        this.smallTotal = smallTotal;
        this.price = price;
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
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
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

    /**
     * 获取
     * @return snackId
     */
    public Integer getSnackId() {
        return snackId;
    }

    /**
     * 设置
     * @param snackId
     */
    public void setSnackId(Integer snackId) {
        this.snackId = snackId;
    }

    /**
     * 获取
     * @return number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * 设置
     * @param number
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    /**
     * 获取
     * @return smallTotal
     */
    public BigDecimal getSmallTotal() {
        return smallTotal;
    }

    /**
     * 设置
     * @param smallTotal
     */
    public void setSmallTotal(BigDecimal smallTotal) {
        this.smallTotal = smallTotal;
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

    public String toString() {
        return "SnackOrdersDetail{id = " + id + ", name = " + name + ", pic = " + pic + ", orderId = " + orderId + ", snackId = " + snackId + ", number = " + number + ", smallTotal = " + smallTotal + ", price = " + price + "}";
    }
}
