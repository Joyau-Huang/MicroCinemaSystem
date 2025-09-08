package com.huang.exception;

/**
 * 昵称冲突异常
 */
public class NicknameConflictException extends RuntimeException{
    public NicknameConflictException(String msg) {
        super(msg);
    }
}
