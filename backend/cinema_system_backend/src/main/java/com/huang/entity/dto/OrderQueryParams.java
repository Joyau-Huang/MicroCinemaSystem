package com.huang.entity.dto;

/**
 * 管理端订单查询条件
 */
public class OrderQueryParams {
    private String ordersNumber;
    private Byte status;
    private Byte finished;
    private String[] dateRange;


    public OrderQueryParams() {
    }

    public OrderQueryParams(String ordersNumber, Byte status, Byte finished, String[] dateRange) {
        this.ordersNumber = ordersNumber;
        this.status = status;
        this.finished = finished;
        this.dateRange = dateRange;
    }

    /**
     * 获取
     * @return ordersNumber
     */
    public String getOrdersNumber() {
        return ordersNumber;
    }

    /**
     * 设置
     * @param ordersNumber
     */
    public void setOrdersNumber(String ordersNumber) {
        this.ordersNumber = ordersNumber;
    }

    /**
     * 获取
     * @return status
     */
    public Byte getStatus() {
        return status;
    }

    /**
     * 设置
     * @param status
     */
    public void setStatus(Byte status) {
        this.status = status;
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
     * @return dateRange
     */
    public String[] getDateRange() {
        return dateRange;
    }

    /**
     * 设置
     * @param dateRange
     */
    public void setDateRange(String[] dateRange) {
        this.dateRange = dateRange;
    }

    public String toString() {
        return "OrderQueryParams{ordersNumber = " + ordersNumber + ", status = " + status + ", finished = " + finished + ", dateRange = " + dateRange + "}";
    }
}
