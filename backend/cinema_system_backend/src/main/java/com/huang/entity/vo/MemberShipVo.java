package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 用户端查询一个人的会员信息返回的数据
 */
public class MemberShipVo {
    private String membershipNumber;
    private Byte type;
    private String name;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime pastTime;
    private String description;


    public MemberShipVo() {
    }

    public MemberShipVo(String membershipNumber, Byte type, String name, LocalDateTime pastTime, String description) {
        this.membershipNumber = membershipNumber;
        this.type = type;
        this.name = name;
        this.pastTime = pastTime;
        this.description = description;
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

    /**
     * 获取
     * @return type
     */
    public Byte getType() {
        return type;
    }

    /**
     * 设置
     * @param type
     */
    public void setType(Byte type) {
        this.type = type;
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
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * 设置
     * @param description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return "MemberShipVo{membershipNumber = " + membershipNumber + ", type = " + type + ", name = " + name + ", pastTime = " + pastTime + ", description = " + description + "}";
    }
}
