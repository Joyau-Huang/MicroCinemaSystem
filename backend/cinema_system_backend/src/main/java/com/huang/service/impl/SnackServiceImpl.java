package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.pojo.Snack;
import com.huang.exception.FileUploadException;
import com.huang.mapper.SnackMapper;
import com.huang.service.SnackService;
import com.huang.utils.AliYunOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class SnackServiceImpl implements SnackService {
    @Autowired
    private SnackMapper snackMapper;

    /**
     * 查询全部数据
     */
    @Override
    public List<Snack> list() {
        return snackMapper.getAll();
    }

    /**
     * 文件上传到阿里云snack文件夹
     */
    @Override
    public String uploadPic(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.snack_pic_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 修改一条数据
     */
    @Override
    public void update(Snack snack) {
        snackMapper.update(snack);
    }

    /**
     * 新增一条数据
     */
    @Override
    public void add(Snack snack) {
        // 给count添加默认子
        snack.setCount(0);
        snackMapper.add(snack);
    }

    /**
     * 删除一条数据
     */
    @Override
    public void delete(Integer id) {
        snackMapper.delete(id);
    }

    @Override
    public List<Snack> listStatusNormal() {
        return snackMapper.getAllStatusNormalSnack();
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
