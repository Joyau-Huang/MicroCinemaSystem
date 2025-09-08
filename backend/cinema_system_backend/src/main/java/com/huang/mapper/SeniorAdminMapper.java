package com.huang.mapper;

import com.huang.entity.dto.UpdateAdminInfoDto;
import com.huang.entity.pojo.SeniorAdmin;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SeniorAdminMapper {
    /**
     * 根据账号和密码，查询高级管理员
     * @param account 登录的账户信息
     * @return 高级管理员对象
     */
    @Select("select * from senior_admin where account = #{account}")
    SeniorAdmin getByAccount(String account);

    /**
     * 根据id获取信息
     */
    @Select("select * from senior_admin where id = #{id}")
    SeniorAdmin getById(Integer id);

    /**
     * 修改头像和联系方式
     */
    @Update("update senior_admin set phone = #{phone}, avatar = #{avatar} where id = #{id}")
    void updateAvatarAndPhone(UpdateAdminInfoDto dto);

    /**
     * 新增高管
     */
    @Insert("insert into senior_admin values(null, #{account}, #{name}, #{password}, #{gender}, #{phone}, #{avatar}, #{createAdmin}, #{role}, #{email})")
    void add(SeniorAdmin sa);

    /**
     * 查询全部，不返回密码
     * 此处使用自连接
     * 同时自连接需要使用外连接，否则第一个高管，没有创建者id,就不会被查出来
     */
    @Select("select a.id,a.account,a.name,a.gender,a.phone,a.avatar,a.create_admin,a.role,a.email, b.name as createAdminName from senior_admin as a left outer join senior_admin as b on a.create_admin = b.id")
    List<SeniorAdmin> list();

    /**
     * 根据id删除
     */
    @Delete("delete from senior_admin where id = #{id}")
    void deleteById(Integer id);
}
