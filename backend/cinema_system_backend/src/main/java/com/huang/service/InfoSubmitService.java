package com.huang.service;

import com.huang.entity.dto.InfoCheckingDto;
import com.huang.entity.pojo.InfoSubmit;
import com.huang.entity.vo.CheckingInfoVo;

import java.util.List;

public interface InfoSubmitService {
    void add(InfoSubmit obj);

    List<InfoSubmit> listByEmpId(Integer empId);

    void deleteById(Integer id);

    List<CheckingInfoVo> getAll();

    void approve(Integer id, Integer saId);

    void pass(InfoCheckingDto dto);
}
