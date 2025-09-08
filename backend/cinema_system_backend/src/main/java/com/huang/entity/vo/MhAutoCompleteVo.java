package com.huang.entity.vo;

/**
 * 影厅自动补全框的返回对象封装
 */
public class MhAutoCompleteVo {
    private Integer id;
    private String value;

    public MhAutoCompleteVo() {
    }

    public MhAutoCompleteVo(Integer id, String value) {
        this.id = id;
        this.value = value;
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
     * @return value
     */
    public String getValue() {
        return value;
    }

    /**
     * 设置
     * @param value
     */
    public void setValue(String value) {
        this.value = value;
    }

    public String toString() {
        return "MhAutoCompleteVo{id = " + id + ", value = " + value + "}";
    }
}
