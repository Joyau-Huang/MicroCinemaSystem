package com.huang.service;

import com.huang.entity.dto.AddCinemaDto;
import com.huang.entity.dto.CinemaParamsDto;
import com.huang.entity.pojo.Cinema;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CinemaService {
    List<Cinema> getAll();

    List<Cinema> queryByCondition(CinemaParamsDto dto);

    String uploadPic(MultipartFile file)throws Exception;

    void addCinema(AddCinemaDto dto);

    void modifyStatusById(Integer id, Integer status);

    Cinema selectOneById(Integer id);

    void updateCinema(AddCinemaDto dto);

    void deleteById(Integer id);
}
