package com.huang.entity.dto;

/**
 * 接收影厅信息的查询参数
 */
public class CinemaParamsDto {
    private String city;
    private Byte status;

    public CinemaParamsDto() {
    }

    public CinemaParamsDto(String city, Byte status) {
        this.city = city;
        this.status = status;
    }

    /**
     * 获取
     * @return city
     */
    public String getCity() {
        return city;
    }

    /**
     * 设置
     * @param city
     */
    public void setCity(String city) {
        this.city = city;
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

    public String toString() {
        return "CinemaParamsDto{city = " + city + ", status = " + status + "}";
    }
}
