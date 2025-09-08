package com.huang.entity.dto;

/**
 * 取消订单的参数封装
 */
public class DeleteOrdersDto {
    private Integer id;
    private String ordersType;

    public DeleteOrdersDto() {
    }

    public DeleteOrdersDto(Integer id, String ordersType) {
        this.id = id;
        this.ordersType = ordersType;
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

    public String toString() {
        return "DeleteOrdersDto{id = " + id + ", ordersType = " + ordersType + "}";
    }
}
