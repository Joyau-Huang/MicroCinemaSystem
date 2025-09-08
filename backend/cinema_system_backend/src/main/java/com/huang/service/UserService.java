package com.huang.service;

import com.huang.entity.dto.*;
import com.huang.entity.pojo.Email;
import com.huang.entity.pojo.User;
import com.huang.entity.result.PageResult;
import jakarta.mail.MessagingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UserService {
    void register(UserRegisterDto dto);

    PageResult<List<User>> list(CommonPageDto dto);

    String login(UserLoginDto loginDto);

    void updatePasswordByPhone(String phone, String newPassword);

    PageResult<List<User>> conditionQuery(UserParamsDto dto);

    void sendEmail(Email emailObj, MultipartFile attachement) throws MessagingException, IOException;
    String getNameById(Integer id);

    void updateBaseInfo(UpdateUserBaseInfoDto dto);

    void modifyPwd(ModifyPasswordDto dto);

    String uploadAvatar(MultipartFile file) throws Exception;

    void plusViewingById(Integer userId);

    void batchBan(List<Integer> ids);

    void batchRelieve(List<Integer> ids);
}
