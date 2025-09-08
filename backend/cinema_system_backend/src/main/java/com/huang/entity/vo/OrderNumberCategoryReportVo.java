package com.huang.entity.vo;

import java.util.Map;

/**
 * 订单量分类统计
 */
public class OrderNumberCategoryReportVo {
    private Map<String, Object> snack;
    private Map<String, Object> membership;
    private Map<String, Object> box;


    public OrderNumberCategoryReportVo() {
    }

    public OrderNumberCategoryReportVo(Map<String, Object> snack, Map<String, Object> membership, Map<String, Object> box) {
        this.snack = snack;
        this.membership = membership;
        this.box = box;
    }

    /**
     * 获取
     * @return snack
     */
    public Map<String, Object> getSnack() {
        return snack;
    }

    /**
     * 设置
     * @param snack
     */
    public void setSnack(Map<String, Object> snack) {
        this.snack = snack;
    }

    /**
     * 获取
     * @return membership
     */
    public Map<String, Object> getMembership() {
        return membership;
    }

    /**
     * 设置
     * @param membership
     */
    public void setMembership(Map<String, Object> membership) {
        this.membership = membership;
    }

    /**
     * 获取
     * @return box
     */
    public Map<String, Object> getBox() {
        return box;
    }

    /**
     * 设置
     * @param box
     */
    public void setBox(Map<String, Object> box) {
        this.box = box;
    }

    public String toString() {
        return "OrderNumberCategoryReportVo{snack = " + snack + ", membership = " + membership + ", box = " + box + "}";
    }
}
