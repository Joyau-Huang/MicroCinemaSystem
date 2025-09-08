package com.huang.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * 用户的jwt配置
 */
@Component
@ConfigurationProperties(prefix = "csb.jwt.user")
public class UserJwtProperty {
    private String userSecretKey;
    private Long userTtl;
    private String userTokenName;


    public UserJwtProperty() {
    }

    public UserJwtProperty(String userSecretKey, Long userTtl, String userTokenName) {
        this.userSecretKey = userSecretKey;
        this.userTtl = userTtl;
        this.userTokenName = userTokenName;
    }

    /**
     * 获取
     * @return userSecretKey
     */
    public String getUserSecretKey() {
        return userSecretKey;
    }

    /**
     * 设置
     * @param userSecretKey
     */
    public void setUserSecretKey(String userSecretKey) {
        this.userSecretKey = userSecretKey;
    }

    /**
     * 获取
     * @return userTtl
     */
    public Long getUserTtl() {
        return userTtl;
    }

    /**
     * 设置
     * @param userTtl
     */
    public void setUserTtl(Long userTtl) {
        this.userTtl = userTtl;
    }

    /**
     * 获取
     * @return userTokenName
     */
    public String getUserTokenName() {
        return userTokenName;
    }

    /**
     * 设置
     * @param userTokenName
     */
    public void setUserTokenName(String userTokenName) {
        this.userTokenName = userTokenName;
    }

    public String toString() {
        return "UserJwtProperty{userSecretKey = " + userSecretKey + ", userTtl = " + userTtl + ", userTokenName = " + userTokenName + "}";
    }
}
