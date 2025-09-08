package com.huang.service;

import com.huang.entity.dto.LoginAdmin;
import com.huang.entity.pojo.SeniorAdmin;

import java.util.List;

public interface SeniorAdminService {
    String login(LoginAdmin loginSa);

    void add(SeniorAdmin sa);

    List<SeniorAdmin> list();

    void delete(Integer id);
}
