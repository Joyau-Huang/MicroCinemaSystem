package com.huang.entity.dto;

/**
 * 轮播图数据
 */
public class LbtDto {
    private Integer id;
    private String name;
    private String url;

    public LbtDto() {
    }

    public LbtDto(Integer id, String name, String url) {
        this.id = id;
        this.name = name;
        this.url = url;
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
     * @return url
     */
    public String getUrl() {
        return url;
    }

    /**
     * 设置
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        return "LbtDto{id = " + id + ", name = " + name + ", url = " + url + "}";
    }
}
