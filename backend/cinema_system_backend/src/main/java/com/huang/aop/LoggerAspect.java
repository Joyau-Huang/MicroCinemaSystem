package com.huang.aop;

import com.huang.annotation.AutoLog;
import com.huang.entity.pojo.AdminLog;
import com.huang.entity.pojo.Employee;
import com.huang.entity.vo.TokenPayload;
import com.huang.enumeration.OperationType;
import com.huang.mapper.AdminLogMapper;
import com.huang.mapper.EmployeeMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;

/**
 * 记录自定义日志的切面
 */
@Component
@Aspect
@Slf4j
public class LoggerAspect {
    @Resource
    private EmployeeMapper employeeMapper;
    @Resource
    private AdminLogMapper adminLogMapper;

    /**
     * 注意
     * 这里的异步执行不能直接使用@Async,否则会与请求执行的线程不是同一个，导致获取请求对象失败，也就拿不到payload
     */
    @AfterReturning("method()")
    public void writeMyLog(JoinPoint joinPoint) {
        log.warn("------进入aop切面，开始进行增强------");
       // 从请求参数中获取负载
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
        if(requestAttributes == null) {
            log.warn("无法获取请求属性");
            return;
        }
        HttpServletRequest request = requestAttributes.getRequest();
        // 从 request 中获取 payload
        TokenPayload payload = (TokenPayload) request.getAttribute("payload");
        // 执行完代码逻辑后进行后置操作
        if(payload == null) {
            log.warn("没有获取到jwt中的负载");
            return;
        }

        Integer userId = payload.getId();
        Byte userRole = payload.getRole();
        // 如果角色是高管，不记录日志(员工和高管有些操作是重合的，但是下面获取姓名时只从员工表中查询数据，所以不对高管进行记录)
        if(userRole == 1) {
            log.warn("当前角色为高管，不记录日志");
            return;
        }
        Employee emp = employeeMapper.getById(userId);
        if(emp == null) {
            log.warn("没有正确获取到操作人信息");
            return;
        }

        // 将数据插入到数据库
        new Thread(() -> {
            String userName = emp.getName();
            MethodSignature signature = (MethodSignature)joinPoint.getSignature();
            Method method = signature.getMethod();
            AutoLog anno = method.getAnnotation(AutoLog.class);  // 获取方法上的注解
            OperationType type = anno.value();  // 获取操作类型
            String description = anno.description();  // 获取描述信息
            String module = anno.operationModule();  // 获取模块信息

            AdminLog logs = new AdminLog();
            logs.setUserId(userId);
            logs.setUserRole(userRole);
            logs.setName(userName);
            logs.setModule(module);
            logs.setType(type.getValue());
            logs.setRemark(description);
            adminLogMapper.insert(logs);
        }).start();
    }

    // 指定切点，对自定义注解进行拦截
    @Pointcut("execution(* com.huang.controller.admin.*.*(..)) && @annotation(com.huang.annotation.AutoLog)")
    public void method(){}
}
