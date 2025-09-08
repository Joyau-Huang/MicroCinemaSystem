package com.huang.utils;

/**
 * 正则校验工具类
 */
public class RegexUtil {
    private RegexUtil() {}
    public static Boolean isMail(String mailAddress) {
         // 定义邮箱校验正则
        String regex = "^(\\w+([-.][A-Za-z0-9]+)*){3,18}@\\w+([-.][A-Za-z0-9]+)*\\.\\w+([-.][A-Za-z0-9]+)*$";
        return mailAddress.matches(regex);
    }
}
