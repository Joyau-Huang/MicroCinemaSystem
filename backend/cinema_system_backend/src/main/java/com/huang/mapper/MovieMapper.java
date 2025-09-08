package com.huang.mapper;

import com.github.pagehelper.Page;
import com.huang.entity.dto.MovieParamsDto;
import com.huang.entity.dto.UserMovieFilterDto;
import com.huang.entity.pojo.*;
import com.huang.entity.vo.UserMovieVo;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface MovieMapper {
    @Select("select * from movie")
     Page<Movie> list();

    @Select("select * from movie_type")
    List<MovieType> getTypeList();

    @Select("select * from movie_region")
    List<MovieRegion> getRegionList();

    @Select("select * from partner")
    List<Partner> getPartnerList();

    @Insert("insert into movie values(null,#{name}, #{description},#{director}, #{actor}, #{typeId}, #{star},#{regionId},#{releaseTime}, #{pic},#{preview}, #{score}, #{partner},#{type}, #{region},#{partnerId}, #{count})")
    void add(Movie movie);


    /**
     * 根据地区id获取对应的真实值
     */
    @Select("select region from movie_region where id = #{regionId}")
    String getRegionByRegionId(Integer regionId);

    /**
     * 根据类型id获取类型真实值
     */
    @Select("select type from movie_type where id = #{typeId}")
    String getTypeByTypeId(Integer typeId);

    /**
     * 根据电影id查询一部电影
     */
    @Select("select * from movie where id = #{id}")
    Movie getMovieById(Integer id);

    /**
     * 根据id修改电影信息
     * id也封装在movie对象中
     */
    void update(Movie movie);

    /**
     * 根据合作方id返回真实信息
     */
    @Select("select name from partner where id = #{partnerId}")
    String getPartnerByPid(Integer partnerId);


    /**
     * 电影数据多条件查询
     */
    // todo: 模糊查询还没测试
    List<Movie> selectByCondition(MovieParamsDto dto);

    /**
     * 查询所有电影信息，不带条件，不分页
     */
    @Select("select * from movie")
    List<Movie> getAllMovie();

    /**
     * 根据id删除电影
     */
    @Delete("delete from movie where id = #{id}")
    void deleteById(Integer id);

    /**
     * 批量删除电影数据
     */
    void batchDelete(Integer[] ids);

    /**
     * 批量添加电影数据
     */
    void batchAddMovie(List<Movie> movies);

    /**
     * 批量查询数据
     * @param ids id数组
     * @return 电影数据列表
     */
    List<Movie> getMovieListByIds(Integer[] ids);

    /**
     * 用户端电影数据分页查询
     */
    @Select("select id, pic,name, score, director, actor from movie limit #{startIndex}, #{pageSize}")
    List<UserMovieVo> selectMovieByLimit(Integer startIndex, Integer pageSize);

    /**
     * 添加一条影评
     */
    @Insert("insert into film_review values(null, #{comment}, #{userId}, #{userName}, #{userAvatar}, #{foreignId}, #{target}, #{targetName}, #{targetAvatar}, #{pid}, #{createTime})")
    void insertComment(MovieComment comment);

    /**
     * 获取某部电影的所有评论
     * 按照评论发表时间降序排列
     */
    @Select("select * from film_review where foreign_id = #{movieId} order by create_time desc")
    List<MovieComment> getAllMovieComment(Integer movieId);

    /**
     * 条件 + 分页查询 ， 按照count降序排列
     */
    List<UserMovieVo> selectByFilterAndOrderByCount(UserMovieFilterDto dto);

    /**
     * 条件 + 分页查询 ， 按照year降序排列
     */
    List<UserMovieVo> selectByFilterAndOrderByYear(UserMovieFilterDto dto);

    /**
     * 条件 + 分页查询 ， 按照score降序排列
     */
    List<UserMovieVo> selectByFilterAndOrderByScore(UserMovieFilterDto dto);

    /**
     * 更新count信息
     */
    @Update("update movie set count = #{count} where id = #{movieId}")
    void updateCountById(@Param("count") Integer count, @Param("movieId") Integer movieId);

    /**
     * 关键词匹配，这个关键词可能是 类型， 地区，电影人，电影名
     */
    List<UserMovieVo> selectByWord(String word);

    /**
     * 删除该电影id所对应的全部影评
     */
    @Delete("delete from film_review where foreign_id = #{id}")
    void deleteMovieReviewByMovieId(Integer id);

    /**
     * 获取一个用户对某部电影的评分数据
     */
    @Select("select rate from user_movierate where userId = #{userId} and movieId = #{movieId}")
    BigDecimal getUserRate(@Param("userId") Integer userId,@Param("movieId") Integer movieId);

    /**
     * 添加一条电影评分
     */
    @Insert("insert into user_movierate values(null, #{userId}, #{movieId}, #{rate})")
    void addRate(@Param("userId") Integer userId, @Param("movieId") Integer movieId, @Param("rate") BigDecimal rate);

    /**
     * 获取某部电影的平均分
     */
    @Select("select avg(rate) from user_movierate where movieId = #{movieId}")
    BigDecimal getAvgRateByMovieId(Integer movieId);

    /**
     * 更新某个用户对某部电影的评分
     */
    @Update("update user_movierate set rate = #{rate} where userId = #{userId} and movieId = #{movieId}")
    void updateRate(@Param("userId") Integer userId, @Param("movieId") Integer movieId, @Param("rate") BigDecimal rate);

    /**
     * 更新电影表中，评分冗余字段
     */
    @Update("update movie set star = #{avg} where id = #{movieId}")
    void updateMovieAvgRate(@Param("movieId") Integer movieId, @Param("avg") BigDecimal avg);

    /**
     * 获取演员数据
     */
    @Select("select * from movie_actor")
    List<MovieActor> getActorList();

    /**
     * 删除一个演员推荐
     */
    @Delete("delete from movie_actor where id = #{id}")
    void deleteActorById(Integer id);

    /**
     * 新增演员
     */
    @Insert("insert into movie_actor values (null, #{name})")
    void addActor(String name);
}
