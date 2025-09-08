package com.huang.entity.dto;

/**
 * 接收管理端的登录请求参数
 */
public class LoginAdmin {
   private String account;
   private String password;
   private Byte role;

    public LoginAdmin() {
    }

    public LoginAdmin(String account, String password, Byte role) {
        this.account = account;
        this.password = password;
        this.role = role;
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

    public String toString() {
        return "LoginAdmin{account = " + account + ", password = " + password + ", role = " + role + "}";
    }
}
