package com.huang.annotation;

import com.huang.enumeration.OperationType;

import java.lang.annotation.*;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AutoLog {
    // 操作类型
    OperationType value();
    // 操作模块
    String operationModule();
    // 自定义消息
    String description();
}
