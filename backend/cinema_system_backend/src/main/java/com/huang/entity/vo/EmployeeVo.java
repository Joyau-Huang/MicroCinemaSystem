package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 返回员工查询信息
 */
public class EmployeeVo {
    // todo,员工表缺少入职时间
    private Integer id;
    private String jobNumber; // 工号，用于登录
    private String name;
    private Byte gender;
    private String phone;
    private String avatar;
    private Integer movieHall; // 所属影厅id
    private String movieHallName; // 员工的所属影厅的名字
    private Integer age;
    private BigDecimal score; // 员工的评分
    private Byte role; // 角色 2表示管理员，3表示普通员工
    private String email;
    private Byte status;


    public EmployeeVo() {
    }

    public EmployeeVo(Integer id, String jobNumber, String name, Byte gender, String phone, String avatar, Integer movieHall, String movieHallName, Integer age, BigDecimal score, Byte role, String email, Byte status) {
        this.id = id;
        this.jobNumber = jobNumber;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.avatar = avatar;
        this.movieHall = movieHall;
        this.movieHallName = movieHallName;
        this.age = age;
        this.score = score;
        this.role = role;
        this.email = email;
        this.status = status;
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
     * @return jobNumber
     */
    public String getJobNumber() {
        return jobNumber;
    }

    /**
     * 设置
     * @param jobNumber
     */
    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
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
     * @return gender
     */
    public Byte getGender() {
        return gender;
    }

    /**
     * 设置
     * @param gender
     */
    public void setGender(Byte gender) {
        this.gender = gender;
    }

    /**
     * 获取
     * @return phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 设置
     * @param phone
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * 获取
     * @return avatar
     */
    public String getAvatar() {
        return avatar;
    }

    /**
     * 设置
     * @param avatar
     */
    public void setAvatar(String avatar) {
        this.avatar = avatar;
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
     * @return age
     */
    public Integer getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(Integer age) {
        this.age = age;
    }

    /**
     * 获取
     * @return score
     */
    public BigDecimal getScore() {
        return score;
    }

    /**
     * 设置
     * @param score
     */
    public void setScore(BigDecimal score) {
        this.score = score;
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
     * @return status
     */
    public Byte getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Byte status) {
        this.status = status;
    }

    public String toString() {
        return "EmployeeVo{id = " + id + ", jobNumber = " + jobNumber + ", name = " + name + ", gender = " + gender + ", phone = " + phone + ", avatar = " + avatar + ", movieHall = " + movieHall + ", movieHallName = " + movieHallName + ", age = " + age + ", score = " + score + ", role = " + role + ", email = " + email + ", status = " + status + "}";
    }
}
