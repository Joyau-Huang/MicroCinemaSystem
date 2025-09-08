package com.huang.entity.dto;

import java.time.LocalDateTime;

/**
 * 用户注册的对象封装
 */
public class UserRegisterDto {
    private Integer id;
    private String nickname;
    private String password;
    private String phone;
    private LocalDateTime registerTime;
    private String avatar;


    public UserRegisterDto() {
    }

    public UserRegisterDto(Integer id, String nickname, String password, String phone, LocalDateTime registerTime, String avatar) {
        this.id = id;
        this.nickname = nickname;
        this.password = password;
        this.phone = phone;
        this.registerTime = registerTime;
        this.avatar = avatar;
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
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取
     * @return phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 设置
     * @param phone
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * 获取
     * @return registerTime
     */
    public LocalDateTime getRegisterTime() {
        return registerTime;
    }

    /**
     * 设置
     * @param registerTime
     */
    public void setRegisterTime(LocalDateTime registerTime) {
        this.registerTime = registerTime;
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

    public String toString() {
        return "UserRegisterDto{id = " + id + ", nickname = " + nickname + ", password = " + password + ", phone = " + phone + ", registerTime = " + registerTime + ", avatar = " + avatar + "}";
    }
}
