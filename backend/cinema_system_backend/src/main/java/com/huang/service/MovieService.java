package com.huang.service;

import com.huang.entity.dto.CommonPageDto;
import com.huang.entity.dto.MovieParamsDto;
import com.huang.entity.dto.UserMovieFilterDto;
import com.huang.entity.pojo.*;
import com.huang.entity.result.PageResult;
import com.huang.entity.vo.UserMovieVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.Future;

public interface MovieService {
    PageResult<List<Movie>> list(CommonPageDto dto);

    List<MovieType> getAllTypeData();

    List<MovieRegion> getAllRegionData();

    String uploadPoster(MultipartFile file) throws Exception;
    // 异步上传
    Future<String> uploadPosterAsync(MultipartFile file);

    void addMovie(Movie movie);

    Movie getMovieById(Integer id);

    void updateMovie(Movie movie);

    List<Partner> getAllPartnerData();

    PageResult<List<Movie>> queryByCondition(MovieParamsDto dto);


    void deleteMovieById(Integer id);

    void batchDeleteMovie(Integer[] ids);

    void batchInsertMovie(List<Movie> movies);

    List<UserMovieVo> selectMovieByLimit(Integer startIndex, Integer pageSize);

    void addComment(MovieComment comment);

    List<MovieComment> getAllComment(Integer movieId);

    List<UserMovieVo> selectMovieByFilter(UserMovieFilterDto dto);

    void updateCountById(Integer movieId);

    List<UserMovieVo> queryByWord(String word);

    BigDecimal getUserRateByMovieId(Integer userId, Integer movieId);

    void addMovieRate(Integer userId, Integer movieId, BigDecimal rate);

    List<MovieActor> getAllActorData();

    void deleteActorById(Integer id);

    void addActor(String name);
}
