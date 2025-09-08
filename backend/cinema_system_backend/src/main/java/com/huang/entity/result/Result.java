package com.huang.entity.result;

/**
 * 普通结果返回对象
 */
public class Result<T> {
    private Integer code;  // 0代表成功，1代表失败
    private T data; // 载荷
    private String message;  // 消息

    /**
     * 快速返回成功结果
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(0, data, "操作成功");
    }

    /**
     * 快速返回操作成功但无数据返回的情况
     */
    // public static Object accomplish() {
    //     return new Result<>(0,null,"操作成功");
    // }
    public static Result accomplish() {
        return new Result(0, null, "操作成功");
    }

    /**
     * 快速返回失败结果
     */
    public static <T> Result<T> fail(String message) {
        return new Result<>(1,null,message);
    }

    public Result() {
    }

    public Result(Integer code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    /**
     * 获取
     * @return code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置
     * @param code
     */
    public void setCode(Integer code) {
        this.code = code;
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

    /**
     * 获取
     * @return message
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置
     * @param message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    public String toString() {
        return "Result{code = " + code + ", data = " + data + ", message = " + message + "}";
    }
}
