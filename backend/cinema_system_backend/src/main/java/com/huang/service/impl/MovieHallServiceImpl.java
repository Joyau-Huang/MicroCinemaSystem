package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.pojo.MovieHall;
import com.huang.entity.vo.ChinaMapDataVo;
import com.huang.entity.vo.MhAutoCompleteVo;
import com.huang.exception.FileUploadException;
import com.huang.mapper.MovieHallMapper;
import com.huang.service.MovieHallService;
import com.huang.utils.AliYunOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class MovieHallServiceImpl implements MovieHallService {
    @Autowired
    private MovieHallMapper mhMapper;

    @Override
    public List<MovieHall> list() {
        return mhMapper.getAll();
    }

    @Override
    public String uploadPic(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.movieHall_pic_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 获取一个城市的所有影厅,过滤暂停营业的
     */
    @Override
    public List<MovieHall> getListByCity(String city) {
        return mhMapper.selectAllByCity(city);
    }

    /**
     * 获取当前各个省的影厅数量，省份信息根据影厅的详细地址来分，且只统计正常营业的影厅
     */
    @Override
    public List<ChinaMapDataVo> getCountGroupByProvince() {
        List<String> provinceData = new ArrayList<>();
        String[] str = {
                "台湾",
                "广东",
                "江苏",
                "山东",
                "浙江",
                "河南",
                "四川",
                "湖北",
                "湖南",
                "河北",
                "福建",
                "上海",
                "北京",
                "安徽",
                "辽宁",
                "陕西",
                "江西",
                "重庆",
                "广西",
                "天津",
                "云南",
                "内蒙古",
                "山西",
                "黑龙江",
                "吉林",
                "贵州",
                "新疆",
                "甘肃",
                "海南",
                "宁夏",
                "青海",
                "西藏",
        };
        Collections.addAll(provinceData, str);
        List<ChinaMapDataVo> list = new ArrayList<>();
        for (String province : provinceData) {
            Integer count = 0;
            ChinaMapDataVo vo = new ChinaMapDataVo();
            vo.setName(province);
            Integer result =  mhMapper.getCountByProvinceName(province);
            if(result != null) {
                count = result;
            }
            vo.setValue(count);
            list.add(vo);
        }
        return list;
    }

    /**
     * 获取全部影厅地址信息
     */
    @Override
    public List<String> getAllMovieHallAddress() {
        return mhMapper.getAllMovieHallAddress();
    }

    /**
     * 返回所有影厅地址信息
     */
    @Override
    public List<MhAutoCompleteVo> getAllMovieHallAddress2() {
        return mhMapper.getAllMovieHallAddress2();
    }

    /**
     * 根据影厅id查询该影厅管理员的id
     */
    @Override
    public Integer getAdminIdByMovieHall(Integer movieHall) {
        return mhMapper.getAdminId(movieHall);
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
