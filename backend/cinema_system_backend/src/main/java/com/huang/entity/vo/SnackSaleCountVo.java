package com.huang.entity.vo;

/**
 * 零食销量Vo
 * 用于查询一个订单中的所有零食id以及该订单中每个零食的数量
 */
public class SnackSaleCountVo {
    private Integer sid;  // 零食id
    private Integer number;  // 该单id为sid的零食的数量

    public SnackSaleCountVo() {
    }

    public SnackSaleCountVo(Integer sid, Integer number) {
        this.sid = sid;
        this.number = number;
    }

    /**
     * 获取
     * @return sid
     */
    public Integer getSid() {
        return sid;
    }

    /**
     * 设置
     * @param sid
     */
    public void setSid(Integer sid) {
        this.sid = sid;
    }

    /**
     * 获取
     * @return number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * 设置
     * @param number
     */
    public void setNumber(Integer number) {
        this.number = number;
    }

    public String toString() {
        return "SnackSaleCountVo{sid = " + sid + ", number = " + number + "}";
    }
}
