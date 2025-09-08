package com.huang.constant;

/**
 * redis的键和存储时间等
 * 规则： 项目名 + 功能模块 + 变量名
 */
public class RedisKeyConstants {
    public static final String phoneVerification = "csb:login:phoneVerification:";
    public static final long phoneVerificationTtl = 10;
    public static final String updatePwdVerification = "csb:login:updatePwdVerification:";
    public static final long updatePwdVerificationTtl = 10;
    public static final String dataStatisticsKeyPrefix = "csb:dataStatistics:";
}
