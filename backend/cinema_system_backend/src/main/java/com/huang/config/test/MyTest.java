package com.huang.config.test;


public class MyTest{
    static String str = "test";
    public static void main(String[] args) {
        str = "test1";
        method(str);
    }

    public static void method(String str){
        // str = "method";
        new Thread(() -> {
            System.out.println("方法内部执行 ->" + str);
        }).start();
    }
}