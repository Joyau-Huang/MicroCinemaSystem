package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 用户端电影资源返回封装
 */
public class UserMovieVo {
    private Integer id;
    private String pic;
    private String name;
    private BigDecimal score;
    private String director;
    private String actor;

    public UserMovieVo() {
    }

    public UserMovieVo(Integer id, String pic, String name, BigDecimal score, String director, String actor) {
        this.id = id;
        this.pic = pic;
        this.name = name;
        this.score = score;
        this.director = director;
        this.actor = actor;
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

    public String toString() {
        return "UserMovieVo{id = " + id + ", pic = " + pic + ", name = " + name + ", score = " + score + ", director = " + director + ", actor = " + actor + "}";
    }
}
