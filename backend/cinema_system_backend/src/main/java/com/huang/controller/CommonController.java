package com.huang.controller;

import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.generator.RandomGenerator;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.RandomUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.huang.constant.*;
import com.huang.entity.pojo.Email;
import com.huang.entity.pojo.Employee;
import com.huang.entity.pojo.SeniorAdmin;
import com.huang.entity.pojo.User;
import com.huang.entity.result.Result;
import com.huang.entity.vo.TokenPayload;
import com.huang.exception.*;
import com.huang.mapper.EmployeeMapper;
import com.huang.mapper.SeniorAdminMapper;
import com.huang.mapper.UserMapper;
import com.huang.utils.AliYunOssUtil;
import com.huang.utils.AliYunSmsUtil;
import com.huang.utils.BaseContextUtil;
import com.huang.utils.RegexUtil;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static com.huang.constant.ErrorMessage.emailFormatError;
import static com.huang.constant.ErrorMessage.sendEmailFailError;
import static com.huang.constant.RedisKeyConstants.phoneVerificationTtl;
import static com.huang.constant.SessionKeyConstants.shapeCodeSessionKey;

/**
 * 公共的接口
 * 邮件服务，文件上传，图形验证码，短信服务等
 */
@RestController
@RequestMapping("/common")
@Slf4j
public class CommonController {
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private JavaMailSender sender;
    /**
     * 邮件发送
     * 该接口不经过拦截器，即拿不到token中的负载
     */
    @PostMapping("/email")
    public Result handleSendEmail(@RequestBody Email emailObj) {
        try {
            sendEmail(emailObj);
        } catch (MessagingException e) {
            // 捕获到异常就抛出一个业务异常，方便向前端返回错误提示
            throw new SendEmailFailException(sendEmailFailError);
        }
        return Result.accomplish();
    }
    /**
     * 封装发送邮件的方法
     * 邮件可以渲染标签，但是不可以带附件
     */
    private  void sendEmail(Email emailObj) throws MessagingException {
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
        // 这里发件人写死了，后期需要修改
        String from = "3543520679@qq.com";
        helper.setFrom(from);
        // 发送
        sender.send(mail);
    }

    /**
     * 生成图形验证码
     */
    @GetMapping("/getShapeVerification")
    public void shapeVerificationGenerator(HttpServletResponse resp, HttpSession session) throws IOException {
        // 生成的验证码是四位随机数字
        RandomGenerator r = new RandomGenerator("0123456789", 4);
        // 创建干扰线类型的图形验证码
        LineCaptcha lc = new LineCaptcha(200, 60);
        // 给验证码设置生成的随机数
        lc.setGenerator(r);
        // 获取验证码中的值
        String value = lc.getCode();
        // 将值存储到一个Session中，以便后续验证
        session.setAttribute(shapeCodeSessionKey, value);
        // 将生成的验证码写入到输出流
        resp.setContentType("image/png");
        ServletOutputStream os = resp.getOutputStream();
        lc.write(os);
        os.close();
    }
    /**
     * 发送短信验证码
     * 必须携带手机号和一个图形验证码字符串
     */
    @GetMapping("/phoneCheckCode")
    public Result sendPhoneVerification(String phone, String captcha,HttpSession session) {
        // 校验图形验证码
        String shapeCode = (String) session.getAttribute(shapeCodeSessionKey);
        if(!captcha.equals(shapeCode)) {
            throw new VerificationFailException(ErrorMessage.verificationNotMatch);
        }
        // 清除数据
        session.removeAttribute(shapeCodeSessionKey);
        String code = RandomUtil.randomNumbers(6); // 生成6位随机验证码
        String key = RedisKeyConstants.phoneVerification + phone;
        // 放入redis,设置过期时间
        redisTemplate.opsForValue().set(key, code, phoneVerificationTtl, TimeUnit.MINUTES);
        AliYunSmsUtil.sendVerificationCode(phone, code);
        return Result.accomplish();
    }
    /**
     * 发送短信验证码，无需校验，直接发送
     * 号码需要先在阿里云中配置，因为没有企业认证
     */
    @GetMapping("/sendPhoneCheckCode")
    public Result sendPhoneCheckCode(String phone) {
        String checkCode = RandomUtil.randomNumbers(6);
        String key = RedisKeyConstants.updatePwdVerification + phone;
        redisTemplate.opsForValue().set(key, checkCode, RedisKeyConstants.updatePwdVerificationTtl, TimeUnit.MINUTES);
        AliYunSmsUtil.sendVerificationCode(phone, checkCode);
        return Result.accomplish();
    }

    /**
     * 根据token解析角色和id,返回相关的用户基本信息，由于两个端拦截器不同，故此方法供管理端使用
     */
    @GetMapping("/getBaseInfoByToken")
    public Result<Object> getBaseInfo() {
        TokenPayload payload = BaseContextUtil.getData();
        if(payload == null) {
            throw new AuthNotVerificationException(ErrorMessage.anthNotVerification);
        }
        Byte role = payload.getRole();
        Object info = "";
        switch (role) {
            // case 0 -> info = getUserInfoById(payload.getId());   用户单独一个接口
            case 1 -> info = getSaInfoById(payload.getId());
            case 2, 3 -> info = getEmpById(payload.getId());
        }
        return Result.success(info);
    }

