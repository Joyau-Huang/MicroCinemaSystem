package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 某一个用户所看到的话题的全部信息
 * 由于用户可以对话题进行点赞和收藏，所以，不同用户看到的同一片文章也可能会显示出不同的结果
 */
public class UserTopicVo {
    private Integer id;
    private String pic;
    private String title;
    private String content;
    private Integer authId;
    @JsonFormat(pattern = "yyyy年MM月dd日 HH:mm:ss")
    private LocalDateTime publishTime;
    private Integer pageView;
    private Integer love;
    private Integer heat;
    // 冗余(发布者的昵称和头像)
    private String nickname;
    private String avatar;
    // 是否进行了点赞或收藏
    private Boolean hasBeenLiked;
    private Boolean hasBeenCollect;

    public UserTopicVo() {
    }

    public UserTopicVo(Integer id, String pic, String title, String content, Integer authId, LocalDateTime publishTime, Integer pageView, Integer love, Integer heat, String nickname, String avatar, Boolean hasBeenLiked, Boolean hasBeenCollect) {
        this.id = id;
        this.pic = pic;
        this.title = title;
        this.content = content;
        this.authId = authId;
        this.publishTime = publishTime;
        this.pageView = pageView;
        this.love = love;
        this.heat = heat;
        this.nickname = nickname;
        this.avatar = avatar;
        this.hasBeenLiked = hasBeenLiked;
        this.hasBeenCollect = hasBeenCollect;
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
     * @return pic
     */
    public String getPic() {
        return pic;
    }

    /**
     * 设置
     * @param pic
     */
    public void setPic(String pic) {
        this.pic = pic;
    }

    /**
     * 获取
     * @return title
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置
     * @param title
     */
    public void setTitle(String title) {
        this.title = title;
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
     * @return authId
     */
    public Integer getAuthId() {
        return authId;
    }

    /**
     * 设置
     * @param authId
     */
    public void setAuthId(Integer authId) {
        this.authId = authId;
    }

    /**
     * 获取
     * @return publishTime
     */
    public LocalDateTime getPublishTime() {
        return publishTime;
    }

    /**
     * 设置
     * @param publishTime
     */
    public void setPublishTime(LocalDateTime publishTime) {
        this.publishTime = publishTime;
    }

    /**
     * 获取
     * @return pageView
     */
    public Integer getPageView() {
        return pageView;
    }

    /**
     * 设置
     * @param pageView
     */
    public void setPageView(Integer pageView) {
        this.pageView = pageView;
    }

    /**
     * 获取
     * @return love
     */
    public Integer getLove() {
        return love;
    }

    /**
     * 设置
     * @param love
     */
    public void setLove(Integer love) {
        this.love = love;
    }

    /**
     * 获取
     * @return heat
     */
    public Integer getHeat() {
        return heat;
    }

    /**
     * 设置
     * @param heat
     */
    public void setHeat(Integer heat) {
        this.heat = heat;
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
     * @return hasBeenLiked
     */
    public Boolean getHasBeenLiked() {
        return hasBeenLiked;
    }

    /**
     * 设置
     * @param hasBeenLiked
     */
    public void setHasBeenLiked(Boolean hasBeenLiked) {
        this.hasBeenLiked = hasBeenLiked;
    }

    /**
     * 获取
     * @return hasBeenCollect
     */
    public Boolean getHasBeenCollect() {
        return hasBeenCollect;
    }

    /**
     * 设置
     * @param hasBeenCollect
     */
    public void setHasBeenCollect(Boolean hasBeenCollect) {
        this.hasBeenCollect = hasBeenCollect;
    }

    public String toString() {
        return "UserTopicVo{id = " + id + ", pic = " + pic + ", title = " + title + ", content = " + content + ", authId = " + authId + ", publishTime = " + publishTime + ", pageView = " + pageView + ", love = " + love + ", heat = " + heat + ", nickname = " + nickname + ", avatar = " + avatar + ", hasBeenLiked = " + hasBeenLiked + ", hasBeenCollect = " + hasBeenCollect + "}";
    }
}
