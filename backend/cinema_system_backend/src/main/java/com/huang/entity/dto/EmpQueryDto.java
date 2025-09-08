package com.huang.entity.dto;

import java.math.BigDecimal;

/**
 * 员工查询dto
 */
public class EmpQueryDto {
    private String name;
    private Byte role;
    private String movieHallName;   // 这里接收影厅地址进行精确匹配，而不使用id
    private Integer currentPage;
    private Integer pageSize;


    public EmpQueryDto() {
    }

    public EmpQueryDto(String name, Byte role, String movieHallName, Integer currentPage, Integer pageSize) {
        this.name = name;
        this.role = role;
        this.movieHallName = movieHallName;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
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
     * @return movieHallName
     */
    public String getMovieHallName() {
        return movieHallName;
    }

    /**
     * 设置
     * @param movieHallName
     */
    public void setMovieHallName(String movieHallName) {
        this.movieHallName = movieHallName;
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

    public String toString() {
        return "EmpQueryDto{name = " + name + ", role = " + role + ", movieHallName = " + movieHallName + ", currentPage = " + currentPage + ", pageSize = " + pageSize + "}";
    }
}
