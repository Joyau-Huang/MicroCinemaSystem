package com.huang.entity.vo;

/**
 * 电影销量的基础数据封装
 */
public class MovieCountVo {
    private String name;
    private Integer number;

    public MovieCountVo() {
    }

    public MovieCountVo(String name, Integer number) {
        this.name = name;
        this.number = number;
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

    public String toString() {
        return "MovieCountVo{name = " + name + ", number = " + number + "}";
    }
}
