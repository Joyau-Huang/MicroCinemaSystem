package com.huang.entity.dto;

/**
 * 用户主动修改密码
 */
public class ModifyPasswordDto {
    private Integer id;
    private String originPwd;
    private String newPwd;
    private String rePwd;

    public ModifyPasswordDto() {
    }

    public ModifyPasswordDto(Integer id, String originPwd, String newPwd, String rePwd) {
        this.id = id;
        this.originPwd = originPwd;
        this.newPwd = newPwd;
        this.rePwd = rePwd;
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
     * @return originPwd
     */
    public String getOriginPwd() {
        return originPwd;
    }

    /**
     * 设置
     * @param originPwd
     */
    public void setOriginPwd(String originPwd) {
        this.originPwd = originPwd;
    }

    /**
     * 获取
     * @return newPwd
     */
    public String getNewPwd() {
        return newPwd;
    }

    /**
     * 设置
     * @param newPwd
     */
    public void setNewPwd(String newPwd) {
        this.newPwd = newPwd;
    }

    /**
     * 获取
     * @return rePwd
     */
    public String getRePwd() {
        return rePwd;
    }

    /**
     * 设置
     * @param rePwd
     */
    public void setRePwd(String rePwd) {
        this.rePwd = rePwd;
    }

    public String toString() {
        return "ModifyPasswordDto{id = " + id + ", originPwd = " + originPwd + ", newPwd = " + newPwd + ", rePwd = " + rePwd + "}";
    }
}
