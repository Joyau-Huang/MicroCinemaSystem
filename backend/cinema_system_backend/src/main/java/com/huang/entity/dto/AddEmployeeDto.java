package com.huang.entity.dto;

/**
 * 新增员工参数封装
 */
public class AddEmployeeDto {
    private Integer id;
    private String jobNumber;
    private String password;
    private Integer age;
    private Byte role;
    private Byte gender;
    private String name;
    private String movieHall;
    private String email;
    private String phone;


    public AddEmployeeDto() {
    }

    public AddEmployeeDto(Integer id, String jobNumber, String password, Integer age, Byte role, Byte gender, String name, String movieHall, String email, String phone) {
        this.id = id;
        this.jobNumber = jobNumber;
        this.password = password;
        this.age = age;
        this.role = role;
        this.gender = gender;
        this.name = name;
        this.movieHall = movieHall;
        this.email = email;
        this.phone = phone;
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
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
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
     * @return movieHall
     */
    public String getMovieHall() {
        return movieHall;
    }

    /**
     * 设置
     * @param movieHall
     */
    public void setMovieHall(String movieHall) {
        this.movieHall = movieHall;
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

    public String toString() {
        return "AddEmployeeDto{id = " + id + ", jobNumber = " + jobNumber + ", password = " + password + ", age = " + age + ", role = " + role + ", gender = " + gender + ", name = " + name + ", movieHall = " + movieHall + ", email = " + email + ", phone = " + phone + "}";
    }
}
