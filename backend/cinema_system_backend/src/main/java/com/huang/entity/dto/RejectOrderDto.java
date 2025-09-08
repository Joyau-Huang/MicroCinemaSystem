package com.huang.entity.dto;

/**
 * 拒单参数封装
 */
public class RejectOrderDto {
    private Integer id;
    private String reason;

    public RejectOrderDto() {
    }

    public RejectOrderDto(Integer id, String reason) {
        this.id = id;
        this.reason = reason;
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
     * @return reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * 设置
     * @param reason
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    public String toString() {
        return "RejectOrderDto{id = " + id + ", reason = " + reason + "}";
    }
}
