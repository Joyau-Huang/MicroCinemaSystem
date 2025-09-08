package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.LbtDto;
import com.huang.entity.pojo.Notice;
import com.huang.entity.pojo.SensitiveWord;
import com.huang.exception.CustomException;
import com.huang.exception.FileUploadException;
import com.huang.mapper.SettingMapper;
import com.huang.service.SettingService;
import com.huang.utils.AliYunOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class SettingServiceImpl implements SettingService {
    @Autowired
    private SettingMapper settingMapper;

    /**
     * 查询所有敏感词
     */
    @Override
    public List<SensitiveWord> getAllSensitiveWord() {
        return settingMapper.getAllSensitiveWord();
    }

    /**
     * 新增一个关键词
     */
    @Override
    public void addKeyword(String words) {
        settingMapper.addKeyWord(words);
    }

    /**
     * 删除一个关键词
     */
    @Override
    public void deleteKeywordById(Integer id) {
        settingMapper.deleteKeyWordById(id);
    }

    /**
     * 关键词批量导入
     * 报表的第一行不是内容，它应该对应实体类的属性名称，否则不能被映射，该属性就为空
     * 第二行开始每一行表示一个关键词
     */
    @Override
    public void importKeyWord(MultipartFile file) {
        if(file == null) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        try {
            // 解析excel文件
            ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
            List<SensitiveWord> words = reader.readAll(SensitiveWord.class);
            if(words != null && words.size() > 0) {
                for (SensitiveWord word : words) {
                    settingMapper.addKeyWord(word.getWords());
                }
            }
        }catch(Exception e) {
            e.printStackTrace();
            throw new CustomException(ErrorMessage.dataImportFail);
        }
    }

    /**
     * 上传一张轮播图到logo目录下
     */
    @Override
    public String uploadImg(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.lbt_pic_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 保存前端的轮播图设置
     */
    @Override
    public void saveLbtSettings(List<LbtDto> list) {
        // 先删除轮播图表中的所有数据
        settingMapper.deleteAllLbt();
        // 再将前端传递的数据全部插入
        if(list != null && list.size() > 0) {
            int index = 1;  // 轮播图表的id不自增，这里自己设置
            for (LbtDto dto : list) {
                dto.setId(index++);
                settingMapper.insertLbt(dto);
            }
        }
    }

    /**
     * 返回所有轮播图数据
     */
    @Override
    public List<LbtDto> getAllLbt() {
        return settingMapper.getAllLbt();
    }

    @Override
    public List<Notice> getAllNotice() {
        return settingMapper.getAllNotice();
    }

    @Override
    public void addNotice(String content) {
        settingMapper.addNotice(content);
    }

    @Override
    public void deleteNoticeById(Integer id) {
        settingMapper.deleteNoticeById(id);
    }

    /**
     * 删除所有敏感词
     */
    @Override
    public void deleteAllKeyWord() {
        settingMapper.deleteAllKeyWord();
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
