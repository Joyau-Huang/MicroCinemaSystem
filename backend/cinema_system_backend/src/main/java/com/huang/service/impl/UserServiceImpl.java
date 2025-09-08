package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.*;
import com.huang.entity.pojo.Email;
import com.huang.entity.pojo.SeniorAdmin;
import com.huang.entity.pojo.User;
import com.huang.entity.result.PageResult;
import com.huang.entity.vo.TokenPayload;
import com.huang.exception.*;
import com.huang.mapper.EmailMapper;
import com.huang.mapper.EmployeeMapper;
import com.huang.mapper.SeniorAdminMapper;
import com.huang.mapper.UserMapper;
import com.huang.properties.UserJwtProperty;
import com.huang.service.UserService;
import com.huang.utils.*;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.huang.constant.ErrorMessage.emailFormatError;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private JavaMailSender sender;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserJwtProperty userJwtProperty;
    @Autowired
    private SeniorAdminMapper saMapper;
    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private EmailMapper emailMapper;
    /**
     * 新用户注册
     */
    @Override
    public void register(UserRegisterDto dto) {
        String nickname = dto.getNickname();
        List<String> nicknameList = userMapper.getAllNickname();
        List<String> results = nicknameList.stream().filter(s -> s.equals(nickname)).toList();
        if(results != null && results.size() > 0) {
            // 表示该昵称在数据库中已经存在
            throw new NicknameConflictException("昵称已经存在");
        }
        // 昵称不存在,加密后保存
        String md5Password = DigestUtils.md5DigestAsHex(dto.getPassword().getBytes());
        dto.setPassword(md5Password);
        userMapper.add(dto);
    }

    /**
     * 查询用户信息，分页查询，不带筛选条件
     */
    @Override
    public PageResult<List<User>> list(CommonPageDto dto) {
        if(dto == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        List<User> list =  userMapper.list();
        // 封装分页数据
        PageInfo<User> pageInfo = new PageInfo<>(list);
        PageResult<List<User>> pr = new PageResult<>();
        pr.setTotal(pageInfo.getTotal());
        pr.setData(pageInfo.getList());
        return pr;
    }


    /**
     * 昵称 + 密码登录，返回token
     */
    @Override
    public String login(UserLoginDto loginDto) {
        // 根据昵称查找用户
        User user = userMapper.getByNickname(loginDto.getNickname());
        if(user == null) {
            throw new AccountNotExistException("该用户不存在");
        }
        if(user.getBan() == 1) {
            throw new CustomException("该账户已被禁用，请切换账号后重试");
        }
        // 校对密码
        String realPassword = DigestUtils.md5DigestAsHex(loginDto.getPassword().getBytes());
        if(realPassword.equals(user.getPassword())) {
            // 比对成功，返回token
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", user.getId());
            return JwtUtil.createJWT(userJwtProperty.getUserSecretKey(), userJwtProperty.getUserTtl(), claims);
        }else {
            throw new PasswordErrorException("密码错误");
        }
    }

    @Override
    public void updatePasswordByPhone(String phone, String newPassword) {
        User userId = userMapper.getByPhone(phone);
        // 构造对象
        User user = new User();
        user.setId(userId.getId());
        // 对密码进行加密
        user.setPassword(DigestUtils.md5DigestAsHex(newPassword.getBytes()));
        userMapper.updatePasswordById(user);
    }

    /**
     * 过滤条件 + 分页查询 + 未ban账号
     */
    @Override
    public PageResult<List<User>> conditionQuery(UserParamsDto dto) {
        if(dto == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        String  timeStamp_str = dto.getRegisterTime(); // 注册日期
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        if((!"".equals(timeStamp_str)) && (dto.getRegisterTime() != null)) {   // 日期传递空串或null值都不进行解析
            // 传递了时间
            long timestamp = Long.parseLong(timeStamp_str);
            Instant instant = Instant.ofEpochMilli(timestamp);
            LocalDate registerTime = LocalDate.ofInstant(instant, ZoneId.systemDefault());
            // 获取注册日期这一条的开始与结束
             startTime = LocalDateTime.of(registerTime, LocalTime.MIN);
             endTime = LocalDateTime.of(registerTime, LocalTime.MAX);
        }else {
            dto.setRegisterTime(null);
        }
        // 封装条件数据
        Map<String, Object> map = new HashMap<>();
        map.put("nickname", dto.getNickname());
        map.put("registerTime", dto.getRegisterTime());
        map.put("email", dto.getEmail());
        map.put("startTime", startTime);
        map.put("endTime", endTime);
        map.put("ban", dto.getBan());
        PageHelper.startPage(dto.getCurrentPage(), dto.getPageSize());
        List<User> users = userMapper.getUserListByCondition(map);
        PageInfo<User> page = new PageInfo<>(users);
        PageResult<List<User>> pr = new PageResult<>();
        pr.setTotal(page.getTotal());
        pr.setData(page.getList());
        return pr;
    }


    /**
     * 封装发送邮件的方法
     * 邮件可以渲染标签，可以带附件
     * 需要注意，附件可以通过邮件发送，但是不会存储到数据库中，所以用户端查询邮件信息无法看到附件内容
     */
    public void sendEmail(Email emailObj, MultipartFile attachement) throws MessagingException, IOException {
        MimeMessage mail = sender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mail, true); // 第二个参数为true，表示可以在邮件中发送附件
        String to = emailObj.getTo();
        // 校验邮箱格式
        Boolean flag = RegexUtil.isMail(to);
        if(!flag) {
            throw new EmailFormatException(emailFormatError);
        }
        helper.setSubject(emailObj.getTitle());
        helper.setText(emailObj.getContent(), true); // 第二个参数为true，表示可以渲染标签
        helper.setTo(to);
        // todo: 这里需要确保，管理端的邮箱地址不能为空，否则from为空，邮件发送失败
        // 设置发件邮箱
        helper.setFrom(emailObj.getFrom());
        // 设置附件
        if(attachement != null) {
            helper.addAttachment(attachement.getOriginalFilename(), attachement);  // 注意必须带上后缀名,否则附件打不开
        }
        // 发送
        sender.send(mail);
        // 向数据库中填充一些数据
        LocalDateTime now = LocalDateTime.now();
        TokenPayload payload = BaseContextUtil.getData();// 发件时间
        Integer id = payload.getId();  // 发件人id
        Byte role = payload.getRole();  // 发件人角色
        Byte removed = Byte.valueOf("1");  // 是否被逻辑删除
        emailObj.setCreateTime(now);
        emailObj.setSender(id);
        emailObj.setRole(role);
        emailObj.setRemoved(removed);
        // 收件人id和角色已经在前端传参是携带了
        emailMapper.add(emailObj);
    }

    /**
     * 根据id获取姓名(昵称)
     */
    @Override
    public String getNameById(Integer id) {
        return userMapper.getById(id).getNickname();
    }

    /**
     * 修改用户基本信息
     */
    @Override
    public synchronized void updateBaseInfo(UpdateUserBaseInfoDto dto) {
        if(dto.getId() == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        String nickname = dto.getNickname();
        User u = userMapper.getById(dto.getId());
        Integer count = userMapper.nickNameIsExist(nickname);
        if(!dto.getNickname().equals(u.getNickname()) &&  count > 0) {  // 昵称与id对不上，表示前端对昵称进行了修改，count>0，表示改昵称已经存在
            throw new NicknameConflictException(ErrorMessage.nicknameConflictException);
        }
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        LocalDate birthday = dto.getBirthday();
        Integer age = null;
        if(birthday != null) {
            // 根据生日计算年龄
            // LocalDateTime birthday = DateUtil.convertMillisToEastEightZone(birthdayStr);
            age = DateUtil.calculateAge(birthday);
        }
        user.setBirthday(birthday);
        user.setAge(age);
        // 更新数据
        userMapper.updateBaseInfo(user);
    }

    /**
     * 用户主动修改密码逻辑
     */
    @Override
    public void modifyPwd(ModifyPasswordDto dto) {
        Integer id = dto.getId();
        if(id == null) {
            throw new ParamsException(ErrorMessage.paramsIll);
        }
        User user = userMapper.getById(id);
        String pwd = user.getPassword();
        if(pwd == null) {
            // 之前没有设置密码，则校验三个参数是否相同
            if(dto.getOriginPwd() != null && dto.getOriginPwd().equals(dto.getNewPwd()) && dto.getNewPwd().equals(dto.getRePwd())) {
                String md5 = DigestUtils.md5DigestAsHex(dto.getOriginPwd().getBytes());
                User u = new User();
                u.setPassword(md5);
                u.setId(id);
                userMapper.updatePasswordById(u);
            }
        }else {
            // 之前设置了密码，判断新密码是否与原密码一致
            if(pwd.equals(DigestUtils.md5DigestAsHex(dto.getNewPwd().getBytes()))) {
                throw new PasswordErrorException(ErrorMessage.pwdNotModifyError);
            }
            // 判断原密码是否与数据库中的匹配修改密码
           if(pwd.equals(DigestUtils.md5DigestAsHex(dto.getOriginPwd().getBytes()))) {
               String md5 = DigestUtils.md5DigestAsHex(dto.getNewPwd().getBytes());
               User u = new User();
               u.setPassword(md5);
               u.setId(id);
               userMapper.updatePasswordById(u);
           }else {
               throw new PasswordErrorException(ErrorMessage.pwdNotMatchError);
           }
        }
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
     * 给当前用户的观影次数自增1
     */
    @Override
    public void plusViewingById(Integer userId) {
        Integer count = userMapper.getViewingValueById(userId);  // 获取原始的观影次数
        if(count == null) {  // 之前没看过，那么在数据库中查出来的数据是null,先将其转化为0
            count = 0;
        }
        count = count + 1;
        userMapper.updateViewingById(count, userId);
    }

    /**
     * 批量禁用用户账号
     */
    @Override
    public void batchBan(List<Integer> ids) {
        Byte ban = 1;
        userMapper.batchUpdateBan(ids, ban);
    }

    /**
     * 批量解禁
     */
    @Override
    public void batchRelieve(List<Integer> ids) {
        Byte ban = 0;
        userMapper.batchUpdateBan(ids, ban);
    }

    /**
     * 文件上传到阿里云
     *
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
