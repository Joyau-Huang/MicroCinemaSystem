package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 会员实体类
 */
public class MemberShip {
    private Integer id;
    private String name;
    private BigDecimal price;
    private BigDecimal discount;
    private String description;
    private Integer period;
    private String prefix;
    private Byte type;

    public MemberShip() {
    }

    public MemberShip(Integer id, String name, BigDecimal price, BigDecimal discount, String description, Integer period, String prefix, Byte type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
        this.description = description;
        this.period = period;
        this.prefix = prefix;
        this.type = type;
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
     * @return discount
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    /**
     * 设置
     * @param discount
     */
    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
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
     * @return period
     */
    public Integer getPeriod() {
        return period;
    }

    /**
     * 设置
     * @param period
     */
    public void setPeriod(Integer period) {
        this.period = period;
    }

    /**
     * 获取
     * @return prefix
     */
    public String getPrefix() {
        return prefix;
    }

    /**
     * 设置
     * @param prefix
     */
    public void setPrefix(String prefix) {
        this.prefix = prefix;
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

    public String toString() {
        return "MemberShip{id = " + id + ", name = " + name + ", price = " + price + ", discount = " + discount + ", description = " + description + ", period = " + period + ", prefix = " + prefix + ", type = " + type + "}";
    }
}
