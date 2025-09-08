package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员订单表实体类
 */
public class MembershipOrders extends OrdersFather {
    private Integer id;
    private String ordersNumber;
    private Byte status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    private String userName;
    private String userPhone;
    private Integer membershipId;
    private String membershipName;
    private BigDecimal price;
    private String payChannel;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;
    private String ordersType;
    private String payId;
    private Integer userId;
    private LocalDateTime expireTime;  // 订单过期时间
    private Byte finished;


    public MembershipOrders() {
    }

    public MembershipOrders(Integer id, String ordersNumber, Byte status, LocalDateTime createTime, String userName, String userPhone, Integer membershipId, String membershipName, BigDecimal price, String payChannel, LocalDateTime payTime, String ordersType, String payId, Integer userId, LocalDateTime expireTime, Byte finished) {
        this.id = id;
        this.ordersNumber = ordersNumber;
        this.status = status;
        this.createTime = createTime;
        this.userName = userName;
        this.userPhone = userPhone;
        this.membershipId = membershipId;
        this.membershipName = membershipName;
        this.price = price;
        this.payChannel = payChannel;
        this.payTime = payTime;
        this.ordersType = ordersType;
        this.payId = payId;
        this.userId = userId;
        this.expireTime = expireTime;
        this.finished = finished;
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
     * @return ordersNumber
     */
    public String getOrdersNumber() {
        return ordersNumber;
    }

    /**
     * 设置
     * @param ordersNumber
     */
    public void setOrdersNumber(String ordersNumber) {
        this.ordersNumber = ordersNumber;
    }

    /**
     * 获取
     * @return status
     */
    public Byte getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Byte status) {
        this.status = status;
    }

    /**
     * 获取
     * @return createTime
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * 设置
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * 获取
     * @return userPhone
     */
    public String getUserPhone() {
        return userPhone;
    }

    /**
     * 设置
     * @param userPhone
     */
    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    /**
     * 获取
     * @return membershipId
     */
    public Integer getMembershipId() {
        return membershipId;
    }

    /**
     * 设置
     * @param membershipId
     */
    public void setMembershipId(Integer membershipId) {
        this.membershipId = membershipId;
    }

    /**
     * 获取
     * @return membershipName
     */
    public String getMembershipName() {
        return membershipName;
    }

    /**
     * 设置
     * @param membershipName
     */
    public void setMembershipName(String membershipName) {
        this.membershipName = membershipName;
    }

    /**
     * 获取
     * @return price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * 设置
     * @param price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * 获取
     * @return payChannel
     */
    public String getPayChannel() {
        return payChannel;
    }

    /**
     * 设置
     * @param payChannel
     */
    public void setPayChannel(String payChannel) {
        this.payChannel = payChannel;
    }

    /**
     * 获取
     * @return payTime
     */
    public LocalDateTime getPayTime() {
        return payTime;
    }

    /**
     * 设置
     * @param payTime
     */
    public void setPayTime(LocalDateTime payTime) {
        this.payTime = payTime;
    }

    /**
     * 获取
     * @return ordersType
     */
    public String getOrdersType() {
        return ordersType;
    }

    /**
     * 设置
     * @param ordersType
     */
    public void setOrdersType(String ordersType) {
        this.ordersType = ordersType;
    }

    /**
     * 获取
     * @return payId
     */
    public String getPayId() {
        return payId;
    }

    /**
     * 设置
     * @param payId
     */
    public void setPayId(String payId) {
        this.payId = payId;
    }

    /**
     * 获取
     * @return userId
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置
     * @param userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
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

    /**
     * 获取
     * @return finished
     */
    public Byte getFinished() {
        return finished;
    }

    /**
     * 设置
     * @param finished
     */
    public void setFinished(Byte finished) {
        this.finished = finished;
    }

    public String toString() {
        return "MembershipOrders{id = " + id + ", ordersNumber = " + ordersNumber + ", status = " + status + ", createTime = " + createTime + ", userName = " + userName + ", userPhone = " + userPhone + ", membershipId = " + membershipId + ", membershipName = " + membershipName + ", price = " + price + ", payChannel = " + payChannel + ", payTime = " + payTime + ", ordersType = " + ordersType + ", payId = " + payId + ", userId = " + userId + ", expireTime = " + expireTime + ", finished = " + finished + "}";
    }
}
