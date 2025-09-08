package com.huang.controller.admin;

import com.huang.constant.ErrorMessage;
import com.huang.entity.dto.CommonPageDto;
import com.huang.entity.dto.UserParamsDto;
import com.huang.entity.pojo.Email;
import com.huang.entity.pojo.User;
import com.huang.entity.result.PageResult;
import com.huang.entity.result.Result;
import com.huang.exception.SendEmailFailException;
import com.huang.service.UserService;
import jakarta.mail.MessagingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 管理端用户模块
 */
@RestController(value = "adminUsers")
@RequestMapping("/admin/users")
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;
    /**
     * 用户分页查询，不带过滤条件
     * ------该接口已弃用------
     */
    @GetMapping
    public Result<PageResult<List<User>>> list(CommonPageDto dto){
        PageResult<List<User>> pr = userService.list(dto);
        return Result.success(pr);
    }
    /**
     * 分页 + 多条件查询
     * 只查询没有被禁用的账号
     */
    @PostMapping
    public Result<PageResult<List<User>>> getByParams(@RequestBody UserParamsDto dto) {
        PageResult<List<User>> pr = userService.conditionQuery(dto);
        return Result.success(pr);
    }

    /**
     * 发送邮件
     * 注意，该方法必须经过管理端的拦截器, 因为需要在数据库中进行记录，需要id和角色
     * 特别注意，该接口虽然定义在userController中，但经过后期强化，其实这个接口是通用的，但不能简单的将其放到commonController中
     * 因为该方法必须被拦截
     */
    @PostMapping("/email")
    public Result sendmail(@RequestParam String content,
                           @RequestParam String from,
                           @RequestParam String to,
                           @RequestParam String title,
                           @RequestParam Integer toId,
                           @RequestParam Byte toRole,
                           @RequestPart(name = "file", required = false) MultipartFile file){  // 由于可能含有附件，所以参数分别接收后再进行封装
        try {
            System.out.println("附件：" + file);
            Email emailObj = new Email();
            emailObj.setFrom(from);
            emailObj.setTo(to);
            emailObj.setTitle(title);
            emailObj.setContent(content);
            emailObj.setToId(toId);
            emailObj.setToRole(toRole);
            userService.sendEmail(emailObj, file);
        } catch (Exception e) {
            throw new SendEmailFailException(ErrorMessage.sendEmailFailError);
        }
        return Result.accomplish();
    }

    /**
     * 批量禁用用户账号
     */
    @DeleteMapping("/batchBan/{ids}")
    public Result batchBan(@PathVariable List<Integer> ids) {
        userService.batchBan(ids);
        return Result.accomplish();
    }

    /**
     * 批量解禁
     */
    @PostMapping("/batchRelieve")
    public Result batchRelieve(@RequestBody List<Integer> ids){
        log.warn("ban参数 -> {}",ids);
        userService.batchRelieve(ids);
        return Result.accomplish();
    }
}
