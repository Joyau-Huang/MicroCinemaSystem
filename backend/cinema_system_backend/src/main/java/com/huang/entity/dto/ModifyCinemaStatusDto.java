package com.huang.entity.dto;

public class ModifyCinemaStatusDto {
    private Integer id;
    private Integer status;

    public ModifyCinemaStatusDto() {
    }

    public ModifyCinemaStatusDto(Integer id, Integer status) {
        this.id = id;
        this.status = status;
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
     * @return status
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    public String toString() {
        return "ModifyCinemaStatusDto{id = " + id + ", status = " + status + "}";
    }
}
