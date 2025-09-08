package com.huang.entity.vo;

/**
 * 包厢下单top10的用户数据封装
 */
public class BoxOrderTop10Vo {
    private Integer uid;
    private String nickname;
    private String avatar;
    private Integer number;

    public BoxOrderTop10Vo() {
    }

    public BoxOrderTop10Vo(Integer uid, String nickname, String avatar, Integer number) {
        this.uid = uid;
        this.nickname = nickname;
        this.avatar = avatar;
        this.number = number;
    }

    /**
     * 获取
     * @return uid
     */
    public Integer getUid() {
        return uid;
    }

    /**
     * 设置
     * @param uid
     */
    public void setUid(Integer uid) {
        this.uid = uid;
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
     * @return number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * 设置
     * @param number
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    public String toString() {
        return "BoxOrderTop10Vo{uid = " + uid + ", nickname = " + nickname + ", avatar = " + avatar + ", number = " + number + "}";
    }
}
