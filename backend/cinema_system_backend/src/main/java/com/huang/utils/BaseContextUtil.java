package com.huang.utils;

import com.huang.entity.vo.TokenPayload;

/**
 * ThreadLocal的工具类
 */
public class BaseContextUtil {
    private static final ThreadLocal<TokenPayload> threadLocal = new ThreadLocal<>();

    /**
     * 设置值
     */
    public static void setData(TokenPayload payload) {
        threadLocal.set(payload);
    }

    /**
     * 获取值
     */
    public static TokenPayload getData() {
        return threadLocal.get();
    }

    /**
     * 删除值
     */
    public static void removeData(){
        threadLocal.remove();
    }

}
