package com.huang.entity.dto;

import java.math.BigDecimal;

/**
 * 预定包厢参数封装
 */
public class AddBoxOrdersDto {
    private String userName;
    private String userPhone;
    private Integer userId;
    private String ordersType;
    private String hallAddress;
    private Integer movieHall;
    private Integer boxId;
    private String boxName;
    private BigDecimal price; // 这里的price不是总金额，而是每小时的金额
    private Integer movieId;
    private String movieName;
    private String boxImg;
    private String startTime; // 时间戳
    private BigDecimal span;
    private String remark;


    public AddBoxOrdersDto() {
    }

    public AddBoxOrdersDto(String userName, String userPhone, Integer userId, String ordersType, String hallAddress, Integer movieHall, Integer boxId, String boxName, BigDecimal price, Integer movieId, String movieName, String boxImg, String startTime, BigDecimal span, String remark) {
        this.userName = userName;
        this.userPhone = userPhone;
        this.userId = userId;
        this.ordersType = ordersType;
        this.hallAddress = hallAddress;
        this.movieHall = movieHall;
        this.boxId = boxId;
        this.boxName = boxName;
        this.price = price;
        this.movieId = movieId;
        this.movieName = movieName;
        this.boxImg = boxImg;
        this.startTime = startTime;
        this.span = span;
        this.remark = remark;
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
     * @return hallAddress
     */
    public String getHallAddress() {
        return hallAddress;
    }

    /**
     * 设置
     * @param hallAddress
     */
    public void setHallAddress(String hallAddress) {
        this.hallAddress = hallAddress;
    }

    /**
     * 获取
     * @return movieHall
     */
    public Integer getMovieHall() {
        return movieHall;
    }

    /**
     * 设置
     * @param movieHall
     */
    public void setMovieHall(Integer movieHall) {
        this.movieHall = movieHall;
    }

    /**
     * 获取
     * @return boxId
     */
    public Integer getBoxId() {
        return boxId;
    }

    /**
     * 设置
     * @param boxId
     */
    public void setBoxId(Integer boxId) {
        this.boxId = boxId;
    }

    /**
     * 获取
     * @return boxName
     */
    public String getBoxName() {
        return boxName;
    }

    /**
     * 设置
     * @param boxName
     */
    public void setBoxName(String boxName) {
        this.boxName = boxName;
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
     * @return movieId
     */
    public Integer getMovieId() {
        return movieId;
    }

    /**
     * 设置
     * @param movieId
     */
    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    /**
     * 获取
     * @return movieName
     */
    public String getMovieName() {
        return movieName;
    }

    /**
     * 设置
     * @param movieName
     */
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    /**
     * 获取
     * @return boxImg
     */
    public String getBoxImg() {
        return boxImg;
    }

    /**
     * 设置
     * @param boxImg
     */
    public void setBoxImg(String boxImg) {
        this.boxImg = boxImg;
    }

    /**
     * 获取
     * @return startTime
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * 设置
     * @param startTime
     */
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    /**
     * 获取
     * @return span
     */
    public BigDecimal getSpan() {
        return span;
    }

    /**
     * 设置
     * @param span
     */
    public void setSpan(BigDecimal span) {
        this.span = span;
    }

    /**
     * 获取
     * @return remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 设置
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String toString() {
        return "AddBoxOrdersDto{userName = " + userName + ", userPhone = " + userPhone + ", userId = " + userId + ", ordersType = " + ordersType + ", hallAddress = " + hallAddress + ", movieHall = " + movieHall + ", boxId = " + boxId + ", boxName = " + boxName + ", price = " + price + ", movieId = " + movieId + ", movieName = " + movieName + ", boxImg = " + boxImg + ", startTime = " + startTime + ", span = " + span + ", remark = " + remark + "}";
    }
}
