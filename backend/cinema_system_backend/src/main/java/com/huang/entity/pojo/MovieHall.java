package com.huang.entity.pojo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 影厅实体类
 */
public class MovieHall {
    private Integer id;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String city;
    private String pic;
    private Byte status;
    private Integer boxNumber;
    private LocalDateTime create_time;
    private BigDecimal rent;
    private Integer adminId;
    private String adminName;

    public MovieHall() {
    }

    public MovieHall(Integer id, String address, BigDecimal latitude, BigDecimal longitude, String city, String pic, Byte status, Integer boxNumber, LocalDateTime create_time, BigDecimal rent, Integer adminId, String adminName) {
        this.id = id;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.city = city;
        this.pic = pic;
        this.status = status;
        this.boxNumber = boxNumber;
        this.create_time = create_time;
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
     * @return create_time
     */
    public LocalDateTime getCreate_time() {
        return create_time;
    }

    /**
     * 设置
     * @param create_time
     */
    public void setCreate_time(LocalDateTime create_time) {
        this.create_time = create_time;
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
        return "MovieHall{id = " + id + ", address = " + address + ", latitude = " + latitude + ", longitude = " + longitude + ", city = " + city + ", pic = " + pic + ", status = " + status + ", boxNumber = " + boxNumber + ", create_time = " + create_time + ", rent = " + rent + ", adminId = " + adminId + ", adminName = " + adminName + "}";
    }
}
