package com.huang.service;

import com.huang.entity.pojo.UserAppeal;
import com.huang.entity.vo.AppealVo;

import java.util.List;

public interface AppealService {
    void add(UserAppeal appeal);

    List<UserAppeal> getByUserId(Integer id);

    void logicDelete(Integer id);

    List<AppealVo> getAll();

    void update(Integer id);
}
