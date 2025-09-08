package com.huang.entity.dto;

import java.io.File;

/**
 * 接收邮件实体类
 */
public class EmailDto {
    private String subject;
    private String text;
    private String to;
    private File attachment; // 附件


    public EmailDto() {
    }

    public EmailDto(String subject, String text, String to, File attachment) {
        this.subject = subject;
        this.text = text;
        this.to = to;
        this.attachment = attachment;
    }

    /**
     * 获取
     * @return subject
     */
    public String getSubject() {
        return subject;
    }

    /**
     * 设置
     * @param subject
     */
    public void setSubject(String subject) {
        this.subject = subject;
    }

    /**
     * 获取
     * @return text
     */
    public String getText() {
        return text;
    }

    /**
     * 设置
     * @param text
     */
    public void setText(String text) {
        this.text = text;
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
     * @return attachment
     */
    public File getAttachment() {
        return attachment;
    }

    /**
     * 设置
     * @param attachment
     */
    public void setAttachment(File attachment) {
        this.attachment = attachment;
    }

    public String toString() {
        return "EmailDto{subject = " + subject + ", text = " + text + ", to = " + to + ", attachment = " + attachment + "}";
    }
}
