package com.huang.controller.user;

import com.huang.entity.pojo.Email;
import com.huang.entity.result.Result;
import com.huang.entity.vo.UserMessageVo;
import com.huang.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/user/message")
@Slf4j
public class MessageController {
    @Autowired
    private MessageService msgService;
    /**
     * 根据用户id,返回该用户的所有未被逻辑删除的消息的基本信息
     */
    @GetMapping("/list/{id}")
    public Result<List<UserMessageVo>> getMessageList(@PathVariable Integer id){
        log.warn("拉取消息列表 -> {}", LocalTime.now());
        List<UserMessageVo> vo = msgService.listById(id);
        return Result.success(vo);
    }

    /**
     * 根据消息id或者这条消息的详细信息
     */
    @GetMapping("/{id}")
    public Result<Email> getMessageById(@PathVariable Integer id) {
        Email email = msgService.getByMsgId(id);
        return Result.success(email);
    }
    /**
     * 根据id对某条消息进行逻辑删除
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        msgService.updateRemovedById(id);
        return Result.accomplish();
    }
}
