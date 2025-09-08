package com.huang.mapper;

import com.huang.entity.pojo.Box;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BoxMapper {
    @Select("select * from box where movie_hall = #{id}")
    List<Box> getById(Integer id);

    /**
     * 更新
     */
    @Update("update box" +
            " set type = #{type}, capacity = #{capacity}, price = #{price}, pic = #{pic}, name = #{name}, status = #{status}, description = #{description} " +
            " where id = #{id}")
    void update(Box box);

    @Insert("insert into box values(null, #{movieHall}, #{type}, #{capacity}, #{price}, #{pic}, #{name}, #{status}, #{description}, #{number})")
    void add(Box box);

    @Delete("delete from box where id = #{id}")
    void delete(Integer id);

    /**
     * 查询一个影厅的所有正常的包厢
     */
    @Select("select * from box where movie_hall = #{id} and status = 1")
    List<Box> getByIdAndStatus(Integer id);


    /**
     * 给某个包厢的下单次数自增1
     */
    @Update("update box set number = (number + 1) where id = #{boxId}")
    void plusOneNumber(Integer boxId);

    /**
     * 根据id获取详细信息
     */
    @Select("select * from box where id = #{boxId}")
    Box getByBoxId(Integer boxId);
}
