package com.huang.entity.dto;

/**
 * 用户端电影条件查询参数接收
 */
public class UserMovieFilterDto {
    private Integer ordered;
    private String type;
    private String region;
    private Integer year;
    private String actor;
    private Integer startIndex;
    private Integer pageSize;


    public UserMovieFilterDto() {
    }

    public UserMovieFilterDto(Integer ordered, String type, String region, Integer year, String actor, Integer startIndex, Integer pageSize) {
        this.ordered = ordered;
        this.type = type;
        this.region = region;
        this.year = year;
        this.actor = actor;
        this.startIndex = startIndex;
        this.pageSize = pageSize;
    }

    /**
     * 获取
     * @return ordered
     */
    public Integer getOrdered() {
        return ordered;
    }

    /**
     * 设置
     * @param ordered
     */
    public void setOrdered(Integer ordered) {
        this.ordered = ordered;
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

    /**
     * 获取
     * @return year
     */
    public Integer getYear() {
        return year;
    }

    /**
     * 设置
     * @param year
     */
    public void setYear(Integer year) {
        this.year = year;
    }

    /**
     * 获取
     * @return actor
     */
    public String getActor() {
        return actor;
    }

    /**
     * 设置
     * @param actor
     */
    public void setActor(String actor) {
        this.actor = actor;
    }

    /**
     * 获取
     * @return startIndex
     */
    public Integer getStartIndex() {
        return startIndex;
    }

    /**
     * 设置
     * @param startIndex
     */
    public void setStartIndex(Integer startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * 获取
     * @return pageSize
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String toString() {
        return "UserMovieFilterDto{ordered = " + ordered + ", type = " + type + ", region = " + region + ", year = " + year + ", actor = " + actor + ", startIndex = " + startIndex + ", pageSize = " + pageSize + "}";
    }
}
