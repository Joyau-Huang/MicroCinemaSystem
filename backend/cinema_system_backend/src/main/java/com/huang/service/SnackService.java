package com.huang.service;

import com.huang.entity.pojo.Snack;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SnackService {
    List<Snack> list();

    String uploadPic(MultipartFile file)  throws Exception;

    void update(Snack snack);

    void add(Snack snack);

    void delete(Integer id);

    List<Snack> listStatusNormal();

}
