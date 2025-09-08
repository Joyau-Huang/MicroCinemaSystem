package com.huang.mapper;

import com.huang.entity.dto.UserParamsDto;
import com.huang.entity.dto.UserRegisterDto;
import com.huang.entity.pojo.User;
import io.lettuce.core.StrAlgoArgs;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {
    @Select("select * from user")
    List<User> list();

    /**
     * 根据昵称查找用户，昵称字段已经建立索引
     */
    @Select("select * from user where nickname = #{nickname}")
    User getByNickname(String nickname);

    /**
     * 获取user表中的所有昵称nickname
     */
    @Select("select nickname from user")
    List<String> getAllNickname();

    /**
     * 新增用户，传递过来的字段都要填充
     * 返回自增主键
     */
    void add(UserRegisterDto dto);

    /**
     * 根据手机号查找用户,只查询一个id字段
     */
    @Select("select id, ban from user where phone = #{phone}")
    User getByPhone(String phone);

    @Update("update user set password = #{password} where id = #{id}")
    void updatePasswordById(User user);

    /**
     * 根据id查询
     */
    @Select("select * from user where id = #{id}")
    User getById(Integer id);

    /**
     * 根据指定条件，返回匹配的数据
     */
    List<User> getUserListByCondition(Map<String, Object> map);


    /**
     * 判断一个昵称是否已经存在
     */
    @Select("select count(nickname) from user where nickname = #{nickname}")
    Integer nickNameIsExist(String nickname);

    /**
     * 修改基本数据
     */
    void updateBaseInfo(User user);

    /**
     * 获取一个用户的观影次数
     */
    @Select("select viewing from user where id = #{userId}")
    Integer getViewingValueById(Integer userId);

    /**
     * 修改一个用户的观影次数
     */
    @Update("update user set viewing = #{count} where id = #{userId}")
    void updateViewingById(Integer count, Integer userId);

    /**
     * 一个时间段内的新增用户数
     */
    @Select("select count(*) from user where register_time >= #{startTime} and register_time <= #{endTime}")
    Integer selectUserIncreByTimeScope(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 批量修改用户账号状态
     */
    void batchUpdateBan(@Param("list") List<Integer> ids, @Param("ban")Byte ban);
}
