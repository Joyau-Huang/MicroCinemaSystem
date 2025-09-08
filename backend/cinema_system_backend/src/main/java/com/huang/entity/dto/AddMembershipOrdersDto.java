package com.huang.entity.dto;

import java.math.BigDecimal;

/**
 * 购买会员参数封装
 */

public class AddMembershipOrdersDto {
    private String userName;
    private String userPhone;
    private Integer userId;
    private String ordersType;
    private Integer membershipId;
    private String membershipName;
    private BigDecimal price;


    public AddMembershipOrdersDto() {
    }

    public AddMembershipOrdersDto(String userName, String userPhone, Integer userId, String ordersType, Integer membershipId, String membershipName, BigDecimal price) {
        this.userName = userName;
        this.userPhone = userPhone;
        this.userId = userId;
        this.ordersType = ordersType;
        this.membershipId = membershipId;
        this.membershipName = membershipName;
        this.price = price;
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

    public String toString() {
        return "AddMembershipOrdersDto{userName = " + userName + ", userPhone = " + userPhone + ", userId = " + userId + ", ordersType = " + ordersType + ", membershipId = " + membershipId + ", membershipName = " + membershipName + ", price = " + price + "}";
    }
}
