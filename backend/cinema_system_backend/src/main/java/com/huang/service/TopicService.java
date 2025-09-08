package com.huang.service;

import com.huang.entity.dto.QueryTopicDto;
import com.huang.entity.dto.TopicStatusToggleDto;
import com.huang.entity.pojo.Topic;
import com.huang.entity.pojo.TopicComment;
import com.huang.entity.vo.TopicCommentVo;
import com.huang.entity.vo.UserTopicVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TopicService {
    String upload(MultipartFile file) throws Exception;

    void add(Topic topic);

    List<Topic> listByCondition(QueryTopicDto dto);

    UserTopicVo getById(Integer id);

    void updatePageView(Integer id);

    void toggleLike(TopicStatusToggleDto dto);

    void toggleBookmark(TopicStatusToggleDto dto);

    void addComment(TopicComment comment);

    List<TopicCommentVo> getAllComment(Integer topicId);

    Integer getCountById(Integer topicId);

    void deleteTopicById(Integer topicId);

    void deleteCommentById(Integer commentId);
}
