package com.huang.entity.vo;

import java.math.BigDecimal;

/**
 * 影厅分布的消息返回
 */
public class ChinaMapDataVo {
    private String name;
    private Integer value;

    public ChinaMapDataVo() {
    }

    public ChinaMapDataVo(String name, Integer value) {
        this.name = name;
        this.value = value;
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
     * @return value
     */
    public Integer getValue() {
        return value;
    }

    /**
     * 设置
     * @param value
     */
    public void setValue(Integer value) {
        this.value = value;
    }

    public String toString() {
        return "ChinaMapDataVo{name = " + name + ", value = " + value + "}";
    }
}
