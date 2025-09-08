package com.huang.entity.vo;

import java.math.BigDecimal;

public class SnackVo {
    private Integer id;
    private String name;
    private Integer number;
    private BigDecimal smallTotal;

    public SnackVo() {
    }

    public SnackVo(Integer id, String name, Integer number, BigDecimal smallTotal) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.smallTotal = smallTotal;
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

    /**
     * 获取
     * @return smallTotal
     */
    public BigDecimal getSmallTotal() {
        return smallTotal;
    }

    /**
     * 设置
     * @param smallTotal
     */
    public void setSmallTotal(BigDecimal smallTotal) {
        this.smallTotal = smallTotal;
    }

    public String toString() {
        return "SnackVo{id = " + id + ", name = " + name + ", number = " + number + ", smallTotal = " + smallTotal + "}";
    }
}
