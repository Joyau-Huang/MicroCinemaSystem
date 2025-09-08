package com.huang.entity.result;

/**
 * 分页对象
 */
public class PageResult<T> {
    private Long total;  // 总条数
    private T data; // 详细记录

    public PageResult() {
    }

    public PageResult(Long total, T data) {
        this.total = total;
        this.data = data;
    }

    /**
     * 获取
     * @return total
     */
    public Long getTotal() {
        return total;
    }

    /**
     * 设置
     * @param total
     */
    public void setTotal(Long total) {
        this.total = total;
    }

    /**
     * 获取
     * @return data
     */
    public T getData() {
        return data;
    }

    /**
     * 设置
     * @param data
     */
    public void setData(T data) {
        this.data = data;
    }

    public String toString() {
        return "PageResult{total = " + total + ", data = " + data + "}";
    }
}
