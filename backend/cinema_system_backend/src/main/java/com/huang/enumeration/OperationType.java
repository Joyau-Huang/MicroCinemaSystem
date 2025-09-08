package com.huang.enumeration;

public enum OperationType {
    insert("新增"),
    delete("删除"),
    update("修改"),
    inject("接单"),
    reject("拒单"),
    finish("完成");
    String value;

    public String getValue() {
        return value;
    }

    OperationType(String value) {
        this.value = value;
    }
}
