package com.huang.utils;

import org.yaml.snakeyaml.Yaml;

import java.time.*;
import java.util.StringJoiner;

/**
 * 时间处理工具类
 */
public class DateUtil {
    private DateUtil (){}

    /**
     * 返回当前的日期时间的字符串形式
     * 例如： 2025-01-11-12-56-33 表示2025年1月11日12：56分33秒
     * 该字符串可以用于当作文件名后缀，如xxx-return值.xlsx
     * prefix 固定的字符串，用于指定文件名的固定部分
     */
    public static String getDateTimeToFileStr(String prefix){
        LocalDateTime ldt = LocalDateTime.now(); // 当前时间
        StringJoiner sj = new StringJoiner("-", prefix + "_", "");  // 指定分隔符，前缀，后缀
        int year = ldt.getYear();
        int month = ldt.getMonthValue();
        int day = ldt.getDayOfMonth();
        int hour = ldt.getHour();
        int minute = ldt.getMinute();
        int second = ldt.getSecond();
        return sj.add(Integer.toString(year))
                .add(Integer.toString(month))
                .add(Integer.toString(day))
                .add(Integer.toString(hour))
                .add(Integer.toString(minute))
                .add(Integer.toString(second))
                .toString();
    }

    /**
     * 将毫秒值字符串转换为东八区时间（LocalDateTime）
     * @param millisString 毫秒值字符串（例如 "1696142096000"）
     * @return 东八区时间（LocalDateTime）
     */
    public static LocalDateTime convertMillisToEastEightZone(String millisString) {
        // 将字符串解析为 long 类型的毫秒值
        long millis = Long.parseLong(millisString);
        // 将毫秒值转换为 Instant
        Instant instant = Instant.ofEpochMilli(millis);
        // 将 Instant 转换为东八区时间
        return instant.atZone(ZoneId.of("Asia/Shanghai")).toLocalDateTime();
    }

    /**
     * 根据生日计算当前年龄
     * @param birthday 生日（LocalDate 类型）
     * @return 当前年龄（整数）
     */
    public static int calculateAge(LocalDate birthday) {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 计算年龄
        Period period = Period.between(birthday, currentDate);
        // 返回年龄
        return period.getYears();
    }

}
