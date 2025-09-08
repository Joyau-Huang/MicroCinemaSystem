package com.huang.entity.pojo;

/**
 * 电影所属地区
 */
public class MovieRegion {
    private Integer id;
    private String region;

    public MovieRegion() {
    }

    public MovieRegion(Integer id, String region) {
        this.id = id;
        this.region = region;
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
     * @return region
     */
    public String getRegion() {
        return region;
    }

    /**
     * 设置
     * @param region
     */
    public void setRegion(String region) {
        this.region = region;
    }

    public String toString() {
        return "MovieRegion{id = " + id + ", region = " + region + "}";
    }
}
