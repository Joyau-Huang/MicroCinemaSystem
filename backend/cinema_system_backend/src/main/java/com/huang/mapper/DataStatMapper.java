package com.huang.mapper;

import com.huang.entity.pojo.Movie;
import com.huang.entity.vo.BestPopularHallVo;
import com.huang.entity.vo.BoxOrderTop10Vo;
import com.huang.entity.vo.MovieCountVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface DataStatMapper {
    /**
     * 包厢订单日营业额统计
     */

    Double sumBoxDayTurnoverByMap(Map<String, Object> map);

    Integer countUserByMap(Map<String, Object> map);

    List<MovieCountVo> getMovieRank(@Param("beginTime") LocalDateTime beginTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 查询某一天的包厢下单量
     */
    Integer countBoxOrderNumber(@Param("beginTime") LocalDateTime beginTime, @Param("endTime") LocalDateTime endTime);

    Integer countSnackOrderNumber(@Param("beginTime") LocalDateTime beginTime, @Param("endTime") LocalDateTime endTime);

    Integer countMsOrderNumber(@Param("beginTime") LocalDateTime beginTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 今日新增影厅数量
     */
    @Select("select count(*) from movie_hall where create_time >= #{startTime} and create_time <= #{endTime}")
    Integer selectTodayIncreMovieHall(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 当前可用影厅总数
     */
    @Select("select count(*) from movie_hall where status = 1")
    Integer selectMovieHallCount();

    /**
     * 当前电影总数
     */
    @Select("select count(*) from movie")
    Integer selectMovieCount();

    /**
     * 获取包厢下单top10的用户数据
     */
    List<BoxOrderTop10Vo> getBoxOrderTop10();

    /**
     * 最受欢迎影厅top5
     */
    List<BestPopularHallVo> getBestPopularHallTop5(@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime);
}
