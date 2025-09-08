package com.huang.service.impl;

import com.huang.entity.pojo.Email;
import com.huang.entity.vo.UserMessageVo;
import com.huang.mapper.MessageMapper;
import com.huang.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    private MessageMapper msgMapper;

    /**
     * 查询一个用户的所有未删除消息
     */
    @Override
    public List<UserMessageVo> listById(Integer id) {
        return msgMapper.selectAll(id);
    }

    /**
     * 获取一条邮件的详细信息
     */
    @Override
    public Email getByMsgId(Integer id) {
        return msgMapper.selectById(id);
    }

    /**
     * 一条消息的逻辑删除
     */
    @Override
    public void updateRemovedById(Integer id) {
        msgMapper.updateRemovedById(id);
    }
}
