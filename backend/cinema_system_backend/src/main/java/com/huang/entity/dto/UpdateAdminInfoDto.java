package com.huang.entity.dto;

/**
 * 管理端修改个人信息参数封装
 */
public class UpdateAdminInfoDto {
    private Integer id;
    private Byte role;
    private String avatar;
    private String phone;

    public UpdateAdminInfoDto() {
    }

    public UpdateAdminInfoDto(Integer id, Byte role, String avatar, String phone) {
        this.id = id;
        this.role = role;
        this.avatar = avatar;
        this.phone = phone;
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
     * @return role
     */
    public Byte getRole() {
        return role;
    }

    /**
     * 设置
     * @param role
     */
    public void setRole(Byte role) {
        this.role = role;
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

    public String toString() {
        return "UpdateAdminInfoDto{id = " + id + ", role = " + role + ", avatar = " + avatar + ", phone = " + phone + "}";
    }
}
