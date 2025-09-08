package com.huang.controller.user;

import cn.hutool.core.util.RandomUtil;
import com.huang.constant.ErrorMessage;
import com.huang.constant.RedisKeyConstants;
import com.huang.entity.dto.*;
import com.huang.entity.pojo.User;
import com.huang.entity.result.Result;
import com.huang.exception.CustomException;
import com.huang.exception.FileUploadException;
import com.huang.exception.VerificationFailException;
import com.huang.mapper.UserMapper;
import com.huang.properties.UserJwtProperty;
import com.huang.service.UserService;
import com.huang.utils.AliYunSmsUtil;
import com.huang.utils.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.PublicKey;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.huang.constant.SessionKeyConstants.shapeCodeSessionKey;

@RestController(value = "userUsers")
@RequestMapping("/user/users")
@Slf4j
public class UserController {
    @Autowired
    private UserJwtProperty userJwtProperty;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 检查昵称在数据库中是否已经存在
     */
    @GetMapping("/checkNickname")
    public Result<String> checkNickname(UserRegisterDto dto, HttpServletResponse resp){
        log.warn("昵称唯一性校验 -> {}", dto.getNickname());
        resp.setContentType("application/json");
        List<String> names = userMapper.getAllNickname();
        String nickname = dto.getNickname();
        for (String name : names) {
            if(nickname.equals(name)) {
                return Result.success("存在");
            }
        }
        return Result.success("不存在");
    }


    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDto dto) {
        dto.setRegisterTime(LocalDateTime.now());
        // 设置默认头像
        dto.setAvatar("https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/csbDefaultAvatar.png");
        userService.register(dto);
        return Result.accomplish();
    }
    /**
     * 用户昵称 + 密码登录
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody UserLoginDto loginDto) {
        String token = userService.login(loginDto);
        return Result.success(token);
    }
    /**
     * 手机号登录
     * 手机号不存在则自动注册
     */
    @PostMapping("/phoneLogin")
    public Result phoneLogin(@RequestBody UserPhoneLoginDto dto) {
        // 手机验证码比对
        String key = RedisKeyConstants.phoneVerification + dto.getPhone();
        String value = redisTemplate.opsForValue().get(key);
        if(!dto.getPhoneCode().equals(value)) {
            throw new VerificationFailException(ErrorMessage.verificationNotMatch);
        }
        // 验证通过，查看该手机号是否已经存在，以此确定是注册还是登录
        User user = userMapper.getByPhone(dto.getPhone());
        // 暂存登录者的id,注意，如果是这次账号的人，这里会记录自增的id，最终会放到token的负载中
        Integer payloadId = null;
        if(user == null) {
            // 注册: 填充手机号 + 随机昵称 + 固定登录密码
            long timeStamp = new Date().getTime();
            // 注意，这里有极小的概率会发生系统随机生成的用户名已经存在的情况，这里不做处理，可在数据库中加唯一约束进行限制
            String nickname = "fantasy" + timeStamp;
            String password = "123456";
            String db_password = DigestUtils.md5DigestAsHex(password.getBytes());
            UserRegisterDto regDto = new UserRegisterDto();
            regDto.setNickname(nickname);
            // 必须保存加密之后的密码，否则会导致登录失败
            regDto.setPassword(db_password);
            regDto.setPhone(dto.getPhone());
            // 设置默认头像
            regDto.setAvatar("https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/avatar/csbDefaultAvatar.png");
            userMapper.add(regDto);  // 直接添加
            payloadId = regDto.getId();
        }else {
            if (user.getBan() == 1) {
                throw new CustomException("该账号已被禁用，请切换账号后重试");
            }
            // 状态正常，登录,返回token
           payloadId = user.getId();
        }
        Map<String,Object> claims = new HashMap<>();
       if(payloadId == null) {
           throw new CustomException("登录失败，请使用其它登录方式");
       }else {
           // 只要拿到了id,登录或注册之后都直接返回token
           claims.put("id", payloadId);
           String token = JwtUtil.createJWT(userJwtProperty.getUserSecretKey(), userJwtProperty.getUserTtl(), claims);
           return Result.success(token);
       }
    }
    /**
     * 使用电话号码修改
     * 修改密码，这里不考虑新密码与旧密码一致的问题，传递的密码只要前端校验通过，就直接修改
     * put请求，数据也在请求体中
     */
    @PutMapping("/updatePasswordByPhone")
    public Result updatePasswordByPhone(@RequestBody UpdatePwdByPhoneDto dto){
        String key = RedisKeyConstants.updatePwdVerification + dto.getPhone();
        String value = redisTemplate.opsForValue().get(key);
        if(!dto.getCheckCode().equals(value)) {
            throw new VerificationFailException(ErrorMessage.verificationNotMatch);
        }
        userService.updatePasswordByPhone(dto.getPhone(), dto.getNewPassword());
        return Result.accomplish();
    }

    /**
     * 修改用户的基本信息,包括昵称
     */
    @PostMapping("/updateBaseInfo")
    public Result updateBaseInfo(@RequestBody UpdateUserBaseInfoDto dto){
        userService.updateBaseInfo(dto);
        return Result.accomplish();
    }

    /**
     * 根据id获取用户的详细信息
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Integer id) {
        User user = userMapper.getById(id);
        return Result.success(user);
    }

    /**
     * 已登录用户主动修改密码
     * 注意，由于前端可以使用手机号进行注册，所以原密码也有可能为空，且用户的密码在注册时进行了md5加密
     */
    @PostMapping("/modifyPwd")
    public Result modifyPwd(@RequestBody ModifyPasswordDto dto) {
        log.warn("修改密码，接收到参数 -> {}", dto);
        userService.modifyPwd(dto);
        return Result.accomplish();
    }


    /**
     * 上传头像到阿里云的avatar文件夹下
     */
    @PostMapping("/uploadAvatar")
    public Result<String> uploadAvatar(MultipartFile file) {
        String url = null;
        try {
            url = userService.uploadAvatar(file);
        }catch (Exception e){
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        return Result.success(url);
    }

}
