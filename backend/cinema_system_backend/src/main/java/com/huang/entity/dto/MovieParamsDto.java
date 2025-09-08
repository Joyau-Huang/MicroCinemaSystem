package com.huang.entity.dto;

/**
 * 接收电影数据的查询条件
 */
public class MovieParamsDto {
    private String name;
    private String director;
    private Integer typeId;
    private Integer partnerId;
    private Integer pageSize;
    private Integer currentPage;

    public MovieParamsDto() {
    }

    public MovieParamsDto(String name, String director, Integer typeId, Integer partnerId, Integer pageSize, Integer currentPage) {
        this.name = name;
        this.director = director;
        this.typeId = typeId;
        this.partnerId = partnerId;
        this.pageSize = pageSize;
        this.currentPage = currentPage;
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
     * @return director
     */
    public String getDirector() {
        return director;
    }

    /**
     * 设置
     * @param director
     */
    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * 获取
     * @return typeId
     */
    public Integer getTypeId() {
        return typeId;
    }

    /**
     * 设置
     * @param typeId
     */
    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    /**
     * 获取
     * @return partnerId
     */
    public Integer getPartnerId() {
        return partnerId;
    }

    /**
     * 设置
     * @param partnerId
     */
    public void setPartnerId(Integer partnerId) {
        this.partnerId = partnerId;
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

    public String toString() {
        return "MovieParamsDto{name = " + name + ", director = " + director + ", typeId = " + typeId + ", partnerId = " + partnerId + ", pageSize = " + pageSize + ", currentPage = " + currentPage + "}";
    }
}
