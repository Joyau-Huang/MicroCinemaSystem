package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 管理端审核包厢订单
 */
public class ReceiveOrderVo {
    private Integer id;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    private Integer span;
    private String userName;
    private String movieName;
    private Byte checking;
    private String remark;
    private Integer boxId;
    private String boxName;
    private String pay_id;
    private Byte status;  // 订单状态


    public ReceiveOrderVo() {
    }

    public ReceiveOrderVo(Integer id, LocalDateTime createTime, LocalDateTime startTime, Integer span, String userName, String movieName, Byte checking, String remark, Integer boxId, String boxName, String pay_id, Byte status) {
        this.id = id;
        this.createTime = createTime;
        this.startTime = startTime;
        this.span = span;
        this.userName = userName;
        this.movieName = movieName;
        this.checking = checking;
        this.remark = remark;
        this.boxId = boxId;
        this.boxName = boxName;
        this.pay_id = pay_id;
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
     * @return createTime
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return startTime
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }

    /**
     * 设置
     * @param startTime
     */
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    /**
     * 获取
     * @return span
     */
    public Integer getSpan() {
        return span;
    }

    /**
     * 设置
     * @param span
     */
    public void setSpan(Integer span) {
        this.span = span;
    }

    /**
     * 获取
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * 设置
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 获取
     * @return movieName
     */
    public String getMovieName() {
        return movieName;
    }

    /**
     * 设置
     * @param movieName
     */
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    /**
     * 获取
     * @return checking
     */
    public Byte getChecking() {
        return checking;
    }

    /**
     * 设置
     * @param checking
     */
    public void setChecking(Byte checking) {
        this.checking = checking;
    }

    /**
     * 获取
     * @return remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 设置
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * 获取
     * @return boxId
     */
    public Integer getBoxId() {
        return boxId;
    }

    /**
     * 设置
     * @param boxId
     */
    public void setBoxId(Integer boxId) {
        this.boxId = boxId;
    }

    /**
     * 获取
     * @return boxName
     */
    public String getBoxName() {
        return boxName;
    }

    /**
     * 设置
     * @param boxName
     */
    public void setBoxName(String boxName) {
        this.boxName = boxName;
    }

    /**
     * 获取
     * @return pay_id
     */
    public String getPay_id() {
        return pay_id;
    }

    /**
     * 设置
     * @param pay_id
     */
    public void setPay_id(String pay_id) {
        this.pay_id = pay_id;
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
        return "ReceiveOrderVo{id = " + id + ", createTime = " + createTime + ", startTime = " + startTime + ", span = " + span + ", userName = " + userName + ", movieName = " + movieName + ", checking = " + checking + ", remark = " + remark + ", boxId = " + boxId + ", boxName = " + boxName + ", pay_id = " + pay_id + ", status = " + status + "}";
    }
}
