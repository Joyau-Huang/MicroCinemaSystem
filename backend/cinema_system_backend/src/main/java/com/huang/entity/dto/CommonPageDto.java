package com.huang.entity.dto;

/**
 * 无筛选条件的分页参数
 *----- 该对象已被弃用------
 */
public class CommonPageDto {
    private Integer currentPage;
    private Integer pageSize;

    public CommonPageDto() {
    }

    public CommonPageDto(Integer currentPage, Integer pageSize) {
        this.currentPage = currentPage;
        this.pageSize = pageSize;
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
        return "CommonPageDto{currentPage = " + currentPage + ", pageSize = " + pageSize + "}";
    }
}
