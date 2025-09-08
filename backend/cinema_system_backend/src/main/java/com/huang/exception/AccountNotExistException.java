package com.huang.exception;

/**
 * 账户不存在异常
 */
public class AccountNotExistException extends RuntimeException{
    public AccountNotExistException(String msg) {
        super(msg);
    }
}
