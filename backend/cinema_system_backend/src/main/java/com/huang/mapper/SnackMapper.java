package com.huang.mapper;

import com.huang.entity.pojo.Snack;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SnackMapper {
    /**
     * 查询全部数据
     */
    @Select("select * from snacks")
    List<Snack> getAll();

    /**
     * 修改一条数据
     */
    @Update("update snacks set " +
            "name = #{name}, price = #{price}, status = #{status} , pic = #{pic} ,count = #{count}, category = #{category}, cost = #{cost}" +
            " where id = #{id}")
    void update(Snack snack);

    /**
     * 新增一条数据
     */
    @Insert("insert into snacks values(null,#{name}, #{price}, #{status}, #{pic}, #{count}, #{category}, #{cost})")
    void add(Snack snack);

    /**
     * 删除一条数据
     */
    @Delete("delete from snacks where id = #{id}")
    void delete(Integer id);

    /**
     * 查询所有状态正常的零食
     */
    @Select("select * from snacks where status = 1")
    List<Snack> getAllStatusNormalSnack();

    /**
     * 根据id获取销量
     */
    @Select("select count from snacks where id = #{sid}")
    Integer getCurrentSaleCount(Integer sid);

    /**
     * 根据零食id更新销量
     */
    @Update("update snacks set count = #{currentSaleCount} where id = #{sid}")
    void updateSaleCountById(@Param("sid") Integer sid, @Param("currentSaleCount") Integer currentSaleCount);
}
