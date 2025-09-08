package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 包厢实体类
 */
public class Box {
    private Integer id;
    private Integer movieHall;
    private String type;
    private Byte capacity;
    private BigDecimal price;
    private String pic;
    private String name;
    private Byte status;
    private String description;
    private Integer number;


    public Box() {
    }

    public Box(Integer id, Integer movieHall, String type, Byte capacity, BigDecimal price, String pic, String name, Byte status, String description, Integer number) {
        this.id = id;
        this.movieHall = movieHall;
        this.type = type;
        this.capacity = capacity;
        this.price = price;
        this.pic = pic;
        this.name = name;
        this.status = status;
        this.description = description;
        this.number = number;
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
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * 设置
     * @param type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * 获取
     * @return capacity
     */
    public Byte getCapacity() {
        return capacity;
    }

    /**
     * 设置
     * @param capacity
     */
    public void setCapacity(Byte capacity) {
        this.capacity = capacity;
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

    /**
     * 获取
     * @return number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * 设置
     * @param number
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    public String toString() {
        return "Box{id = " + id + ", movieHall = " + movieHall + ", type = " + type + ", capacity = " + capacity + ", price = " + price + ", pic = " + pic + ", name = " + name + ", status = " + status + ", description = " + description + ", number = " + number + "}";
    }
}
