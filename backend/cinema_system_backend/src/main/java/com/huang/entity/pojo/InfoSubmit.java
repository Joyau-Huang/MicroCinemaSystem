package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

/**
 * 审核信息提交参数封装
 */
public class InfoSubmit {
    private Integer id;
    private Integer empId;
    private String content;
    private Byte finished;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finishTime;
    private Integer finishId;
    private Byte delFlag;  // 逻辑删除状态
    private String remark;
    private String reason;


    public InfoSubmit() {
    }

    public InfoSubmit(Integer id, Integer empId, String content, Byte finished, LocalDateTime createTime, LocalDateTime finishTime, Integer finishId, Byte delFlag, String remark, String reason) {
        this.id = id;
        this.empId = empId;
        this.content = content;
        this.finished = finished;
        this.createTime = createTime;
        this.finishTime = finishTime;
        this.finishId = finishId;
        this.delFlag = delFlag;
        this.remark = remark;
        this.reason = reason;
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
     * @return finished
     */
    public Byte getFinished() {
        return finished;
    }

    /**
     * 设置
     * @param finished
     */
    public void setFinished(Byte finished) {
        this.finished = finished;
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
     * @return reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * 设置
     * @param reason
     */
    public void setReason(String reason) {
        this.reason = reason;
    }

    public String toString() {
        return "InfoSubmit{id = " + id + ", empId = " + empId + ", content = " + content + ", finished = " + finished + ", createTime = " + createTime + ", finishTime = " + finishTime + ", finishId = " + finishId + ", delFlag = " + delFlag + ", remark = " + remark + ", reason = " + reason + "}";
    }
}
