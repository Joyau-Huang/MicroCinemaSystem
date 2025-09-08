package com.huang.entity.vo;

public class OrderSumReportVo {
    private String[] dateList;
    private String[] numberList;

    public OrderSumReportVo() {
    }

    public OrderSumReportVo(String[] dateList, String[] numberList) {
        this.dateList = dateList;
        this.numberList = numberList;
    }

    /**
     * 获取
     * @return dateList
     */
    public String[] getDateList() {
        return dateList;
    }

    /**
     * 设置
     * @param dateList
     */
    public void setDateList(String[] dateList) {
        this.dateList = dateList;
    }

    /**
     * 获取
     * @return numberList
     */
    public String[] getNumberList() {
        return numberList;
    }

    /**
     * 设置
     * @param numberList
     */
    public void setNumberList(String[] numberList) {
        this.numberList = numberList;
    }

    public String toString() {
        return "OrderSumReportVo{dateList = " + dateList + ", numberList = " + numberList + "}";
    }
}
