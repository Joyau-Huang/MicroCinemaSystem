package com.huang.mapper;

import com.huang.entity.pojo.UserAppeal;
import com.huang.entity.vo.AppealVo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AppealMapper {
    /**
     * 新增
     */
    @Insert("insert into user_appeal (id, user_id, content, finished, create_time, finished_time, del_flag) " +
            "values(null, #{userId}, #{content}, #{finished}, #{createTime}, #{finishedTime}, #{delFlag})")
    void add(UserAppeal appeal);

    /**
     * 查询某个用户的全部
     */
    @Select("select * from user_appeal where user_id = #{id} and del_flag = 0")
    List<UserAppeal> getByUserId(Integer id);

    /**
     * 逻辑删除
     */
    @Update("update user_appeal set del_flag = 1 where id = #{id}")
    void deleteById(Integer id);

    /**
     * 查询全部
     * 只是未完成的申诉
     */
    @Select("select user_appeal.*, user.avatar, user.nickname from user_appeal inner join user on user_appeal.user_id = user.id where user_appeal.del_flag = 0 and finished = 0")
    List<AppealVo> getAll();

    /**
     * 完成一个申诉
     */
    @Update("update user_appeal set finished = #{finished}, finished_time = #{finishedTime} where id = #{id}")
    void update(UserAppeal appeal);
}
