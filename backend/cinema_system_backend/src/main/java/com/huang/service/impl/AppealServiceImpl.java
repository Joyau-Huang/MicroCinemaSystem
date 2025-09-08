package com.huang.service.impl;

import com.huang.entity.pojo.UserAppeal;
import com.huang.entity.vo.AppealVo;
import com.huang.mapper.AppealMapper;
import com.huang.service.AppealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppealServiceImpl implements AppealService {
    @Autowired
    private AppealMapper appealMapper;

    /**
     * 新增一条申诉
     */
    @Override
    public void add(UserAppeal appeal) {
        appeal.setCreateTime(LocalDateTime.now());
        appeal.setFinished(Byte.valueOf("0"));
        appeal.setDelFlag(Byte.valueOf("0"));
        appealMapper.add(appeal);
    }

    /**
     * 根据用户查询
     */
    @Override
    public List<UserAppeal> getByUserId(Integer id) {
        return appealMapper.getByUserId(id);
    }

    /**
     * 撤回
     */
    @Override
    public void logicDelete(Integer id) {
        appealMapper.deleteById(id);
    }

    /**
     * 获取全部，并包含一些冗余数据
     */
    @Override
    public List<AppealVo> getAll() {
        return appealMapper.getAll();
    }

    /**
     * 管理端完成一个申诉
     */
    @Override
    public void update(Integer id) {
        UserAppeal appeal = new UserAppeal();
        appeal.setId(id);
        appeal.setFinished(Byte.valueOf("1"));
        appeal.setFinishedTime(LocalDateTime.now());
        appealMapper.update(appeal);
    }
}
