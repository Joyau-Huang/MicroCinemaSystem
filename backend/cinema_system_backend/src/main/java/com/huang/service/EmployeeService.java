package com.huang.service;

import com.huang.entity.dto.*;
import com.huang.entity.pojo.Employee;
import com.huang.entity.result.PageResult;
import com.huang.entity.vo.EmployeeVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface EmployeeService {
    String Login(LoginAdmin emp);

    PageResult<List<EmployeeVo>> list(EmpQueryDto dto);

    void deleteEmpById(Integer id);

    void modifyRole(ModifyAdminDto dto);

    String uploadAvatar(MultipartFile file) throws Exception;

    void updateUserInfo(UpdateAdminInfoDto dto);
    String getNameById(Integer id);

    void updateEmpBaseInfo(Employee emp);

    void toggleStatus(Integer id);

    void add(AddEmployeeDto dto);
}
