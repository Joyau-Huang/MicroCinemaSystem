package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 用户申诉表
 */
public class UserAppeal {
    private Integer id;
    private Integer userId;
    private String content;
    private Byte finished;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finishedTime;
    private Byte delFlag;

    public UserAppeal() {
    }

    public UserAppeal(Integer id, Integer userId, String content, Byte finished, LocalDateTime createTime, LocalDateTime finishedTime, Byte delFlag) {
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.finished = finished;
        this.createTime = createTime;
        this.finishedTime = finishedTime;
        this.delFlag = delFlag;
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
     * @return content
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置
     * @param content
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * 获取
     * @return finished
     */
    public Byte getFinished() {
        return finished;
    }

    /**
     * 设置
     * @param finished
     */
    public void setFinished(Byte finished) {
        this.finished = finished;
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
     * @return finishedTime
     */
    public LocalDateTime getFinishedTime() {
        return finishedTime;
    }

    /**
     * 设置
     * @param finishedTime
     */
    public void setFinishedTime(LocalDateTime finishedTime) {
        this.finishedTime = finishedTime;
    }

    /**
     * 获取
     * @return delFlag
     */
    public Byte getDelFlag() {
        return delFlag;
    }

    /**
     * 设置
     * @param delFlag
     */
    public void setDelFlag(Byte delFlag) {
        this.delFlag = delFlag;
    }

    public String toString() {
        return "UserAppeal{id = " + id + ", userId = " + userId + ", content = " + content + ", finished = " + finished + ", createTime = " + createTime + ", finishedTime = " + finishedTime + ", delFlag = " + delFlag + "}";
    }
}
