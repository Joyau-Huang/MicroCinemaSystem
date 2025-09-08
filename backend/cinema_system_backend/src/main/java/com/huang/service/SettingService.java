package com.huang.service;

import com.huang.entity.dto.LbtDto;
import com.huang.entity.pojo.Notice;
import com.huang.entity.pojo.SensitiveWord;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SettingService {
    List<SensitiveWord> getAllSensitiveWord();

    void addKeyword(String words);

    void deleteKeywordById(Integer id);

    void importKeyWord(MultipartFile file);

    String uploadImg(MultipartFile file) throws Exception;

    void saveLbtSettings(List<LbtDto> list);

    List<LbtDto> getAllLbt();

    List<Notice> getAllNotice();

    void addNotice(String content);

    void deleteNoticeById(Integer id);

    void deleteAllKeyWord();

}
