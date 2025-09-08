package com.huang.exception;

/**
 * 邮箱格式错误
 */
public class EmailFormatException extends RuntimeException{
    public EmailFormatException(String msg) {
        super(msg);
    }
}
