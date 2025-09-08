package com.huang.mapper;

import com.huang.entity.dto.AddCinemaDto;
import com.huang.entity.dto.CinemaParamsDto;
import com.huang.entity.pojo.Cinema;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface CinemaMapper {

    /**
     * 查询所有影厅数据
     */
    @Select("select * from movie_hall")
    List<Cinema> list();

    /**
     * 条件查询
     */
    List<Cinema> selectByCondition(CinemaParamsDto dto);

    /**
     * 新增影厅
     */
    @Insert("insert into movie_hall values(null, #{address},#{latitude},#{longitude},#{city},#{pic},#{status},#{boxNumber},#{createTime}, #{rent},null, null)")
    void add(Cinema c);

    /**
     * 修改影厅状态
     */
    @Update("update movie_hall set status = #{status}, create_time = #{createTime} where id = #{id}")
    void updateStatusById(@Param("id") Integer id, @Param("status") Integer status, @Param("createTime")LocalDateTime createTime);

    /**
     * 根据id查询
     */
    @Select("select * from movie_hall where id = #{id}")
    Cinema getById(Integer id);

    /**
     * 修改数据
     * 全量修改（status,createTime在此处不会被修改，因为前端没有传递这两个数据）
     */
    @Update("update movie_hall set address = #{address}, latitude = #{latitude}, longitude = #{longitude}, city = #{city}, pic = #{pic}, box_number = #{boxNumber}, rent = #{rent} where id = #{id}")
    void update(AddCinemaDto dto);

    /**
     * 根据id删除
     */
    @Delete("delete from movie_hall where id = #{id}")
    void deleteById(Integer id);
}
