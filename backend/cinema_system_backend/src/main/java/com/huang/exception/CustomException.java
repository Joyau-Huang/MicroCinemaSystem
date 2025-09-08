package com.huang.exception;

/**
 * 通用业务异常
 */
public class CustomException extends RuntimeException {
    public CustomException(String msg) {
        super(msg);
    }
}
