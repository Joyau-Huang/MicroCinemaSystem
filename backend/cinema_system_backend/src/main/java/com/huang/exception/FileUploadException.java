package com.huang.exception;

/**
 * 文件上传异常
 */
public class FileUploadException extends RuntimeException{
    public FileUploadException(String msg) {
        super(msg);
    }
}
