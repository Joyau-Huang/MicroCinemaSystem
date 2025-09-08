package com.huang.entity.dto;

/**
 * 封装用户使用手机号登录的数据
 */
public class UserPhoneLoginDto {
    private String phone;
    private String captcha; // 图形验证码框输入的数据
    private String phoneCode; // 手机发送的验证码

    public UserPhoneLoginDto() {
    }

    public UserPhoneLoginDto(String phone, String captcha, String phoneCode) {
        this.phone = phone;
        this.captcha = captcha;
        this.phoneCode = phoneCode;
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
     * @return captcha
     */
    public String getCaptcha() {
        return captcha;
    }

    /**
     * 设置
     * @param captcha
     */
    public void setCaptcha(String captcha) {
        this.captcha = captcha;
    }

    /**
     * 获取
     * @return phoneCode
     */
    public String getPhoneCode() {
        return phoneCode;
    }

    /**
     * 设置
     * @param phoneCode
     */
    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public String toString() {
        return "UserPhoneLogin{phone = " + phone + ", captcha = " + captcha + ", phoneCode = " + phoneCode + "}";
    }
}
