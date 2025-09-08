package com.huang.entity.pojo;

import java.time.LocalDateTime;

/**
 * 话题评论
 */
public class TopicComment {
    private Integer id;
    private String comment;
    private Integer publisher;
    private Integer topicId;
    private Integer targetId;
    private Integer pid;
    private LocalDateTime createTime;


    public TopicComment() {
    }

    public TopicComment(Integer id, String comment, Integer publisher, Integer topicId, Integer targetId, Integer pid, LocalDateTime createTime) {
        this.id = id;
        this.comment = comment;
        this.publisher = publisher;
        this.topicId = topicId;
        this.targetId = targetId;
        this.pid = pid;
        this.createTime = createTime;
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
     * @return publisher
     */
    public Integer getPublisher() {
        return publisher;
    }

    /**
     * 设置
     * @param publisher
     */
    public void setPublisher(Integer publisher) {
        this.publisher = publisher;
    }

    /**
     * 获取
     * @return topicId
     */
    public Integer getTopicId() {
        return topicId;
    }

    /**
     * 设置
     * @param topicId
     */
    public void setTopicId(Integer topicId) {
        this.topicId = topicId;
    }

    /**
     * 获取
     * @return targetId
     */
    public Integer getTargetId() {
        return targetId;
    }

    /**
     * 设置
     * @param targetId
     */
    public void setTargetId(Integer targetId) {
        this.targetId = targetId;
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

    public String toString() {
        return "TopicComment{id = " + id + ", comment = " + comment + ", publisher = " + publisher + ", topicId = " + topicId + ", targetId = " + targetId + ", pid = " + pid + ", createTime = " + createTime + "}";
    }
}
