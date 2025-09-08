package com.huang.exception;

/**
 * 用户没有绑定手机号异常
 */
public class UserNotBindingPhoneException extends RuntimeException{
    public UserNotBindingPhoneException(String msg) {
        super(msg);
    }
}
