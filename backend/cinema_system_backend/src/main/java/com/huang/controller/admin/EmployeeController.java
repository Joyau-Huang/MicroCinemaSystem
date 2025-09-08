package com.huang.controller.admin;

import com.huang.annotation.AutoLog;
import com.huang.entity.dto.*;
import com.huang.entity.pojo.Employee;
import com.huang.entity.result.PageResult;
import com.huang.entity.result.Result;
import com.huang.entity.vo.EmployeeVo;
import com.huang.enumeration.OperationType;
import com.huang.service.EmployeeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/admin/emp")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    /**
     * 条件 + 分页查询
     */
    @PostMapping("/list")
    public Result<PageResult<List<EmployeeVo>>> list(@RequestBody EmpQueryDto dto) {
        PageResult<List<EmployeeVo>> pr = employeeService.list(dto);
        return Result.success(pr);
    }
    /**
     * 删除一条记录
     */
    @DeleteMapping("/{id}")
    public Result deleteSingle(@PathVariable Integer id) {
        employeeService.deleteEmpById(id);
        return Result.accomplish();
    }
    /**
     * 设为管理员
     */
    @AutoLog(value = OperationType.update, operationModule = "员工模块", description = "更换影厅管理员")
    @PostMapping("/modifyAdmin")
    public Result modifyAdmin(@RequestBody ModifyAdminDto dto){
        employeeService.modifyRole(dto);
        return Result.accomplish();
    }



    /**
     * 上传头像
     */
    @PostMapping("/uploadAvatar")
    public Result<String> uploadAvatar(@RequestParam MultipartFile file){
        String url = null;
        try {
            url = employeeService.uploadAvatar(file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Result.success(url);
    }

    /**
     * 修改个人信息  高管和员工通用
     * 只包含头像和手机号的修改
     */
    @PostMapping("/updateUserInfo")
    public Result updateUserInfo(@RequestBody UpdateAdminInfoDto dto) {
        employeeService.updateUserInfo(dto);
        return Result.accomplish();
    }

    /**
     * 修改员工基本信息，只能由管理员操作
     * 包含姓名，年龄，邮箱，手机号的修改
     */
    @AutoLog(value = OperationType.update, operationModule = "员工模块", description = "修改员工信息")
    @PostMapping("/modifyBaseInfo")
    public Result modifyEmpBaseInfo(@RequestBody ModifyEmpBaseInfoDto dto) {
        Employee emp = new Employee();
        BeanUtils.copyProperties(dto,emp);
        employeeService.updateEmpBaseInfo(emp);
        return Result.accomplish();
    }
    /**
     * 切换员工的请假状态
     */
    @AutoLog(value = OperationType.update, operationModule = "员工模块", description = "为员工请假或销假")
    @GetMapping("/toggleStatus")
    public Result toggleEmpStatus(@RequestParam Integer id) {
        employeeService.toggleStatus(id);
        return Result.accomplish();
    }
    /**
     * 新增
     */
    @PostMapping("/add")
    public Result addNewEmp(@RequestBody AddEmployeeDto dto) {
        employeeService.add(dto);
        return Result.accomplish();
    }

}
