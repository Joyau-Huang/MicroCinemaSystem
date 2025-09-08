package com.huang.service;

import com.huang.entity.pojo.MovieHall;
import com.huang.entity.vo.ChinaMapDataVo;
import com.huang.entity.vo.MhAutoCompleteVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface MovieHallService {
    List<MovieHall> list();

    String uploadPic(MultipartFile file) throws Exception;

    List<MovieHall> getListByCity(String city);

    List<ChinaMapDataVo> getCountGroupByProvince();

    List<String> getAllMovieHallAddress();

    List<MhAutoCompleteVo> getAllMovieHallAddress2();

    Integer getAdminIdByMovieHall(Integer movieHall);
}
