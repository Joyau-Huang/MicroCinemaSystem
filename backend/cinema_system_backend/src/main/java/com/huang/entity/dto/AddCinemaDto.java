package com.huang.entity.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 添加影厅的数据接收对象
 */
public class AddCinemaDto {
    private Integer id;
    private String city;
    private String address;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String pic;
    private Integer boxNumber;
    private BigDecimal rent;


    public AddCinemaDto() {
    }

    public AddCinemaDto(Integer id, String city, String address, BigDecimal latitude, BigDecimal longitude, String pic, Integer boxNumber, BigDecimal rent) {
        this.id = id;
        this.city = city;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pic = pic;
        this.boxNumber = boxNumber;
        this.rent = rent;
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

    public String toString() {
        return "AddCinemaDto{id = " + id + ", city = " + city + ", address = " + address + ", latitude = " + latitude + ", longitude = " + longitude + ", pic = " + pic + ", boxNumber = " + boxNumber + ", rent = " + rent + "}";
    }
}
