package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 零食实体类
 */
public class Snack {
    private Integer id;
    private String name;
    private BigDecimal price;
    private Byte status;
    private String pic;
    private Integer count;
    private String category;
    private BigDecimal cost;


    public Snack() {
    }

    public Snack(Integer id, String name, BigDecimal price, Byte status, String pic, Integer count, String category, BigDecimal cost) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.status = status;
        this.pic = pic;
        this.count = count;
        this.category = category;
        this.cost = cost;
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
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    /**
     * 设置
     * @param count
     */
    public void setCount(Integer count) {
        this.count = count;
    }

    /**
     * 获取
     * @return category
     */
    public String getCategory() {
        return category;
    }

    /**
     * 设置
     * @param category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * 获取
     * @return cost
     */
    public BigDecimal getCost() {
        return cost;
    }

    /**
     * 设置
     * @param cost
     */
    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public String toString() {
        return "Snack{id = " + id + ", name = " + name + ", price = " + price + ", status = " + status + ", pic = " + pic + ", count = " + count + ", category = " + category + ", cost = " + cost + "}";
    }
}
