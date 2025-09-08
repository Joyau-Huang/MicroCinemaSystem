package com.huang.entity.dto;


/**
 * 接收用户表查询条件 + 分页条件的对象
 */
public class UserParamsDto {
    private String nickname;
    private String registerTime;  // 接收一个时间戳
    private String email;
    private Integer currentPage;
    private Integer pageSize;
    private Byte ban;


    public UserParamsDto() {
    }

    public UserParamsDto(String nickname, String registerTime, String email, Integer currentPage, Integer pageSize, Byte ban) {
        this.nickname = nickname;
        this.registerTime = registerTime;
        this.email = email;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.ban = ban;
    }

    /**
     * 获取
     * @return nickname
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * 设置
     * @param nickname
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    /**
     * 获取
     * @return registerTime
     */
    public String getRegisterTime() {
        return registerTime;
    }

    /**
     * 设置
     * @param registerTime
     */
    public void setRegisterTime(String registerTime) {
        this.registerTime = registerTime;
    }

    /**
     * 获取
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * 设置
     * @param email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 获取
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return currentPage;
    }

    /**
     * 设置
     * @param currentPage
     */
    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    /**
     * 获取
     * @return pageSize
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    /**
     * 获取
     * @return ban
     */
    public Byte getBan() {
        return ban;
    }

    /**
     * 设置
     * @param ban
     */
    public void setBan(Byte ban) {
        this.ban = ban;
    }

    public String toString() {
        return "UserParamsDto{nickname = " + nickname + ", registerTime = " + registerTime + ", email = " + email + ", currentPage = " + currentPage + ", pageSize = " + pageSize + ", ban = " + ban + "}";
    }
}
