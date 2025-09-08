package com.huang.entity.dto;


import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 修改用户基本信息
 */
public class UpdateUserBaseInfoDto {
    private Integer id;
    private String avatar;
    private String nickname;
    private String realname;
    private Byte gender;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    private String phone;
    private String email;
    private String address;


    public UpdateUserBaseInfoDto() {
    }

    public UpdateUserBaseInfoDto(Integer id, String avatar, String nickname, String realname, Byte gender, LocalDate birthday, String phone, String email, String address) {
        this.id = id;
        this.avatar = avatar;
        this.nickname = nickname;
        this.realname = realname;
        this.gender = gender;
        this.birthday = birthday;
        this.phone = phone;
        this.email = email;
        this.address = address;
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
     * @return realname
     */
    public String getRealname() {
        return realname;
    }

    /**
     * 设置
     * @param realname
     */
    public void setRealname(String realname) {
        this.realname = realname;
    }

    /**
     * 获取
     * @return gender
     */
    public Byte getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(Byte gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return birthday
     */
    public LocalDate getBirthday() {
        return birthday;
    }

    /**
     * 设置
     * @param birthday
     */
    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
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
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * 设置
     * @param email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 获取
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * 设置
     * @param address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    public String toString() {
        return "UpdateUserBaseInfoDto{id = " + id + ", avatar = " + avatar + ", nickname = " + nickname + ", realname = " + realname + ", gender = " + gender + ", birthday = " + birthday + ", phone = " + phone + ", email = " + email + ", address = " + address + "}";
    }
}
