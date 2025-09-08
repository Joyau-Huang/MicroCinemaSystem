package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 影评实体类
 */
public class MovieComment {
    private Integer id;
    private String comment;
    private Integer userId;
    private String userName;
    private String userAvatar;
    private Integer foreignId;
    private Integer target;
    private String targetName;
    private String targetAvatar;
    private Integer pid;
    @JsonFormat(pattern = "yyyy:MM:dd HH:mm:ss")
    private LocalDateTime createTime;
    // 数据库中不存在的字段，子评论列表
    private List<MovieComment> children;

    public MovieComment() {
    }

    public MovieComment(Integer id, String comment, Integer userId, String userName, String userAvatar, Integer foreignId, Integer target, String targetName, String targetAvatar, Integer pid, LocalDateTime createTime, List<MovieComment> children) {
        this.id = id;
        this.comment = comment;
        this.userId = userId;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.foreignId = foreignId;
        this.target = target;
        this.targetName = targetName;
        this.targetAvatar = targetAvatar;
        this.pid = pid;
        this.createTime = createTime;
        this.children = children;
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
     * @return comment
     */
    public String getComment() {
        return comment;
    }

    /**
     * 设置
     * @param comment
     */
    public void setComment(String comment) {
        this.comment = comment;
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
     * @return userAvatar
     */
    public String getUserAvatar() {
        return userAvatar;
    }

    /**
     * 设置
     * @param userAvatar
     */
    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    /**
     * 获取
     * @return foreignId
     */
    public Integer getForeignId() {
        return foreignId;
    }

    /**
     * 设置
     * @param foreignId
     */
    public void setForeignId(Integer foreignId) {
        this.foreignId = foreignId;
    }

    /**
     * 获取
     * @return target
     */
    public Integer getTarget() {
        return target;
    }

    /**
     * 设置
     * @param target
     */
    public void setTarget(Integer target) {
        this.target = target;
    }

    /**
     * 获取
     * @return targetName
     */
    public String getTargetName() {
        return targetName;
    }

    /**
     * 设置
     * @param targetName
     */
    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    /**
     * 获取
     * @return targetAvatar
     */
    public String getTargetAvatar() {
        return targetAvatar;
    }

    /**
     * 设置
     * @param targetAvatar
     */
    public void setTargetAvatar(String targetAvatar) {
        this.targetAvatar = targetAvatar;
    }

    /**
     * 获取
     * @return pid
     */
    public Integer getPid() {
        return pid;
    }

    /**
     * 设置
     * @param pid
     */
    public void setPid(Integer pid) {
        this.pid = pid;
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
     * @return children
     */
    public List<MovieComment> getChildren() {
        return children;
    }

    /**
     * 设置
     * @param children
     */
    public void setChildren(List<MovieComment> children) {
        this.children = children;
    }

    public String toString() {
        return "MovieComment{id = " + id + ", comment = " + comment + ", userId = " + userId + ", userName = " + userName + ", userAvatar = " + userAvatar + ", foreignId = " + foreignId + ", target = " + target + ", targetName = " + targetName + ", targetAvatar = " + targetAvatar + ", pid = " + pid + ", createTime = " + createTime + ", children = " + children + "}";
    }
}
