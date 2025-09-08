package com.huang.exception;

/**
 * 未鉴权异常
 */
public class AuthNotVerificationException extends RuntimeException {
    public AuthNotVerificationException(String msg) {
        super(msg);
    }
}
