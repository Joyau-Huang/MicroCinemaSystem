package com.huang.mapper;

import com.huang.entity.pojo.Email;
import com.huang.entity.vo.UserMessageVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface MessageMapper {
    @Select("select id, create_time, title from email where toId = #{id} and removed = 1")
    List<UserMessageVo> selectAll(Integer id);

    @Select("select * from email where id = #{id}")
    Email selectById(Integer id);

    @Update("update email set removed = 0 where id = #{id}")
    void updateRemovedById(Integer id);
}
