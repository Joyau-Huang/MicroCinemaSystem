package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

public class TopicCommentVo {
    private Integer id;
    private String comment;
    private Integer publisher;
    private Integer topicId;
    private Integer targetId;
    private Integer pid;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime createTime;
    // 冗余业务字段
    private String publisherAvatar;  // 发布人的头像，不需要回复对象的头像

    private String publisherNickname;  // 发布者的昵称
    private String targetNickname;  // 回复对象的昵称
    private List<TopicCommentVo> childrenComments;


    public TopicCommentVo() {
    }

    public TopicCommentVo(Integer id, String comment, Integer publisher, Integer topicId, Integer targetId, Integer pid, LocalDateTime createTime, String publisherAvatar, String publisherNickname, String targetNickname, List<TopicCommentVo> childrenComments) {
        this.id = id;
        this.comment = comment;
        this.publisher = publisher;
        this.topicId = topicId;
        this.targetId = targetId;
        this.pid = pid;
        this.createTime = createTime;
        this.publisherAvatar = publisherAvatar;
        this.publisherNickname = publisherNickname;
        this.targetNickname = targetNickname;
        this.childrenComments = childrenComments;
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

    /**
     * 获取
     * @return publisherAvatar
     */
    public String getPublisherAvatar() {
        return publisherAvatar;
    }

    /**
     * 设置
     * @param publisherAvatar
     */
    public void setPublisherAvatar(String publisherAvatar) {
        this.publisherAvatar = publisherAvatar;
    }

    /**
     * 获取
     * @return publisherNickname
     */
    public String getPublisherNickname() {
        return publisherNickname;
    }

    /**
     * 设置
     * @param publisherNickname
     */
    public void setPublisherNickname(String publisherNickname) {
        this.publisherNickname = publisherNickname;
    }

    /**
     * 获取
     * @return targetNickname
     */
    public String getTargetNickname() {
        return targetNickname;
    }

    /**
     * 设置
     * @param targetNickname
     */
    public void setTargetNickname(String targetNickname) {
        this.targetNickname = targetNickname;
    }

    /**
     * 获取
     * @return childrenComments
     */
    public List<TopicCommentVo> getChildrenComments() {
        return childrenComments;
    }

    /**
     * 设置
     * @param childrenComments
     */
    public void setChildrenComments(List<TopicCommentVo> childrenComments) {
        this.childrenComments = childrenComments;
    }

    public String toString() {
        return "TopicCommentVo{id = " + id + ", comment = " + comment + ", publisher = " + publisher + ", topicId = " + topicId + ", targetId = " + targetId + ", pid = " + pid + ", createTime = " + createTime + ", publisherAvatar = " + publisherAvatar + ", publisherNickname = " + publisherNickname + ", targetNickname = " + targetNickname + ", childrenComments = " + childrenComments + "}";
    }
}
