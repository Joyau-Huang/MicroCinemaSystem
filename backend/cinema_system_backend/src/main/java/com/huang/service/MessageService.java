package com.huang.service;

import com.huang.entity.pojo.Email;
import com.huang.entity.vo.UserMessageVo;

import java.util.List;

public interface MessageService {
    List<UserMessageVo> listById(Integer id);

    Email getByMsgId(Integer id);

    void updateRemovedById(Integer id);
}
