package com.huang.controller.admin;

import com.huang.entity.pojo.MovieHall;
import com.huang.entity.result.Result;
import com.huang.entity.vo.MhAutoCompleteVo;
import com.huang.service.MovieHallService;
import com.huang.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController(value = "adminMovieHall")
@RequestMapping("/admin/movieHall")
public class MovieHallController {
    @Autowired
    private MovieHallService mhService;
    @GetMapping
    public Result<List<MovieHall>> list() {
        List<MovieHall> list =  mhService.list();
        return Result.success(list);
    }
    @GetMapping("/queryByCity")
    public Result<List<MovieHall>> list(@RequestParam String city) {
        List<MovieHall> list =  mhService.getListByCity(city);
        return Result.success(list);
    }

    @PostMapping("/uploadPic")
    public Result<String> uploadPic(@RequestParam MultipartFile file) {
        String url = "";
        try{
            url = mhService.uploadPic(file);
        }catch (Exception e){
            throw new RuntimeException(e);
        }
        return Result.success(url);
    }

    /**
     * 获取全部影厅地址信息
     */
    @GetMapping("/addressList")
    public Result<List<String>> getAllMovieHallAddress() {
        List<String> addressList = mhService.getAllMovieHallAddress();
        return Result.success(addressList);
    }
    /**
     * 获取全部影厅地址信息,需要以
     * {
     *     id： id，
     *     value: address
     * }
     * 的格式进行返回
     */
    @GetMapping("/addressList2")
    public Result<List<MhAutoCompleteVo>> getAllMovieHallAddress2() {
        List<MhAutoCompleteVo> list = mhService.getAllMovieHallAddress2();
        return Result.success(list);
    }

    /**
     * 获取一个影厅的管理员的id
     */
    @GetMapping("/getAdminId")
    public Result<Integer> getAdminIdByMovieHallId(@RequestParam Integer movieHall){
        Integer adminId = mhService.getAdminIdByMovieHall(movieHall);
        return Result.success(adminId);
    }
}
