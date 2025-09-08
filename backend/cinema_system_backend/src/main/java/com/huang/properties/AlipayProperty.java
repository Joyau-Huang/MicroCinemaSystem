package com.huang.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 读取支付宝配置
 */
@Component
@ConfigurationProperties(prefix = "alipay")
public class AlipayProperty {
    private String appId;
    private String appPrivateKey;
    private String alipayPublicKey;
    private String notifyUrl;

    public AlipayProperty() {
    }

    public AlipayProperty(String appId, String appPrivateKey, String alipayPublicKey, String notifyUrl) {
        this.appId = appId;
        this.appPrivateKey = appPrivateKey;
        this.alipayPublicKey = alipayPublicKey;
        this.notifyUrl = notifyUrl;
    }

    /**
     * 获取
     * @return appId
     */
    public String getAppId() {
        return appId;
    }

    /**
     * 设置
     * @param appId
     */
    public void setAppId(String appId) {
        this.appId = appId;
    }

    /**
     * 获取
     * @return appPrivateKey
     */
    public String getAppPrivateKey() {
        return appPrivateKey;
    }

    /**
     * 设置
     * @param appPrivateKey
     */
    public void setAppPrivateKey(String appPrivateKey) {
        this.appPrivateKey = appPrivateKey;
    }

    /**
     * 获取
     * @return alipayPublicKey
     */
    public String getAlipayPublicKey() {
        return alipayPublicKey;
    }

    /**
     * 设置
     * @param alipayPublicKey
     */
    public void setAlipayPublicKey(String alipayPublicKey) {
        this.alipayPublicKey = alipayPublicKey;
    }

    /**
     * 获取
     * @return notifyUrl
     */
    public String getNotifyUrl() {
        return notifyUrl;
    }

    /**
     * 设置
     * @param notifyUrl
     */
    public void setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
    }

    public String toString() {
        return "AlipayProperty{appId = " + appId + ", appPrivateKey = " + appPrivateKey + ", alipayPublicKey = " + alipayPublicKey + ", notifyUrl = " + notifyUrl + "}";
    }
}
