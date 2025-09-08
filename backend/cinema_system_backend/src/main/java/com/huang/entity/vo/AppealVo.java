package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 管理端查询用户信息，返回的vo对象
 */
public class AppealVo {
    private Integer id;
    private Integer userId;
    private String avatar;
    private String nickname;
    private String content;
    private Byte finished;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finishedTime;
    private Byte delFlag;

    public AppealVo() {
    }

    public AppealVo(Integer id, Integer userId, String avatar, String nickname, String content, Byte finished, LocalDateTime createTime, LocalDateTime finishedTime, Byte delFlag) {
        this.id = id;
        this.userId = userId;
        this.avatar = avatar;
        this.nickname = nickname;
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
     * @return avatar
     */
    public String getAvatar() {
        return avatar;
    }

    /**
     * 设置
     * @param avatar
     */
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    /**
     * 获取
     * @return nickname
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * 设置
     * @param nickname
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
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
        return "AppealVo{id = " + id + ", userId = " + userId + ", avatar = " + avatar + ", nickname = " + nickname + ", content = " + content + ", finished = " + finished + ", createTime = " + createTime + ", finishedTime = " + finishedTime + ", delFlag = " + delFlag + "}";
    }
}
