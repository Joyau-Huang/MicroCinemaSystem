package com.huang.exceptionHandler;

import com.huang.constant.ErrorMessage;
import com.huang.entity.result.Result;
import com.huang.exception.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.huang.constant.ErrorMessage.*;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /**
     * 通用的业务异常
     */
    @ExceptionHandler
    public Result<String> captureCustomException(CustomException e) {
        log.warn(e.getMessage());
        return Result.fail(e.getMessage());
    }
    /**
     * 订单状态异常
     */
    @ExceptionHandler
    public Result<String> captureOrderStatusException(OrderStatusException e) {
        log.warn(e.getMessage());
        return Result.fail(e.getMessage());
    }
    /**
     * 员工状态异常
     */
    @ExceptionHandler
    public Result<String> captureEmployeeStatusException(EmployeeStatusException e) {
        log.warn(e.getMessage());
        return Result.fail(e.getMessage());
    }
    /**
     * 手机号未绑定异常
     */
    @ExceptionHandler
    public Result<String> captureUserNotBindingPhoneException(UserNotBindingPhoneException e) {
        log.warn("手机号未绑定异常 -> {}", e.getMessage());
        return Result.fail(userNotBindingPhone);
    }
    /**
     * 文件上传异常
     */
    @ExceptionHandler
    public Result<String> captureFileUploadException(FileUploadException e) {
        log.warn("文件上传异常 -> {}", e.getMessage());
        return Result.fail(fileUploadError);
    }
    /**
     * 参数校验不通过
     */
    @ExceptionHandler
    public Result<String> captureParamsException(ParamsException e) {
        log.warn("参数异常,没有查询到数据异常 -> {}", e.getMessage());
        return Result.fail(ErrorMessage.paramsIll);
    }
    /**
     * 权限未验证异常->未登录
     */
    @ExceptionHandler
    public Result<String> captureAuthNotVerificationException(AuthNotVerificationException e) {
        log.warn("未鉴权异常 -> {}", e.getMessage());
        return Result.fail(anthNotVerification);
    }
    /**
     * 验证失败异常
     */
    @ExceptionHandler
    public Result<String> captureVerificationFailException(VerificationFailException e) {
        log.warn("验证失败异常-> {}", e.getMessage());
        return Result.fail(verificationNotMatch);
    }
    /**
     * 昵称冲突异常
     */
    @ExceptionHandler
    public Result<String> captureNicknameConflictException(NicknameConflictException e) {
        log.warn("昵称冲突异常 -> {}", e.getMessage());
        return Result.fail(nicknameConflictException);
    }
    /**
     * 账户名不存在异常
     */
    @ExceptionHandler
    public Result<String> captureAccountNotExistException(AccountNotExistException e) {
        log.warn("账号异常 -> {}" ,e.getMessage());
        return Result.fail(accountNotExist);
    }
    /**
     * 密码错误异常
     */
    @ExceptionHandler
    public Result<String> capturePasswordErrorException(PasswordErrorException e) {
        log.warn("密码错误异常 -> {}",e.getMessage());
        return Result.fail(e.getMessage());
    }
    /**
     * 邮件格式错误
     * @param e
     * @return
     */
    @ExceptionHandler
    public Result<String> captureEmailFormatError(EmailFormatException e) {
        log.warn(e.getMessage());
        return Result.fail(emailFormatError);
    }
    @ExceptionHandler
    public Result<String> captureSndEmailFail(SendEmailFailException e) {  // 捕获SendEmailFailException异常
        log.warn(e.getMessage()); // 打印错误信息
        return Result.fail(sendEmailFailError); // 向前台返回提示信息
    }
}
