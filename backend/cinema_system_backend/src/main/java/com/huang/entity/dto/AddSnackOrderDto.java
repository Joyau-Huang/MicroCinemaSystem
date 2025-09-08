package com.huang.entity.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * 新增零食订单
 */
public class AddSnackOrderDto {
    private Integer id;
    private Integer userId;
    private String ordersType;
    private BigDecimal price;  // 订单总价
    private List<SnackOrdersDetailDto> snackDetail;

    public AddSnackOrderDto() {
    }

    public AddSnackOrderDto(Integer id, Integer userId, String ordersType, BigDecimal price, List<SnackOrdersDetailDto> snackDetail) {
        this.id = id;
        this.userId = userId;
        this.ordersType = ordersType;
        this.price = price;
        this.snackDetail = snackDetail;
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
     * @return snackDetail
     */
    public List<SnackOrdersDetailDto> getSnackDetail() {
        return snackDetail;
    }

    /**
     * 设置
     * @param snackDetail
     */
    public void setSnackDetail(List<SnackOrdersDetailDto> snackDetail) {
        this.snackDetail = snackDetail;
    }

    public String toString() {
        return "AddSnackOrderDto{id = " + id + ", userId = " + userId + ", ordersType = " + ordersType + ", price = " + price + ", snackDetail = " + snackDetail + "}";
    }
}
