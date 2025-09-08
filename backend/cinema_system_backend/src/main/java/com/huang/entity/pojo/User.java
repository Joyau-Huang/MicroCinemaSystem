package com.huang.entity.pojo;



import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户实体类
 */
public class User {
    private Integer id;
    private String nickname;
    private String realname;
    private Byte gender;
    private Integer age;
    private String phone;
    private String membershipNumber;
    private String avatar;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime registerTime;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    private String email;
    private String openId;
    private String password;
    private String address;
    private Integer viewing;  // 观影次数
    private Byte ban;  // 账号封禁状态


    public User() {
    }

    public User(Integer id, String nickname, String realname, Byte gender, Integer age, String phone, String membershipNumber, String avatar, LocalDateTime registerTime, LocalDate birthday, String email, String openId, String password, String address, Integer viewing,Byte ban) {
        this.id = id;
        this.nickname = nickname;
        this.realname = realname;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.membershipNumber = membershipNumber;
        this.avatar = avatar;
        this.registerTime = registerTime;
        this.birthday = birthday;
        this.email = email;
        this.openId = openId;
        this.password = password;
        this.address = address;
        this.viewing = viewing;
        this.ban = ban;
    }

    public Byte getBan() {
        return ban;
    }

    public void setBan(Byte ban) {
        this.ban = ban;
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
     * @return age
     */
    public Integer getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(Integer age) {
        this.age = age;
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
     * @return membershipNumber
     */
    public String getMembershipNumber() {
        return membershipNumber;
    }

    /**
     * 设置
     * @param membershipNumber
     */
    public void setMembershipNumber(String membershipNumber) {
        this.membershipNumber = membershipNumber;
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
     * @return openId
     */
    public String getOpenId() {
        return openId;
    }

    /**
     * 设置
     * @param openId
     */
    public void setOpenId(String openId) {
        this.openId = openId;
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

    /**
     * 获取
     * @return viewing
     */
    public Integer getViewing() {
        return viewing;
    }

    /**
     * 设置
     * @param viewing
     */
    public void setViewing(Integer viewing) {
        this.viewing = viewing;
    }

    public String toString() {
        return "User{id = " + id + ", nickname = " + nickname + ", realname = " + realname + ", gender = " + gender + ", age = " + age + ", phone = " + phone + ", membershipNumber = " + membershipNumber + ", avatar = " + avatar + ", registerTime = " + registerTime + ", birthday = " + birthday + ", email = " + email + ", openId = " + openId + ", password = " + password + ", address = " + address + ", viewing = " + viewing + "}";
    }
}
