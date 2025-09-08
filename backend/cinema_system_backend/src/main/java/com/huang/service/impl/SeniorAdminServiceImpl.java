package com.huang.service.impl;

import com.huang.entity.dto.LoginAdmin;
import com.huang.entity.pojo.SeniorAdmin;
import com.huang.exception.AccountNotExistException;
import com.huang.exception.PasswordErrorException;
import com.huang.mapper.SeniorAdminMapper;
import com.huang.properties.AdminJwtProperty;
import com.huang.service.EmployeeService;
import com.huang.service.SeniorAdminService;
import com.huang.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SeniorAdminServiceImpl implements SeniorAdminService {
    @Autowired
    private AdminJwtProperty saProperty;
    @Autowired
    private SeniorAdminMapper saMapper;
    @Autowired
    private EmployeeService employeeService;
    /**
     * 管理端登录，管理端三张表的密码未加密
     */
    @Override
    public String login(LoginAdmin loginAdmin) {
        // 获取登录的角色
        Byte role = loginAdmin.getRole();
        String token = "";
        switch (role) {
            case 1 -> token = saLogin(loginAdmin);
            case 2, 3 -> token = employeeService.Login(loginAdmin);
        }
        return token;
    }

    /**
     * 新增高管
     */
    @Override
    public void add(SeniorAdmin sa) {
        sa.setRole(Byte.valueOf("1"));  // 固定值
        saMapper.add(sa);
    }

    /**
     * 查询全部
     */
    @Override
    public List<SeniorAdmin> list() {
        return saMapper.list();
    }

    /**
     * 删除一个
     */
    @Override
    public void delete(Integer id) {
        saMapper.deleteById(id);
    }

    /**
     * 高级管理员登录
     */
    private String saLogin(LoginAdmin sa) {
        String account = sa.getAccount();
        SeniorAdmin admin = saMapper.getByAccount(account);
        if(admin == null) {  // 数据库中不存在该账号
            throw new AccountNotExistException("账户名错误");
        }
        // 账号存在,进行密码比对
        if(sa.getPassword().equals(admin.getPassword())) {
            // 比对成功，生成token,并返回
            Map<String, Object> claims = new HashMap<>();
            // 把id和角色放入token负载中
            claims.put("id", admin.getId());
            claims.put("role", sa.getRole());
            return JwtUtil.createJWT(saProperty.getSecretKey(), saProperty.getTtl(), claims);
        }else {
            throw new PasswordErrorException("密码错误");
        }
    }
    /**
     * 员工登录， 包括影厅管理员和普通员工
     * 参数： LoginAdmin mh   =  movieHall,登录的员工
     */
    private String mhAdminLogin(LoginAdmin mh) {
        String account = mh.getAccount();
        SeniorAdmin admin = saMapper.getByAccount(account);
        if(admin == null) {  // 数据库中不存在该账号
            throw new AccountNotExistException("账户名错误");
        }
        // 账号存在,进行密码比对
        if(mh.getPassword().equals(admin.getPassword())) {
            // 比对成功，生成token,并返回
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", admin.getId());
            return JwtUtil.createJWT(saProperty.getSecretKey(), saProperty.getTtl(), claims);
        }else {
            throw new PasswordErrorException("密码错误");
        }
    }
}
