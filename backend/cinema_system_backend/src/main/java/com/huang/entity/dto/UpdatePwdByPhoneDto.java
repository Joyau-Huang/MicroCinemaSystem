package com.huang.entity.dto;

/**
 * 通过手机号修改密码
 */
public class UpdatePwdByPhoneDto {
    private String phone;
    private String checkCode;
    private String newPassword;

    public UpdatePwdByPhoneDto() {
    }

    public UpdatePwdByPhoneDto(String phone, String checkCode, String newPassword) {
        this.phone = phone;
        this.checkCode = checkCode;
        this.newPassword = newPassword;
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
     * @return checkCode
     */
    public String getCheckCode() {
        return checkCode;
    }

    /**
     * 设置
     * @param checkCode
     */
    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    /**
     * 获取
     * @return newPassword
     */
    public String getNewPassword() {
        return newPassword;
    }

    /**
     * 设置
     * @param newPassword
     */
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String toString() {
        return "updatePwdByPhoneDto{phone = " + phone + ", checkCode = " + checkCode + ", newPassword = " + newPassword + "}";
    }
}
