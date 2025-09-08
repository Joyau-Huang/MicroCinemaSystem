package com.huang.entity.dto;

/**
 * 封装登录的用户信息
 */
public class UserLoginDto {
    private String nickname;
    private String password;


    public UserLoginDto() {
    }

    public UserLoginDto(String nickname, String password, String phone) {
        this.nickname = nickname;
        this.password = password;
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


    @Override
    public String toString() {
        return "UserLoginDto{" +
                "nickname='" + nickname + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
