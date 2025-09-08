package com.huang.mapper;

import com.huang.entity.pojo.Topic;
import com.huang.entity.pojo.TopicComment;
import com.huang.entity.vo.TopicCommentVo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TopicMapper {
    /**
     * 新增
     * 数据库中点赞量，浏览量，讨论量都给了默认值
     */
    @Insert("insert into topic  (id, pic, title, content, auth_id, publish_time, width, height, offsetX, offsetY)  values (null, #{pic}, #{title}, #{content}, #{authId}, #{publishTime}, #{position.width}, #{position.height}, #{position.offsetX}, #{position.offsetY})")
    void add(Topic topic);

    /**
     * 条件查询并按照发表时间降序
     * 注意，该条件需要匹配标题和发布人的昵称
     * 故此处需要使用or连接且模糊查询，效率低，后续可以考虑使用es进行优化
     */
    List<Topic> queryAndOrderByTime(String condition);

    /**
     * 条件查询 + 按照评论数降序
     */
    List<Topic> queryAndOrderByHeat(String condition);

    /**
     * 条件查询 + 按照点赞数降序
     */
    List<Topic> queryAndOrderByLove(String condition);

    /**
     * 根据发表人id和条件进行查询，按照发表时间降序
     */
    List<Topic> queryByConditionAndAuth(@Param("auth") Integer auth, @Param("condition") String condition);

    /**
     * 获取一个话题的详情
     * 话题详情不需要进行封面展示，故不需要偏移量等数据
     * @param id 话题id
     * @return 话题详情
     */
    @Select("select user.nickname, user.avatar, topic.* from topic inner join user on user.id = topic.auth_id and topic.id = #{id}")
    Topic getById(Integer id);

    /**
     * 给一个话题的浏览次数加1
     */
    @Update("update topic set page_view = page_view + 1 where id = #{id}")
    void plusOne4PageViewById(Integer id);

    /**
     * 根据话题和用户去查询点赞表，判断是否有数据
     */
    @Select("select count(*) from user_topic_like where user_id = #{currentUser} and topic_id = #{id}")
    Integer getLoveCountByUserAndTopicId(@Param("currentUser") Integer currentUser, @Param("id") Integer id);

    /**
     * 根据话题和用户去查询收藏表，判断是否有数据
     */
    @Select("select count(*) from user_topic_bookmarks where user_id = #{currentUser} and topic_id = #{id}")
    Integer getCollectCountByUserAndTopicId(@Param("currentUser") Integer currentUser, @Param("id") Integer id);

    /**
     * 向点赞表插入一条数据
     */
    @Insert("insert into user_topic_like values(null, #{userId}, #{topicId}, now())")
    void insert2TopicLike(@Param("userId") Integer userId, @Param("topicId") Integer topicId);

    /**
     * 删除点赞表中的一条数据
     */
    @Delete("delete from user_topic_like where user_id = #{userId} and topic_id = #{topicId}")
    void delete2TopicLike(@Param("userId") Integer userId, @Param("topicId") Integer topicId);

    /**
     * 修改一个话题的点赞数量
     */
    @Update("update topic set love = love + #{number} where id = #{topicId}")
    void updateOne4LikeCountById(@Param("topicId") Integer topicId, @Param("number") Integer number);

    /**
     * 向收藏表插入一条数据
     */
    @Insert("insert into user_topic_bookmarks values(null,#{userId}, #{topicId}, now())")
    void insert2TopicBookmark(@Param("userId") Integer userId, @Param("topicId") Integer topicId);

    /**
     * 删除收藏表中的一条数据
     */
    @Delete("delete from user_topic_bookmarks where user_id = #{userId} and topic_id = #{topicId}")
    void delete2TopicBookmark(@Param("userId") Integer userId, @Param("topicId") Integer topicId);


    /**
     * 获取一个用户收藏的所有帖子的id
     */
    @Select("select topic_id from user_topic_bookmarks where user_id = #{userId}")
    List<Integer> getAllMarkbookByUserId(Integer userId);

    /**
     * 根据帖子id批量查询
     */
    List<Topic> queryByTopicIds(List<Integer> topicIds);

    /**
     * 新增评论
     */
    @Insert("insert into topic_comment(id, comment, publisher, topic_id, target_id, pid, create_time) " +
            " values(null, #{comment}, #{publisher}, #{topicId}, #{targetId}, #{pid}, now())")
    void addComment(TopicComment comment);

    /**
     * 获取一个话题下的所有评论
     */
    List<TopicCommentVo> getAllCommentById(Integer topicId);

    /**
     * 给一个帖子的热度自增1
     */
    @Update("update topic set heat = heat + 1 where id = #{topicId}")
    void updateOne4HeatCountById(Integer topicId);

    /**
     * 判断帖子是否存在
     */
    @Select("select count(*) from topic where id = #{topicId}")
    Integer getCountById(Integer topicId);

    /**
     * 删除帖子
     */
    @Delete("delete from topic where id = #{topicId}")
    void deleteById(Integer topicId);

    /**
     * 删除某个帖子的全部点赞记录
     */
    @Delete("delete from user_topic_like where topic_id = #{topicId}")
    void deleteLikeByTopicId(Integer topicId);

    /**
     * 删除某个帖子的全部收藏记录
     */
    @Delete("delete from user_topic_bookmarks where topic_id = #{topic_id}")
    void deleteBookmarkByTopicId(Integer topicId);

    /**
     * 删除该帖子对应的全部评论数据
     */
    @Delete("delete from topic_comment where topic_id = #{topicId}")
    void deleteCommentByTopicId(Integer topicId);

    /**
     * 删除id为参数和pid为参数的评论数据
     */
    @Delete("delete from topic_comment where id = #{commentId} or pid = #{commentId}")
    void deleteCommentByTopicIdAndPid(Integer commentId);
}

