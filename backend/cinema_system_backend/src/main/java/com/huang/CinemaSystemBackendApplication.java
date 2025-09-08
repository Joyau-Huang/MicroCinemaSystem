package com.huang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement  // 注解事务控制
@EnableScheduling  // spring task
@EnableAsync
@MapperScan(basePackages = "com.huang.mapper")
public class CinemaSystemBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CinemaSystemBackendApplication.class, args);
    }

}
