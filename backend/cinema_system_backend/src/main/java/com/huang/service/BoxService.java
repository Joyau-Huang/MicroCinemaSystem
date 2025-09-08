package com.huang.service;

import com.huang.entity.pojo.Box;

import java.util.List;

public interface BoxService {
    List<Box> getById(Integer id);

    void update(Box box);

    void add(Box box);

    void delete(Integer id);

    List<Box> getByIdAndStatusNormal(Integer id);

    void plusCountByBoxId(Integer boxId);
}
