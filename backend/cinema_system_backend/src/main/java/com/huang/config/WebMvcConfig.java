package com.huang.config;

import com.huang.interceptor.AdminLoginInterceptor;
import com.huang.interceptor.UserLoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * web配置类
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Autowired
    private AdminLoginInterceptor adminLoginInterceptor;
    @Autowired
    private UserLoginInterceptor userLoginInterceptor;
    /**
     * 注册一个管理端的登录拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 排除的拦截路径,管理端的登录和用户端的请求
        String[] pathPatterns = {"/admin/sa/login"};
        registry.addInterceptor(adminLoginInterceptor)
                .addPathPatterns("/admin/**", "/common/getBaseInfoByToken")
                .excludePathPatterns(pathPatterns);
        // 用户的拦截器
        String[] userPathPattern = {"/user/users/**", "/user/alipay/**"};
        registry.addInterceptor(userLoginInterceptor)
                .addPathPatterns("/user/**", "/common/getBaseUserInfoByToken")
                .excludePathPatterns(userPathPattern);
    }
}
