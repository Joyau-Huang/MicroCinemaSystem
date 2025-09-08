package com.huang.exception;

public class OrderStatusException extends RuntimeException{
    public OrderStatusException(String msg) {
        super(msg);
    }
}
