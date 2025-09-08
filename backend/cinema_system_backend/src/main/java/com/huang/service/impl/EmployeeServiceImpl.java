package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.*;
import com.huang.entity.pojo.Employee;
import com.huang.entity.pojo.MovieHall;
import com.huang.entity.result.PageResult;
import com.huang.entity.vo.EmployeeVo;
import com.huang.exception.AccountNotExistException;
import com.huang.exception.CustomException;
import com.huang.exception.FileUploadException;
import com.huang.exception.PasswordErrorException;
import com.huang.mapper.EmployeeMapper;
import com.huang.mapper.MovieHallMapper;
import com.huang.mapper.SeniorAdminMapper;
import com.huang.properties.AdminJwtProperty;
import com.huang.service.EmployeeService;
import com.huang.utils.AliYunOssUtil;
import com.huang.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private MovieHallMapper mhMapper;
    @Autowired
    private SeniorAdminMapper saMapper;
    @Autowired
    private AdminJwtProperty saProperty; // 管理端公用同一个jwt密钥

    /**
     * 登录逻辑
     */
    @Override
    public String Login(LoginAdmin emp) {
        return empLogin(emp);
    }

    /**
     * 条件分页查询
     */
    @Override
    public PageResult<List<EmployeeVo>> list(EmpQueryDto dto) {
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        // 条件查询
        List<EmployeeVo> employees = employeeMapper.queryByCondition(dto);
        PageInfo<EmployeeVo> pageInfo = new PageInfo<>(employees);
        PageResult<List<EmployeeVo>> pr = new PageResult<>();
        pr.setTotal(pageInfo.getTotal());
        pr.setData(pageInfo.getList());
        return pr;
    }

    /**
     * 删除一条记录
     * 如果是普通员工，直接删除
     * 如果是管理员，删除影厅表中关联的管理员信息，暂停该管理员所处影厅的营业状态后，才能删除
     */
    @Override
    @Transactional
    public void deleteEmpById(Integer id) {
        // 查询该员工的角色和所属影厅
        Employee emp = employeeMapper.getById(id);
        Byte role = emp.getRole();
        Integer movieHall = emp.getMovieHall();
        if(role == 2) {
            mhMapper.updateAdminIdAndName(new ModifyAdminDto(null, movieHall, null));
            mhMapper.closeById(movieHall);  // 直接将该影厅的状态置为0（暂停营业）
        }
        // 如果上面执行成功，则直接将该员工删除
        employeeMapper.deleteById(id);
    }

    /**
     * 将当前id对应的员工设置为对应影厅的管理员
     * 多表操作
     */
    @Override
    @Transactional
    public void modifyRole(ModifyAdminDto dto) {
        // 更新movie_hall表
        // 查询当前影厅是否存在管理员
        Integer adminId = mhMapper.getAdminId(dto.getMovieHall());
        if(adminId != null) {
            // 查询到管理员数据，说明当前该影厅存在管理员，将当前管理员的角色设置为3
            employeeMapper.modifyRoleById(adminId);
        }
        // 修改影厅管理员数据
        mhMapper.updateAdminIdAndName(dto);
        // 更新员工表信息
        Integer employeeId = dto.getId();
        employeeMapper.updateRoleById(employeeId);
    }

    /**
     * 上传头像
     */
    @Override
    public String uploadAvatar(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.avatar_pic_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 修改个人信息
     * 高管和员工通用
     */
    @Override
    public void updateUserInfo(UpdateAdminInfoDto dto) {
        // 判断是什么角色
        Byte role = dto.getRole();
        if(role == 1) {
            // 高管
            saMapper.updateAvatarAndPhone(dto);
        }else {
            // 员工
            employeeMapper.updateAvatarAndPhone(dto);
        }
    }

    /**
     * 根据id获取用户名
     */

    @Override
    public String getNameById(Integer id) {
        return employeeMapper.getById(id).getName();
    }

    /**
     * 更新员工基本信息
     */
    @Override
    public void updateEmpBaseInfo(Employee emp) {
        employeeMapper.updateBaseInfo(emp);
    }

    /**
     * 切换员工请假状态
     * 一个影厅的最后一个正常员工不能请假
     */
    @Override
    public void toggleStatus(Integer id) {
        Employee emp = employeeMapper.getById(id);
        Byte status = 0;
        if(emp.getStatus() == 0) {
            // 销假
            status = Byte.valueOf("1");
        }else {
            // 请假
            // 获取员工所属影厅
            Integer movieHall = emp.getMovieHall();
            // 获取该影厅当前正常的员工数量
            Integer count =  employeeMapper.getNormalEmpCountById(movieHall);
            if(count <= 1) {
                throw new CustomException("该影厅当前只存在一名员工，请假失败");
            }
        }
        employeeMapper.updateStatusById(id, status);
    }

    /**
     * 新增员工
     * 需要处理角色冲突的情况，因为一个影厅只能同时存在一个管理员
     */
    @Override
    @Transactional
    public void add(AddEmployeeDto dto) {
        String address = dto.getMovieHall();  // 前端传递的影厅是地址，而不是id,数据库中已经设置了地址的unique
        MovieHall mh = mhMapper.getByAddress(address);
        if(mh == null) {
            return;
        }
        if (dto.getRole() == 2) {
            // 判断该影厅是否有管理员
            Integer count = employeeMapper.countAdminByMhId(mh.getId());
            if(count > 0) {
                throw new CustomException("该影厅当前已经存在管理员，无法重复添加，请更换角色后重试");
            }
        }
        // 直接添加到员工表
        Employee emp = new Employee();
        emp.setJobNumber(dto.getJobNumber());
        emp.setName(dto.getName());
        emp.setPassword(dto.getPassword());
        emp.setGender(dto.getGender());
        emp.setMovieHall(mh.getId());  // 注意，员工表中不是添加地址，而是id
        emp.setPhone(dto.getPhone());
        emp.setAge(dto.getAge());
        emp.setRole(dto.getRole());
        emp.setEmail(dto.getEmail());
        emp.setStatus(Byte.valueOf("1"));  // 状态默认正常
        employeeMapper.add(emp);
        // 如果添加的是管理员，还需要关联影厅表
        if(dto.getRole() == 2) {
            Integer id = emp.getId();  // 获得自增主键
            String name = dto.getName();  // 获取冗余字段
            mhMapper.updateAdminIdAndName(new ModifyAdminDto(id, mh.getId() ,name));
        }
    }

    /**
     * 员工登录， 包括影厅管理员和普通员工
     * 参数： LoginAdmin loginEmp   =  movieHall,登录的员工
     */
    private String empLogin(LoginAdmin loginEmp) {
        Employee emp = employeeMapper.getEmpByJobNumber(loginEmp);
        if(emp == null) {
            throw new AccountNotExistException("账户名错误");
        }
        if(loginEmp.getPassword().equals(emp.getPassword())) {
            // 比对成功，生成token,并返回
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", emp.getId());
            claims.put("role", emp.getRole());
            return JwtUtil.createJWT(saProperty.getSecretKey(), saProperty.getTtl(), claims);
        }else {
            throw new PasswordErrorException("密码错误");
        }
    }

    /**
     * 文件上传到阿里云
     * @param file   文件
     * @param prefix 路径前缀（文件夹）
     */
    private String uploadToAliYunOss(MultipartFile file, String prefix) throws Exception {
        if (file == null) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        String filename = file.getOriginalFilename();
        String newFilename;
        if (filename == null) {
            newFilename = UUID.randomUUID().toString();
        } else {
            int lastIndex = filename.lastIndexOf(".");
            String suffix = filename.substring(lastIndex);
            if (".mp4".equals(suffix)) {
                // 上传的是视频
                newFilename = prefix + OssBucketConstants.video_path + UUID.randomUUID() + suffix;
            } else {
                // 上传的不是视频
                newFilename = prefix + UUID.randomUUID().toString() + suffix;
            }
        }
        String url = AliYunOssUtil.uploadFile(newFilename, file.getInputStream());
        return url;
    }
}
