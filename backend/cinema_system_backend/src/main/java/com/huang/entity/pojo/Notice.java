package com.huang.entity.pojo;

/**
 * 系统公告
 */
public class Notice {
    private Integer id;
    private String content;

    public Notice() {
    }

    public Notice(Integer id, String content) {
        this.id = id;
        this.content = content;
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

    public String toString() {
        return "Notice{id = " + id + ", content = " + content + "}";
    }
}
