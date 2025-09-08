package com.huang.entity.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;

/**
 * 邮件实体类
 */
public class Email {
    private Integer id;
    private String title;
    private String from;
    private String to;
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    private Integer sender;  // 发送者id
    private Byte role;  // 发送者的角色

    private Integer toId;  // 接收者id
    private Byte toRole;  // 接收者角色
    private Byte removed; // 是否被逻辑删除


    public Email() {
    }

    public Email(Integer id, String title, String from, String to, String content, LocalDateTime createTime, Integer sender, Byte role, Integer toId, Byte toRole, Byte removed) {
        this.id = id;
        this.title = title;
        this.from = from;
        this.to = to;
        this.content = content;
        this.createTime = createTime;
        this.sender = sender;
        this.role = role;
        this.toId = toId;
        this.toRole = toRole;
        this.removed = removed;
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
     * @return title
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置
     * @param title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 获取
     * @return from
     */
    public String getFrom() {
        return from;
    }

    /**
     * 设置
     * @param from
     */
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * 获取
     * @return to
     */
    public String getTo() {
        return to;
    }

    /**
     * 设置
     * @param to
     */
    public void setTo(String to) {
        this.to = to;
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
     * @return sender
     */
    public Integer getSender() {
        return sender;
    }

    /**
     * 设置
     * @param sender
     */
    public void setSender(Integer sender) {
        this.sender = sender;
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
     * @return toId
     */
    public Integer getToId() {
        return toId;
    }

    /**
     * 设置
     * @param toId
     */
    public void setToId(Integer toId) {
        this.toId = toId;
    }

    /**
     * 获取
     * @return toRole
     */
    public Byte getToRole() {
        return toRole;
    }

    /**
     * 设置
     * @param toRole
     */
    public void setToRole(Byte toRole) {
        this.toRole = toRole;
    }

    /**
     * 获取
     * @return removed
     */
    public Byte getRemoved() {
        return removed;
    }

    /**
     * 设置
     * @param removed
     */
    public void setRemoved(Byte removed) {
        this.removed = removed;
    }

    public String toString() {
        return "Email{id = " + id + ", title = " + title + ", from = " + from + ", to = " + to + ", content = " + content + ", createTime = " + createTime + ", sender = " + sender + ", role = " + role + ", toId = " + toId + ", toRole = " + toRole + ", removed = " + removed + "}";
    }
}
