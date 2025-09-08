package com.huang.entity.dto;

/**
 * 通过审核和驳回审核参数接收
 */
public class InfoCheckingDto {
    private Integer id;
    private Integer saId;
    private String reason;

    public InfoCheckingDto() {
    }

    public InfoCheckingDto(Integer id, Integer saId, String reason) {
        this.id = id;
        this.saId = saId;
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
     * @return saId
     */
    public Integer getSaId() {
        return saId;
    }

    /**
     * 设置
     * @param saId
     */
    public void setSaId(Integer saId) {
        this.saId = saId;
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
        return "InfoCheckingDto{id = " + id + ", saId = " + saId + ", reason = " + reason + "}";
    }
}
