package com.huang.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 高级管理员的JWT配置信息
 */
@Component
@ConfigurationProperties(prefix = "csb.jwt.admin")
public class AdminJwtProperty {
    private String secretKey;
    private Long ttl;
    private String tokenName;


    public AdminJwtProperty() {
    }

    public AdminJwtProperty(String secretKey, Long ttl, String tokenName) {
        this.secretKey = secretKey;
        this.ttl = ttl;
        this.tokenName = tokenName;
    }

    /**
     * 获取
     * @return secretKey
     */
    public String getSecretKey() {
        return secretKey;
    }

    /**
     * 设置
     * @param secretKey
     */
    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    /**
     * 获取
     * @return ttl
     */
    public Long getTtl() {
        return ttl;
    }

    /**
     * 设置
     * @param ttl
     */
    public void setTtl(Long ttl) {
        this.ttl = ttl;
    }

    /**
     * 获取
     * @return tokenName
     */
    public String getTokenName() {
        return tokenName;
    }

    /**
     * 设置
     * @param tokenName
     */
    public void setTokenName(String tokenName) {
        this.tokenName = tokenName;
    }

    public String toString() {
        return "SaJwtProperty{secretKey = " + secretKey + ", ttl = " + ttl + ", tokenName = " + tokenName + "}";
    }
}
