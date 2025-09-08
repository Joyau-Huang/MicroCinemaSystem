package com.huang.entity.vo;

public class MovieCountReportVo {

    private String[] nameList;


    private String[] numberList;

    public MovieCountReportVo() {
    }

    public MovieCountReportVo(String[] nameList, String[] numberList) {
        this.nameList = nameList;
        this.numberList = numberList;
    }

    /**
     * 获取
     * @return nameList
     */
    public String[] getNameList() {
        return nameList;
    }

    /**
     * 设置
     * @param nameList
     */
    public void setNameList(String[] nameList) {
        this.nameList = nameList;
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
        return "MovieCountReportVo{nameList = " + nameList + ", numberList = " + numberList + "}";
    }
}
