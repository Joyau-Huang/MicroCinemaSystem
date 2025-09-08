package com.huang.entity.dto;

/**
 * 修改管理员的参数封装
 */
public class ModifyAdminDto {
    private Integer id;
    private Integer movieHall;
    private String name;

    public ModifyAdminDto() {
    }

    public ModifyAdminDto(Integer id, Integer movieHall, String name) {
        this.id = id;
        this.movieHall = movieHall;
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
     * @return movieHall
     */
    public Integer getMovieHall() {
        return movieHall;
    }

    /**
     * 设置
     * @param movieHall
     */
    public void setMovieHall(Integer movieHall) {
        this.movieHall = movieHall;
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
        return "ModifyAdminDto{id = " + id + ", movieHall = " + movieHall + ", name = " + name + "}";
    }
}
