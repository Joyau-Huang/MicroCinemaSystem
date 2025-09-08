package com.huang.exception;

/**
 * 验证失败异常
 */
public class VerificationFailException extends RuntimeException{
    public VerificationFailException(String msg) {
        super(msg);
    }
}
