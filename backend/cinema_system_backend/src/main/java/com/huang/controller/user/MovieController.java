package com.huang.controller.user;

import com.huang.entity.dto.UserMovieFilterDto;
import com.huang.entity.pojo.*;
import com.huang.entity.result.Result;
import com.huang.entity.vo.UserMovieVo;
import com.huang.mapper.OrdersMapper;
import com.huang.service.MovieService;
import com.huang.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/user/movie")
public class MovieController {
    @Autowired
    private MovieService movieService;
    @Autowired
    private SettingService settingService;
    @Autowired
    private OrdersMapper ordersMapper;

    /**
     * 电影数据分页查询，该接口已弃用，改为条件 + 分页 + 排序
     */
    @GetMapping("/limit")
    public Result<List<UserMovieVo>> listByLimit(@RequestParam Integer startIndex, @RequestParam Integer pageSize) {
        List<UserMovieVo> list =  movieService.selectMovieByLimit(startIndex, pageSize);
        return Result.success(list);
    }

    /**
     * 条件 + 分页 + 排序
     */
    @PostMapping("/limitByFilter")
    public Result<List<UserMovieVo>> listByLimitAndFilter(@RequestBody UserMovieFilterDto dto) {
        List<UserMovieVo> list = movieService.selectMovieByFilter(dto);
        return Result.success(list);
    }

    /**
     * 关键词匹配
     */
    @GetMapping("/searchByWord")
    public Result<List<UserMovieVo>> listBySearchWord(@RequestParam String word) {
        List<UserMovieVo> list = movieService.queryByWord(word);
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Movie> getMovieById(@PathVariable Integer id) {
        Movie movie = movieService.getMovieById(id);
        return Result.success(movie);
    }
    @PostMapping("/addComment")
    public Result addComment(@RequestBody MovieComment comment) {
        movieService.addComment(comment);
        return Result.accomplish();
    }
    @GetMapping("/commentList")
    public Result<List<MovieComment>> getCommentList(@RequestParam Integer movieId) {
        List<MovieComment> list =  movieService.getAllComment(movieId);
        return Result.success(list);
    }

    /**
     * 获取全部违禁词
     */
    @GetMapping("/keywordList")
    public Result<List<SensitiveWord>> listKeyword(){
        List<SensitiveWord> list = settingService.getAllSensitiveWord();
        return Result.success(list);
    }
    /**
     * 查询某个用户是否观看过某部电影，返回观看次数
     */
    @GetMapping("/haveSeen")
    public Result<Integer> checkUserLookThisMovie(@RequestParam Integer userId, @RequestParam Integer movieId){
        return Result.success(ordersMapper.getLookMovieCount(userId, movieId));
    }
    /**
     * 获取一个用户对某部电影的评分数据
     */
    @GetMapping("/rateByMovieId")
    public Result<BigDecimal> getUserRateByMovieId(@RequestParam Integer userId, @RequestParam Integer movieId){
        BigDecimal rate = movieService.getUserRateByMovieId(userId, movieId);
        return Result.success(rate);
    }
    /**
     *为某部电影添加评分
     */
    @GetMapping("/addRate")
    public Result userAddMovieRate(@RequestParam Integer userId, @RequestParam Integer movieId, @RequestParam BigDecimal rate) {
        movieService.addMovieRate(userId, movieId, rate);
        return Result.accomplish();
    }

    /**
     * 获取全部电影的类型
     */
    @GetMapping("/typeList")
    public Result<List<MovieType>> typeList() {
        List<MovieType> data = movieService.getAllTypeData();
        return Result.success(data);
    }

    /**
     * 获取全部电影地区数据
     */
    @GetMapping("/regionList")
    public Result<List<MovieRegion>> regionList() {
        List<MovieRegion> regions = movieService.getAllRegionData();
        return Result.success(regions);
    }

    /**
     * 获取全部演员推荐
     */
    @GetMapping("/actorList")
    public Result<List<MovieActor>> actorList() {
        List<MovieActor> actors = movieService.getAllActorData();
        return Result.success(actors);
    }
}
