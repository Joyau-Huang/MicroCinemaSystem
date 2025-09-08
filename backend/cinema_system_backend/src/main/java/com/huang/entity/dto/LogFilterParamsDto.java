package com.huang.entity.dto;

import java.time.LocalDateTime;

/**
 * 日志分页查询
 */
public class LogFilterParamsDto {
    private Integer currentPage;
    private Integer pageSize;
    private String name;
    private String type;
    private Byte role;
    private String[] dateRange;
    private LocalDateTime startTime;
    private LocalDateTime endTime;


    public LogFilterParamsDto() {
    }

    public LogFilterParamsDto(Integer currentPage, Integer pageSize, String name, String type, Byte role, String[] dateRange, LocalDateTime startTime, LocalDateTime endTime) {
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.name = name;
        this.type = type;
        this.role = role;
        this.dateRange = dateRange;
        this.startTime = startTime;
        this.endTime = endTime;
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
     * @return dateRange
     */
    public String[] getDateRange() {
        return dateRange;
    }

    /**
     * 设置
     * @param dateRange
     */
    public void setDateRange(String[] dateRange) {
        this.dateRange = dateRange;
    }

    /**
     * 获取
     * @return startTime
     */
    public LocalDateTime getStartTime() {
        return startTime;
    }

    /**
     * 设置
     * @param startTime
     */
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    /**
     * 获取
     * @return endTime
     */
    public LocalDateTime getEndTime() {
        return endTime;
    }

    /**
     * 设置
     * @param endTime
     */
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String toString() {
        return "LogFilterParamsDto{currentPage = " + currentPage + ", pageSize = " + pageSize + ", name = " + name + ", type = " + type + ", role = " + role + ", dateRange = " + dateRange + ", startTime = " + startTime + ", endTime = " + endTime + "}";
    }
}
