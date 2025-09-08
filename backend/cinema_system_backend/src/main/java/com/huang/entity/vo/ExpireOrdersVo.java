package com.huang.entity.vo;

import java.time.LocalDateTime;

/**
 * 处理超时订单时获取全部订单信息的基本类封装
 */
public class ExpireOrdersVo {
    private Integer id;  // 订单id
    private LocalDateTime expireTime;  // 订单过期时间

    public ExpireOrdersVo() {
    }

    public ExpireOrdersVo(Integer id, LocalDateTime expireTime) {
        this.id = id;
        this.expireTime = expireTime;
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
     * @return expireTime
     */
    public LocalDateTime getExpireTime() {
        return expireTime;
    }

    /**
     * 设置
     * @param expireTime
     */
    public void setExpireTime(LocalDateTime expireTime) {
        this.expireTime = expireTime;
    }

    public String toString() {
        return "ExpireOrdersVo{id = " + id + ", expireTime = " + expireTime + "}";
    }
}
