package com.huang.entity.pojo;

/**
 * 电影合作方
 */
public class Partner {
    private Integer id;
    private String name;

    public Partner() {
    }

    public Partner(Integer id, String name) {
        this.id = id;
        this.name = name;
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

    public String toString() {
        return "Partner{id = " + id + ", name = " + name + "}";
    }
}
