package com.huang.entity.dto;

/**
 * 话题搜索dto
 */
public class QueryTopicDto {
    private String orderWay;  // 排序方式
    private String condition;   // 查询条件

    public QueryTopicDto() {
    }

    public QueryTopicDto(String orderWay, String condition) {
        this.orderWay = orderWay;
        this.condition = condition;
    }

    /**
     * 获取
     * @return orderWay
     */
    public String getOrderWay() {
        return orderWay;
    }

    /**
     * 设置
     * @param orderWay
     */
    public void setOrderWay(String orderWay) {
        this.orderWay = orderWay;
    }

    /**
     * 获取
     * @return condition
     */
    public String getCondition() {
        return condition;
    }

    /**
     * 设置
     * @param condition
     */
    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String toString() {
        return "QueryTopicDto{orderWay = " + orderWay + ", condition = " + condition + "}";
    }
}
