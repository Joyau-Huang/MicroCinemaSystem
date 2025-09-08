package com.huang.exception;

/**
 * 邮件发送失败
 */
public class SendEmailFailException extends RuntimeException {
    public SendEmailFailException(String msg) {
        super(msg);
    }
}
