package com.huang.mapper;

import com.huang.entity.dto.ModifyAdminDto;
import com.huang.entity.pojo.MovieHall;
import com.huang.entity.vo.MhAutoCompleteVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 注意，movieHallMapper和cinemaMapper操作的是同一张表
 */
@Mapper
public interface MovieHallMapper {
    /**
     * 获取一个城市的所有影厅
     */
    List<MovieHall> selectAllByCity(String city);

    @Select("select * from movie_hall")
    List<MovieHall> getAll();

    /**
     * 更新一个影厅的管理员信息
     */
    @Update("update movie_hall set admin_id = #{id}, admin_name = #{name} where id = #{movieHall}")
    void updateAdminIdAndName(ModifyAdminDto dto);

    /**
     * 查看当前影厅的管理员id
     */
    @Select("select admin_id from movie_hall where id = #{movieHall}")
    Integer getAdminId(Integer movieHall);

    /**
     * 获取一个省份的所有影厅数量
     */
    @Select("select count(*) from movie_hall where address like concat('%', #{province} '%') and status = 1")
    Integer getCountByProvinceName(String province);

    /**
     * 获取全部影厅地址信息
     */
    @Select("select distinct address from movie_hall")
    List<String> getAllMovieHallAddress();

    /**
     * 获取全部影厅地址信息
     * 返回vo
     */
    List<MhAutoCompleteVo> getAllMovieHallAddress2();

    /**
     * 根据地址查询
     */
    @Select("select * from movie_hall where address = #{address}")
    MovieHall getByAddress(String address);

    /**
     * 根据影厅id获取地址信息
     */
    @Select("select address from movie_hall where id = #{hall}")
    String getAddressById(Integer hall);

    /**
     * 关闭某个影厅
     */
    @Update("update movie_hall set status = 0 where id = #{movieHall}")
    void closeById(Integer movieHall);

}
