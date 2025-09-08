package com.huang.entity.vo;

/**
 * 停单的websocket的用户集合的键
 */
public class ListenerOrdersMapVo {
    private Integer id;
    private Byte role;
    private String name;

    public ListenerOrdersMapVo() {
    }

    public ListenerOrdersMapVo(Integer id, Byte role, String name) {
        this.id = id;
        this.role = role;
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
     * @return role
     */
    public Byte getRole() {
        return role;
    }

    /**
     * 设置
     * @param role
     */
    public void setRole(Byte role) {
        this.role = role;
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
        return "ListenerOrdersMapVo{id = " + id + ", role = " + role + ", name = " + name + "}";
    }
}
