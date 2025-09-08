package com.huang.entity.pojo;

/**
 * 高级管理员实体类
 */
public class SeniorAdmin {
    private Integer id;
    private String account;
    private String name;
    private String password;
    private Byte gender;
    private String phone;
    private String avatar;
    private Integer createAdmin;
    private Byte role;
    private String email;

    // 逻辑字段，创建者的名字
    private String createAdminName;


    public SeniorAdmin() {
    }

    public SeniorAdmin(Integer id, String account, String name, String password, Byte gender, String phone, String avatar, Integer createAdmin, Byte role, String email, String createAdminName) {
        this.id = id;
        this.account = account;
        this.name = name;
        this.password = password;
        this.gender = gender;
        this.phone = phone;
        this.avatar = avatar;
        this.createAdmin = createAdmin;
        this.role = role;
        this.email = email;
        this.createAdminName = createAdminName;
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
     * @return account
     */
    public String getAccount() {
        return account;
    }

    /**
     * 设置
     * @param account
     */
    public void setAccount(String account) {
        this.account = account;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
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
     * @return createAdmin
     */
    public Integer getCreateAdmin() {
        return createAdmin;
    }

    /**
     * 设置
     * @param createAdmin
     */
    public void setCreateAdmin(Integer createAdmin) {
        this.createAdmin = createAdmin;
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
     * @return createAdminName
     */
    public String getCreateAdminName() {
        return createAdminName;
    }

    /**
     * 设置
     * @param createAdminName
     */
    public void setCreateAdminName(String createAdminName) {
        this.createAdminName = createAdminName;
    }

    public String toString() {
        return "SeniorAdmin{id = " + id + ", account = " + account + ", name = " + name + ", password = " + password + ", gender = " + gender + ", phone = " + phone + ", avatar = " + avatar + ", createAdmin = " + createAdmin + ", role = " + role + ", email = " + email + ", createAdminName = " + createAdminName + "}";
    }
}
