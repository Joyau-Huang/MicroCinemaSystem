package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 影厅实体类，该实体类与movieHall实体类均代表影厅，属性是相同的
 */
public class Cinema {
    private Integer id;
    private String address;
    private BigDecimal latitude; // 纬度
    private BigDecimal longitude; // 经度
    private String city;
    private String pic;
    private Byte status;
    private Integer boxNumber;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime createTime;
    private BigDecimal rent;
    private Integer adminId;
    private String adminName;


    public Cinema() {
    }

    public Cinema(Integer id, String address, BigDecimal latitude, BigDecimal longitude, String city, String pic, Byte status, Integer boxNumber, LocalDateTime createTime, BigDecimal rent, Integer adminId, String adminName) {
        this.id = id;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.city = city;
        this.pic = pic;
        this.status = status;
        this.boxNumber = boxNumber;
        this.createTime = createTime;
        this.rent = rent;
        this.adminId = adminId;
        this.adminName = adminName;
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
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * 设置
     * @param address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * 获取
     * @return latitude
     */
    public BigDecimal getLatitude() {
        return latitude;
    }

    /**
     * 设置
     * @param latitude
     */
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    /**
     * 获取
     * @return longitude
     */
    public BigDecimal getLongitude() {
        return longitude;
    }

    /**
     * 设置
     * @param longitude
     */
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    /**
     * 获取
     * @return city
     */
    public String getCity() {
        return city;
    }

    /**
     * 设置
     * @param city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * 获取
     * @return pic
     */
    public String getPic() {
        return pic;
    }

    /**
     * 设置
     * @param pic
     */
    public void setPic(String pic) {
        this.pic = pic;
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
     * @return boxNumber
     */
    public Integer getBoxNumber() {
        return boxNumber;
    }

    /**
     * 设置
     * @param boxNumber
     */
    public void setBoxNumber(Integer boxNumber) {
        this.boxNumber = boxNumber;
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
     * @return rent
     */
    public BigDecimal getRent() {
        return rent;
    }

    /**
     * 设置
     * @param rent
     */
    public void setRent(BigDecimal rent) {
        this.rent = rent;
    }

    /**
     * 获取
     * @return adminId
     */
    public Integer getAdminId() {
        return adminId;
    }

    /**
     * 设置
     * @param adminId
     */
    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    /**
     * 获取
     * @return adminName
     */
    public String getAdminName() {
        return adminName;
    }

    /**
     * 设置
     * @param adminName
     */
    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public String toString() {
        return "Cinema{id = " + id + ", address = " + address + ", latitude = " + latitude + ", longitude = " + longitude + ", city = " + city + ", pic = " + pic + ", status = " + status + ", boxNumber = " + boxNumber + ", createTime = " + createTime + ", rent = " + rent + ", adminId = " + adminId + ", adminName = " + adminName + "}";
    }
}
