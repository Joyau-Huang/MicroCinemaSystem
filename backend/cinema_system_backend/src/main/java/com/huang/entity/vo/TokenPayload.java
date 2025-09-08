package com.huang.entity.vo;

/**
 * token中携带的负载封装在该类中
 */
public class TokenPayload {
    private Integer id;
    private Byte role; // 该属性在用户的token中是没有的

    public TokenPayload() {
    }

    public TokenPayload(Integer id, Byte role) {
        this.id = id;
        this.role = role;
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

    public String toString() {
        return "AdminTokenPayload{id = " + id + ", role = " + role + "}";
    }
}
