package com.huang.controller.user;

import com.huang.entity.pojo.Box;
import com.huang.entity.pojo.MovieHall;
import com.huang.entity.result.Result;
import com.huang.service.BoxService;
import com.huang.service.MovieHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController(value = "userMovieHall")
@RequestMapping("/user/movieHall")
public class MovieHallController {
    @Autowired
    private BoxService boxService;
    @Autowired
    private MovieHallService mhService;
    @GetMapping("/queryByCity")
    public Result<List<MovieHall>> list(@RequestParam String city) {
        List<MovieHall> list =  mhService.getListByCity(city);
        return Result.success(list);
    }

    /**
     * 获取一个影厅的全部包厢信息
     */
    @GetMapping("/{id}")
    public Result<List<Box>> getById(@PathVariable Integer id) {
        List<Box> list = boxService.getByIdAndStatusNormal(id);
        return Result.success(list);
    }
}
