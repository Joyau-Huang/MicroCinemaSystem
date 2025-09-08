package com.huang.entity.dto;

/**
 * 话题收藏或点赞的状态切换参数封装
 */
public class TopicStatusToggleDto {
    private Boolean flag;
    private Integer topicId;

    public TopicStatusToggleDto() {
    }

    public TopicStatusToggleDto(Boolean flag, Integer topicId) {
        this.flag = flag;
        this.topicId = topicId;
    }

    /**
     * 获取
     * @return flag
     */
    public Boolean getFlag() {
        return flag;
    }

    /**
     * 设置
     * @param flag
     */
    public void setFlag(Boolean flag) {
        this.flag = flag;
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

    public String toString() {
        return "TopicStatusToggleDto{flag = " + flag + ", topicId = " + topicId + "}";
    }
}