    // 获取用户基本信息
    @Autowired
    private UserMapper userMapper;
    private User getUserInfoById(Integer id) {
        return userMapper.getById(id);
    }
    /**
     * 根据token解析角色和id,供用户端使用
     */
    @GetMapping("/getBaseUserInfoByToken")
    public Result<User> getBaseUserInfoByToken() {
        TokenPayload payload = BaseContextUtil.getData();
        if(payload == null) {
            throw new AuthNotVerificationException(ErrorMessage.anthNotVerification);
        }
        Integer id = payload.getId();
        User user = userMapper.getById(id);
        return Result.success(user);
    }

    // 获取高级管理员基本信息
    @Autowired
    private SeniorAdminMapper saMapper;
    public SeniorAdmin getSaInfoById(Integer id) {
        return saMapper.getById(id);
    }
    // 获取员工基本信息 影厅管理员 + 员工
    @Autowired
    private EmployeeMapper empMapper;
    public Employee getEmpById(Integer id){
        return empMapper.getById(id);
    }

    /**
     * 单文件上传
     * 上传到根目录
     */
    @PostMapping("/fileUpload")
    // 经过测试，发现形参必须加上@RequestParam注解,前端的文件名需要与后端的参数名一致
    public Result<String> upload(@RequestParam MultipartFile file) throws Exception {
        // if(file == null){
        //     return Result.fail("上传失败");
        // }
        // String filename = file.getOriginalFilename();
        // String newFilename;
        // if (filename == null) {
        //     newFilename = UUID.randomUUID().toString();
        // } else {
        //     int lastIndex = filename.lastIndexOf(".");
        //     String suffix = filename.substring(lastIndex);
        //     newFilename = UUID.randomUUID().toString() + suffix;
        // }
        // String url = AliYunOssUtil.uploadFile(newFilename, file.getInputStream());
        String url = uploadToAliYunOss(file, "");
        return Result.success(url);
    }

    /**
     * 文件上传到阿里云的emailPic文件夹
     */
    @PostMapping("/uploadToEmailPic")
    public Result<String> uploadToEmailPic(@RequestParam MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.email_pic_path;
        String url = uploadToAliYunOss(file, prefix);
        return Result.success(url);
    }
    /**
     * 文件上传到阿里云
     * @param file 文件
     * @param prefix 路径前缀（文件夹）
     */
    private String uploadToAliYunOss(MultipartFile file, String prefix) throws Exception {
        if(file == null){
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        String filename = file.getOriginalFilename();
        String newFilename;
        if (filename == null) {
            newFilename = UUID.randomUUID().toString();
        } else {
            int lastIndex = filename.lastIndexOf(".");
            String suffix = filename.substring(lastIndex);
            if(".mp4".equals(suffix)){
                // 上传的是视频
                newFilename = prefix + OssBucketConstants.video_path + UUID.randomUUID() + suffix;
            }else {
                // 上传的不是视频
                newFilename = prefix + UUID.randomUUID().toString() + suffix;
            }
        }
        String url = AliYunOssUtil.uploadFile(newFilename, file.getInputStream());
        return url;
    }


    /**
     * 测试接口，根据ip获取地址信息
     * 用于测试内网穿透
     * 无参数
     */
    @GetMapping("ip_addr")
    public Object getAddrByIp(HttpServletRequest req){
        String ip = req.getRemoteHost();  // 获取ip地址,当前为本地测试，无法获取公网ip
        log.warn("获取到ip -> {}", ip);
        String ip_addr = "117.163.213.74";  // 测试获取这个ip所在的位置
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.map.baidu.com/location/ip?ip="+ ip_addr + "&coor=bd09ll&ak=jNReSHuCdZoWV75TC8kRJRokvN2rxhDc";
        Map result = restTemplate.getForObject(url, Map.class);
        return result;
    }

    /**
     * 地理逆编码，根据经纬度获取位置信息
     * 可能有偏差，因为坐标系没有转化
     */
    @GetMapping("/baiduService/getAddress")
    public Result<String> getAddressByLatLng(@RequestParam String longitude, @RequestParam String latitude) {
        log.warn("获取位置信息 -> 经度{}， 纬度{}", longitude, latitude);
        // 向百度发送请求
        // https://api.map.baidu.com/reverse_geocoding/v3/?ak=jNReSHuCdZoWV75TC8kRJRokvN2rxhDc&output=json&coordtype=wgs84ll&location=39.915,116.404
        String params = latitude + "," + longitude;
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://api.map.baidu.com/reverse_geocoding/v3/?ak="+ BaiDuServiceConstants.ak +"&output=json&coordtype=wgs84ll&location=" + params;
        String result = restTemplate.getForObject(url, String.class);
        ObjectMapper mapper = new ObjectMapper();
        String address = "";
        try {
            Map<String, Object> map = mapper.readValue(result, new TypeReference<Map>() {});
            // Set<Map.Entry<String, Object>> entries = map.entrySet();
            // for (Map.Entry<String, Object> entry : entries) {
            //     System.out.println("k -> " + entry.getKey() + "v -> " + entry.getValue());
            // }
            Map<String, Object> res = (Map<String, Object>) map.get("result");
            address = (String) res.get("formatted_address");
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return Result.success(address);
    }
}
