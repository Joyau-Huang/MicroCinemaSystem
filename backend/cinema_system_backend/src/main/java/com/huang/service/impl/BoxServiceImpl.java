package com.huang.service.impl;

import com.huang.entity.pojo.Box;
import com.huang.mapper.BoxMapper;
import com.huang.service.BoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoxServiceImpl implements BoxService {
    @Autowired
    private BoxMapper boxMapper;

    /**
     * 获取一个影厅的全部包厢信息
     * 已弃用
     */
    @Override
    public List<Box> getById(Integer id) {
        return boxMapper.getById(id);
    }


    @Override
    public void update(Box box) {
        boxMapper.update(box);
    }

    @Override
    public void add(Box box) {
        boxMapper.add(box);
    }

    @Override
    public void delete(Integer id) {
        boxMapper.delete(id);
    }

    /**
     * 获取影厅的所有正常的包厢
     */
    @Override
    public List<Box> getByIdAndStatusNormal(Integer id) {
        return boxMapper.getByIdAndStatus(id);
    }

    /**
     * 给某个包厢的被预定次数加上1
     */
    @Override
    public void plusCountByBoxId(Integer boxId) {
       boxMapper.plusOneNumber(boxId);
    }
}
