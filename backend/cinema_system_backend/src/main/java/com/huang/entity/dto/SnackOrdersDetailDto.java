package com.huang.entity.dto;

import java.math.BigDecimal;

/**
 * 零食订单细节，就是一个订单的零食购物车数据
 */
public class SnackOrdersDetailDto {
    private Integer id;
    private String name;
    private String pic;
    private BigDecimal price;
    private BigDecimal smallTotal;
    private Integer myCount;

    public SnackOrdersDetailDto() {
    }

    public SnackOrdersDetailDto(Integer id, String name, String pic, BigDecimal price, BigDecimal smallTotal, Integer myCount) {
        this.id = id;
        this.name = name;
        this.pic = pic;
        this.price = price;
        this.smallTotal = smallTotal;
        this.myCount = myCount;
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
     * @return myCount
     */
    public Integer getMyCount() {
        return myCount;
    }

    /**
     * 设置
     * @param myCount
     */
    public void setMyCount(Integer myCount) {
        this.myCount = myCount;
    }

    public String toString() {
        return "SnackOrdersDetail{id = " + id + ", name = " + name + ", pic = " + pic + ", price = " + price + ", smallTotal = " + smallTotal + ", myCount = " + myCount + "}";
    }
}
