package com.huang.entity.pojo;

import java.time.LocalDateTime;

/**
 * 用户与会员信息的中间表
 */
public class UserMembership {
    private Integer id;
    private Integer userId;
    private Byte membershipType;
    private Integer membershipId;
    private LocalDateTime pastTime;
    private String membershipNumber;


    public UserMembership() {
    }

    public UserMembership(Integer id, Integer userId, Byte membershipType, Integer membershipId, LocalDateTime pastTime, String membershipNumber) {
        this.id = id;
        this.userId = userId;
        this.membershipType = membershipType;
        this.membershipId = membershipId;
        this.pastTime = pastTime;
        this.membershipNumber = membershipNumber;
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
     * @return membershipType
     */
    public Byte getMembershipType() {
        return membershipType;
    }

    /**
     * 设置
     * @param membershipType
     */
    public void setMembershipType(Byte membershipType) {
        this.membershipType = membershipType;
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
     * @return pastTime
     */
    public LocalDateTime getPastTime() {
        return pastTime;
    }

    /**
     * 设置
     * @param pastTime
     */
    public void setPastTime(LocalDateTime pastTime) {
        this.pastTime = pastTime;
    }

    /**
     * 获取
     * @return membershipNumber
     */
    public String getMembershipNumber() {
        return membershipNumber;
    }

    /**
     * 设置
     * @param membershipNumber
     */
    public void setMembershipNumber(String membershipNumber) {
        this.membershipNumber = membershipNumber;
    }

    public String toString() {
        return "UserMembership{id = " + id + ", userId = " + userId + ", membershipType = " + membershipType + ", membershipId = " + membershipId + ", pastTime = " + pastTime + ", membershipNumber = " + membershipNumber + "}";
    }
}
