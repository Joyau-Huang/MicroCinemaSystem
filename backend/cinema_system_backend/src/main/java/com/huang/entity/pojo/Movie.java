package com.huang.entity.pojo;

import java.math.BigDecimal;

/**
 * 电影实体类
 */
public class Movie {
    private Integer id;
    private String name;
    private String description;
    private String director;
    private String actor;
    private Integer typeId;
    private BigDecimal star;
    private Integer regionId;
    private Integer releaseTime;
    private String pic;
    private String preview;
    private BigDecimal score;
    private Integer partnerId;
    // 冗余字段
    private String type;
    private String region;
    private String partner;
    private Integer count; // 观看次数


    public Movie() {
    }

    public Movie(Integer id, String name, String description, String director, String actor, Integer typeId, BigDecimal star, Integer regionId, Integer releaseTime, String pic, String preview, BigDecimal score, Integer partnerId, String type, String region, String partner, Integer count) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.director = director;
        this.actor = actor;
        this.typeId = typeId;
        this.star = star;
        this.regionId = regionId;
        this.releaseTime = releaseTime;
        this.pic = pic;
        this.preview = preview;
        this.score = score;
        this.partnerId = partnerId;
        this.type = type;
        this.region = region;
        this.partner = partner;
        this.count = count;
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
     * @return director
     */
    public String getDirector() {
        return director;
    }

    /**
     * 设置
     * @param director
     */
    public void setDirector(String director) {
        this.director = director;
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
     * @return typeId
     */
    public Integer getTypeId() {
        return typeId;
    }

    /**
     * 设置
     * @param typeId
     */
    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    /**
     * 获取
     * @return star
     */
    public BigDecimal getStar() {
        return star;
    }

    /**
     * 设置
     * @param star
     */
    public void setStar(BigDecimal star) {
        this.star = star;
    }

    /**
     * 获取
     * @return regionId
     */
    public Integer getRegionId() {
        return regionId;
    }

    /**
     * 设置
     * @param regionId
     */
    public void setRegionId(Integer regionId) {
        this.regionId = regionId;
    }

    /**
     * 获取
     * @return releaseTime
     */
    public Integer getReleaseTime() {
        return releaseTime;
    }

    /**
     * 设置
     * @param releaseTime
     */
    public void setReleaseTime(Integer releaseTime) {
        this.releaseTime = releaseTime;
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
     * @return preview
     */
    public String getPreview() {
        return preview;
    }

    /**
     * 设置
     * @param preview
     */
    public void setPreview(String preview) {
        this.preview = preview;
    }

    /**
     * 获取
     * @return score
     */
    public BigDecimal getScore() {
        return score;
    }

    /**
     * 设置
     * @param score
     */
    public void setScore(BigDecimal score) {
        this.score = score;
    }

    /**
     * 获取
     * @return partnerId
     */
    public Integer getPartnerId() {
        return partnerId;
    }

    /**
     * 设置
     * @param partnerId
     */
    public void setPartnerId(Integer partnerId) {
        this.partnerId = partnerId;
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
     * @return partner
     */
    public String getPartner() {
        return partner;
    }

    /**
     * 设置
     * @param partner
     */
    public void setPartner(String partner) {
        this.partner = partner;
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

    public String toString() {
        return "Movie{id = " + id + ", name = " + name + ", description = " + description + ", director = " + director + ", actor = " + actor + ", typeId = " + typeId + ", star = " + star + ", regionId = " + regionId + ", releaseTime = " + releaseTime + ", pic = " + pic + ", preview = " + preview + ", score = " + score + ", partnerId = " + partnerId + ", type = " + type + ", region = " + region + ", partner = " + partner + ", count = " + count + "}";
    }
}
