package com.huang.mapper;

import com.huang.entity.dto.LbtDto;
import com.huang.entity.pojo.Notice;
import com.huang.entity.pojo.SensitiveWord;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SettingMapper {
    /**
     * 查询所有敏感词
     */
    @Select("select * from sensitive_words")
    List<SensitiveWord> getAllSensitiveWord();

    /**
     * 新增一个关键词
     */
    @Insert("insert into sensitive_words values(null, #{words})")
    void addKeyWord(String words);

    /**
     *删除一个关键词
     */
    @Delete("delete from sensitive_words where id = #{id}")
    void deleteKeyWordById(Integer id);

    /**
     * 删除轮播图表中的所有数据
     */
    @Delete("delete from lbt")
    void deleteAllLbt();

    /**
     * 设置一条轮播图数据
     */
    @Insert("insert into lbt values(#{id}, #{name}, #{url})")
    void insertLbt(LbtDto dto);

    /**
     * 获取所有轮播图
     */
    @Select("select * from lbt")
    List<LbtDto> getAllLbt();

    /**
     * 获取所有公告
     */
    @Select("select * from notice")
    List<Notice> getAllNotice();

    /**
     * 新增公告
     */
    @Insert("insert into notice values(null, #{content})")
    void addNotice(String content);

    /**
     * 删除一条公告
     */
    @Delete("delete from notice where id = #{id}")
    void deleteNoticeById(Integer id);

    /**
     * 删除全部敏感词
     */
    @Delete("delete from sensitive_words")
    void deleteAllKeyWord();

}
