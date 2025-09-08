package com.huang.entity.pojo;

/**
 * 电影类型实体类
 */
public class MovieType {
    private Integer id;
    private String type;

    public MovieType() {
    }

    public MovieType(Integer id, String type) {
        this.id = id;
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

    public String toString() {
        return "MovieType{id = " + id + ", type = " + type + "}";
    }
}
