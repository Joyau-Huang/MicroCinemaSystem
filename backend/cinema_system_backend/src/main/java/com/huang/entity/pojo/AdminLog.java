package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 管理端日志对象
 */
public class AdminLog {
    private Integer id;
    private String module;
    private Integer userId;
    private Byte userRole;
    private String name;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime time;
    private String remark;
    private String type;

    public AdminLog() {
    }

    public AdminLog(Integer id, String module, Integer userId, Byte userRole, String name, LocalDateTime time, String remark, String type) {
        this.id = id;
        this.module = module;
        this.userId = userId;
        this.userRole = userRole;
        this.name = name;
        this.time = time;
        this.remark = remark;
        this.type = type;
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
     * @return module
     */
    public String getModule() {
        return module;
    }

    /**
     * 设置
     * @param module
     */
    public void setModule(String module) {
        this.module = module;
    }

    /**
     * 获取
     * @return userId
     */
    public Integer getUserId() {
        return userId;
    }

    /**
     * 设置
     * @param userId
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    /**
     * 获取
     * @return userRole
     */
    public Byte getUserRole() {
        return userRole;
    }

    /**
     * 设置
     * @param userRole
     */
    public void setUserRole(Byte userRole) {
        this.userRole = userRole;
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
     * @return time
     */
    public LocalDateTime getTime() {
        return time;
    }

    /**
     * 设置
     * @param time
     */
    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    /**
     * 获取
     * @return remark
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 设置
     * @param remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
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

    public String toString() {
        return "AdminLog{id = " + id + ", module = " + module + ", userId = " + userId + ", userRole = " + userRole + ", name = " + name + ", time = " + time + ", remark = " + remark + ", type = " + type + "}";
    }
}
