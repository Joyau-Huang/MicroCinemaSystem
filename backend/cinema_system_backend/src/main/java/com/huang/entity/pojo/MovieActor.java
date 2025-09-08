package com.huang.entity.pojo;

/**
 * 电影演员表
 */
public class MovieActor {
    private Integer id;
    private String actor;  // 名字

    public MovieActor() {
    }

    public MovieActor(Integer id, String actor) {
        this.id = id;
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
        return "MovieActor{id = " + id + ", actor = " + actor + "}";
    }
}
