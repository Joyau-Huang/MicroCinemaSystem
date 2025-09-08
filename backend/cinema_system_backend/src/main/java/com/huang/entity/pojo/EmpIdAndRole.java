package com.huang.entity.pojo;

/**
 * 员工的id和role，用于在影厅管理员和普通员工之间定义唯一一个人
 */
public class EmpIdAndRole {
    private Integer id;
    private Byte role;

    public EmpIdAndRole() {
    }

    public EmpIdAndRole(Integer id, Byte role) {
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
        return "EmpIdAndRole{id = " + id + ", role = " + role + "}";
    }
}
