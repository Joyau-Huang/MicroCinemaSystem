package com.huang.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class CheckingInfoVo {
    private Integer id;
    private Integer empId;
    private String content;
    private Byte check;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finishTime;
    private Integer finishId;
    private Byte delFlag;  // 逻辑删除状态
    private String remark;
    private String empName;  // 提起审核员工的名字
    private String address;  // 提起审核的员工的所属影厅的地址

    public CheckingInfoVo() {
    }

    public CheckingInfoVo(Integer id, Integer empId, String content, Byte check, LocalDateTime createTime, LocalDateTime finishTime, Integer finishId, Byte delFlag, String remark, String empName, String address) {
        this.id = id;
        this.empId = empId;
        this.content = content;
        this.check = check;
        this.createTime = createTime;
        this.finishTime = finishTime;
        this.finishId = finishId;
        this.delFlag = delFlag;
        this.remark = remark;
        this.empName = empName;
        this.address = address;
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
     * @return empId
     */
    public Integer getEmpId() {
        return empId;
    }

    /**
     * 设置
     * @param empId
     */
    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    /**
     * 获取
     * @return content
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置
     * @param content
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * 获取
     * @return check
     */
    public Byte getCheck() {
        return check;
    }

    /**
     * 设置
     * @param check
     */
    public void setCheck(Byte check) {
        this.check = check;
    }

    /**
     * 获取
     * @return createTime
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置
     * @param createTime
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取
     * @return finishTime
     */
    public LocalDateTime getFinishTime() {
        return finishTime;
    }

    /**
     * 设置
     * @param finishTime
     */
    public void setFinishTime(LocalDateTime finishTime) {
        this.finishTime = finishTime;
    }

    /**
     * 获取
     * @return finishId
     */
    public Integer getFinishId() {
        return finishId;
    }

    /**
     * 设置
     * @param finishId
     */
    public void setFinishId(Integer finishId) {
        this.finishId = finishId;
    }

    /**
     * 获取
     * @return delFlag
     */
    public Byte getDelFlag() {
        return delFlag;
    }

    /**
     * 设置
     * @param delFlag
     */
    public void setDelFlag(Byte delFlag) {
        this.delFlag = delFlag;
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
     * @return empName
     */
    public String getEmpName() {
        return empName;
    }

    /**
     * 设置
     * @param empName
     */
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    /**
     * 获取
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * 设置
     * @param address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    public String toString() {
        return "CheckingInfoVo{id = " + id + ", empId = " + empId + ", content = " + content + ", check = " + check + ", createTime = " + createTime + ", finishTime = " + finishTime + ", finishId = " + finishId + ", delFlag = " + delFlag + ", remark = " + remark + ", empName = " + empName + ", address = " + address + "}";
    }
}
