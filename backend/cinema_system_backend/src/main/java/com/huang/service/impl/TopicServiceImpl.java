package com.huang.service.impl;

import cn.hutool.core.lang.UUID;
import com.huang.constant.ErrorMessage;
import com.huang.constant.OssBucketConstants;
import com.huang.entity.dto.QueryTopicDto;
import com.huang.entity.dto.TopicStatusToggleDto;
import com.huang.entity.pojo.Topic;
import com.huang.entity.pojo.TopicComment;
import com.huang.entity.vo.TokenPayload;
import com.huang.entity.vo.TopicCommentVo;
import com.huang.entity.vo.UserTopicVo;
import com.huang.exception.CustomException;
import com.huang.exception.FileUploadException;
import com.huang.mapper.TopicMapper;
import com.huang.service.TopicService;
import com.huang.utils.AliYunOssUtil;
import com.huang.utils.BaseContextUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TopicServiceImpl implements TopicService {
    @Autowired
    private TopicMapper topicMapper;

    /**
     * 上传文件
     */
    @Override
    public String upload(MultipartFile file) throws Exception {
        String prefix = OssBucketConstants.topic_av_path;
        return uploadToAliYunOss(file, prefix);
    }

    /**
     * 新增话题
     */
    @Override
    public void add(Topic topic) {
        LocalDateTime now = LocalDateTime.now();
        topic.setPublishTime(now);
        topicMapper.add(topic);
    }

    /**
     * 添加查询加不同排序
     */
    @Override
    public List<Topic> listByCondition(QueryTopicDto dto) {
        String[] orderWay = {"最新", "最热", "最多好评", "我发表的", "我的收藏"};
        String way = dto.getOrderWay();
        String condition = dto.getCondition();
        List<Topic> results = new ArrayList<>();
        if(way.equals(orderWay[0])) {
            results = topicMapper.queryAndOrderByTime(condition);
        }else if(way.equals(orderWay[1])){
            results = topicMapper.queryAndOrderByHeat(condition);
        }else if(way.equals(orderWay[2])){
            results = topicMapper.queryAndOrderByLove(condition);
        }else if(way.equals(orderWay[3])) {
            // 获取当前操作人的id,这里只能在用户端操作，因为角色就是用户
            TokenPayload payload = BaseContextUtil.getData();
            Integer auth = payload.getId();
            results = topicMapper.queryByConditionAndAuth(auth, condition);
        }else {
            // 我的收藏
            Integer userId = BaseContextUtil.getData().getId();
            List<Integer> topicIds = topicMapper.getAllMarkbookByUserId(userId);
            // 根据帖子id进行批量查询,必须注意判空，否则拼接SQL时会报错
            if(topicIds != null && topicIds.size() > 0) {
                results = topicMapper.queryByTopicIds(topicIds);
            }
        }
        return results;
    }

    /**
     * 获取一个话题的详情数据
     */
    @Override
    public UserTopicVo getById(Integer id) {
        Topic topic = topicMapper.getById(id);
        if(topic == null) {
            // 没有获取到这些信息，说明该帖子有可能被作者删除了，需要进行提示
            throw new CustomException("抱歉，该帖子已被作者删除");
        }
        UserTopicVo vo = new UserTopicVo();
        BeanUtils.copyProperties(topic, vo);
        // 判断该文章是否已经被该用户所点赞
        Integer currentUser = BaseContextUtil.getData().getId();
        // 假设默认点赞和收藏都没有
        vo.setHasBeenLiked(false);
        vo.setHasBeenCollect(false);
        // 根据话题和用户去查询点赞表，判断是否有数据
        Integer likeFlag = topicMapper.getLoveCountByUserAndTopicId(currentUser, id);
        if(likeFlag > 0) {
            vo.setHasBeenLiked(true);
        }
        // 根据话题和用户查询收藏表，判断是否有数据
        Integer collectFlag = topicMapper.getCollectCountByUserAndTopicId(currentUser, id);
        if(collectFlag > 0) {
            vo.setHasBeenCollect(true);
        }
        return vo;
    }

    /**
     * 修改浏览次数
     */
    @Override
    public void updatePageView(Integer id) {
        topicMapper.plusOne4PageViewById(id);
    }

    /**
     * 切换点赞状态
     * flag为true表示点赞，需要插入数据
     * 为false表示取消点赞，需要删除数据
     */
    @Override
    @Transactional
    public void toggleLike(TopicStatusToggleDto dto) {
        Boolean flag = dto.getFlag();
        Integer topicId = dto.getTopicId();
        Integer userId = BaseContextUtil.getData().getId();
        if(flag) {
            topicMapper.insert2TopicLike(userId, topicId);
            // 点赞数加1
            topicMapper.updateOne4LikeCountById(topicId, Integer.valueOf("1"));
        }else {
            topicMapper.delete2TopicLike(userId, topicId);
            // 点赞数减1
            topicMapper.updateOne4LikeCountById(topicId, Integer.valueOf("-1"));
        }
    }

    /**
     * 切换收藏状态，与切换点赞类似
     */
    @Override
    public void toggleBookmark(TopicStatusToggleDto dto) {
        Boolean flag = dto.getFlag();
        Integer topicId = dto.getTopicId();
        Integer userId = BaseContextUtil.getData().getId();
        if(flag) {
            // 收藏
            topicMapper.insert2TopicBookmark(userId, topicId);
        }else {
            // 取消收藏
            topicMapper.delete2TopicBookmark(userId, topicId);
        }
    }

    /**
     * 添加评论
     * 添加的同时，需要给对应话题的热度加1
     */
    @Override
    @Transactional
    public void addComment(TopicComment comment) {
        // 获取操作人
        Integer publisher = BaseContextUtil.getData().getId();
        comment.setPublisher(publisher);
        topicMapper.addComment(comment);
        // 改变帖子热度
        topicMapper.updateOne4HeatCountById(comment.getTopicId());
    }

    /**
     * 获取一个话题的全部评论信息
     */
    @Override
    public List<TopicCommentVo> getAllComment(Integer topicId) {
        // 先获取所有的评论
        List<TopicCommentVo> comments = topicMapper.getAllCommentById(topicId);
        if(comments == null) {
            return null;
        }
        // 过滤出根评论
        List<TopicCommentVo> roots = comments.stream().filter(s -> s.getPid() == null).toList();
        if(roots.size() > 0) {
            for (TopicCommentVo root : roots) {
                List<TopicCommentVo> children = getChildrenComments(comments, root.getId());
                Collections.reverse(children);
                root.setChildrenComments(children);
            }
        }
        return roots;
    }

    /**
     * 判断一个帖子是否存在
     */
    @Override
    public Integer getCountById(Integer topicId) {
        return topicMapper.getCountById(topicId);
    }

    /**
     * 删除一个帖子
     */
    @Override
    @Transactional
    public void deleteTopicById(Integer topicId) {
        // 删除帖子
        topicMapper.deleteById(topicId);
        // 删除该帖子的点赞记录
        topicMapper.deleteLikeByTopicId(topicId);
        // 删除该帖子的所有收藏记录
        topicMapper.deleteBookmarkByTopicId(topicId);
        // 删除该帖子对应的全部评论数据
        topicMapper.deleteCommentByTopicId(topicId);
    }

    /**
     * 根据评论id删除评论
     */
    @Override
    public void deleteCommentById(Integer commentId) {
        topicMapper.deleteCommentByTopicIdAndPid(commentId);
    }


    /**
     * 上传文件到阿里云
     */
    private String uploadToAliYunOss(MultipartFile file, String prefix) throws Exception {
        if (file == null) {
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        String filename = file.getOriginalFilename();
        String newFilename;
        if (filename == null) {
            newFilename = UUID.randomUUID().toString();
        } else {
            int lastIndex = filename.lastIndexOf(".");
            String suffix = filename.substring(lastIndex);
            if (".mp4".equals(suffix)) {
                newFilename = prefix + OssBucketConstants.video_path + UUID.randomUUID() + suffix;
            } else {
                newFilename = prefix + UUID.randomUUID().toString() + suffix;
            }
        }
        String url = AliYunOssUtil.uploadFile(newFilename, file.getInputStream());
        return url;
    }

    private List<TopicCommentVo> getChildrenComments(List<TopicCommentVo> comments, Integer pid){
        List<TopicCommentVo> children = new ArrayList<>();
        if(comments != null && comments.size() > 0) {
            for (TopicCommentVo comment : comments) {
                if(pid.equals(comment.getPid())) {
                    children.add(comment);
                }
            }
        }
        return children;
    }
}
