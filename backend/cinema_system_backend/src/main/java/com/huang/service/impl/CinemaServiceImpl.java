package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.AddCinemaDto;
import com.huang.entity.dto.CinemaParamsDto;
import com.huang.entity.pojo.Cinema;
import com.huang.exception.FileUploadException;
import com.huang.exception.ParamsException;
import com.huang.mapper.CinemaMapper;
import com.huang.service.CinemaService;
import com.huang.utils.AliYunOssUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.ErrorManager;

@Service
public class CinemaServiceImpl implements CinemaService {
    @Autowired
    private CinemaMapper cinemaMapper;
    /**
     * 查询所有影厅数据
     */
    @Override
    public List<Cinema> getAll() {
        return cinemaMapper.list();
    }

    /**
     * 条件查询
     */
    @Override
    public List<Cinema> queryByCondition(CinemaParamsDto dto) {
        if(dto == null) {
            throw  new ParamsException(ErrorMessage.paramsIll);
        }
        return cinemaMapper.selectByCondition(dto);
    }

    /**
     * 文件上传到oss的movieHall文件夹
     */
    @Override
    public String uploadPic(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.movieHall_pic_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 新增影院
     */
    @Override
    public void addCinema(AddCinemaDto dto) {
        // 字段填充
        Cinema c = new Cinema();
        BeanUtils.copyProperties(dto, c);
        c.setCreateTime(LocalDateTime.now());
        c.setStatus(Byte.valueOf("0"));  // 新增的影厅没有分配管理员，默认不可用
        cinemaMapper.add(c);
    }

    /**
     * 关闭影厅，修改影厅状态
     */
    @Override
    public void modifyStatusById(Integer id, Integer status) {
        LocalDateTime createTime = null;
        if(status != 0) {
            // 表示为1,重新开店，重置开张时间
            createTime = LocalDateTime.now();
        }
        cinemaMapper.updateStatusById(id, status, createTime);
    }

    /**
     * 根据id查询一条数据
     */
    @Override
    public Cinema selectOneById(Integer id) {
        return cinemaMapper.getById(id);
    }

    /**
     * 修改数据
     */
    @Override
    public void updateCinema(AddCinemaDto dto) {
        cinemaMapper.update(dto);
    }

    /**
     * 根据id删除
     */
    @Override
    public void deleteById(Integer id) {
        cinemaMapper.deleteById(id);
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
