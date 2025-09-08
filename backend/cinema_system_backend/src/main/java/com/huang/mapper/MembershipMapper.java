package com.huang.mapper;

import com.huang.entity.pojo.MemberShip;
import com.huang.entity.pojo.UserMembership;
import com.huang.entity.vo.MemberShipVo;
import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface MembershipMapper {
    /**
     * 获取全部会员数据
     */
    @Select("select * from membership")
    List<MemberShip> list();

    /**
     * 修改一条数据
     */
    @Update("update membership set" +
            " name = #{name}, price = #{price}, discount = #{discount}, description = #{description}, period = #{period}, prefix = #{prefix}, type = #{type} " +
            " where id = #{id}")
    void update(MemberShip ms);

    /**
     * 新增一条数据
     */
    @Insert("insert into membership values(null, #{name}, #{price}, #{discount}, #{description}, #{period}, #{prefix}, #{type})")
    void add(MemberShip ms);

    /**
     * 根据id获取
     */
    @Select("select * from membership where id = #{msId}")
    MemberShip getById(Integer msId);

    /**
     * 设置用户与会员的联系
     */
    @Insert("insert into user_memebership values (null, #{userId},#{membershipType}, #{membershipId}, #{pastTime}, #{membershipNumber})")
    void insertUms(UserMembership ums);

    /**
     * 查询某种会员类型当前的使用人数
     */
    @Select("select count(*) from user_memebership where membership_id = #{id} and past_time > #{now} ")
    int countUserById(@Param("id") Integer id, @Param("now")LocalDateTime now);

    /**
     * 根据id删除
     */
    @Delete("delete from membership where id = #{id}")
    void deleteById(Integer id);

    /**
     * 根据用户id查询该用户的所有零食会员号,没过期
     */
    @Select("select membership_number from user_memebership where userId = #{userId} and membership_type = 1 and past_time > #{now}")
    List<String> getAllSnackMsByUserId(@Param("userId") Integer userId, @Param("now") LocalDateTime now);

    /**
     * 查询某个用户所有未过期的联合会员的会员号
     */
    @Select("select membership_number from user_memebership where membership_type = 3 and userId = #{userId} and past_time > #{now}")
    List<String> getAllUnionMsByUserId(@Param("userId") Integer userId, @Param("now") LocalDateTime now);

    /**
     * 根据会员号前缀查询对应的折扣
     */
    @Select("select discount from membership where prefix = #{s}")
    BigDecimal getDisCountByMembershipNumberPrefix(String s);

    /**
     * 查询某个用户所有未过期的影视会员的会员号
     */
    @Select("select membership_number from user_memebership where membership_type = 2 and userId = #{userId} and past_time > #{now}")
    List<String> getAllBoxMsByUserId(@Param("userId") Integer userId, @Param("now") LocalDateTime now);

    /**
     * 获取一个用户的所有未过期的会员
     */
    @Select("select ms.type, ms.name, ms.description, ums.membership_number, ums.past_time from membership as ms join user_memebership as ums on ms.id = ums.membership_id where ums.userId = #{id}")
    List<MemberShipVo> getAllByUserId(Integer id);

    /**
     * 删除已过期的用户会员数据
     */
    @Delete("delete from user_memebership where past_time < #{now}")
    void deleteRelateByTime(LocalDateTime now);
}
