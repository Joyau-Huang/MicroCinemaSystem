package com.huang.entity.vo;

/**
 * 各订单量统计
 */
public class OrderNumberCountVo {
    private String[] boxList;
    private String[] msList;
    private String[] snackList;
    private String[] dateList;

    public OrderNumberCountVo() {
    }

    public OrderNumberCountVo(String[] boxList, String[] msList, String[] snackList, String[] dateList) {
        this.boxList = boxList;
        this.msList = msList;
        this.snackList = snackList;
        this.dateList = dateList;
    }

    /**
     * 获取
     * @return boxList
     */
    public String[] getBoxList() {
        return boxList;
    }

    /**
     * 设置
     * @param boxList
     */
    public void setBoxList(String[] boxList) {
        this.boxList = boxList;
    }

    /**
     * 获取
     * @return msList
     */
    public String[] getMsList() {
        return msList;
    }

    /**
     * 设置
     * @param msList
     */
    public void setMsList(String[] msList) {
        this.msList = msList;
    }

    /**
     * 获取
     * @return snackList
     */
    public String[] getSnackList() {
        return snackList;
    }

    /**
     * 设置
     * @param snackList
     */
    public void setSnackList(String[] snackList) {
        this.snackList = snackList;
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

    public String toString() {
        return "OrderNumberCountVo{boxList = " + boxList + ", msList = " + msList + ", snackList = " + snackList + ", dateList = " + dateList + "}";
    }
}
