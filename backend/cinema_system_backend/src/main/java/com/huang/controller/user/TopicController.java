package com.huang.controller.user;

import com.huang.constant.ErrorMessage;
import com.huang.entity.dto.QueryTopicDto;
import com.huang.entity.dto.TopicStatusToggleDto;
import com.huang.entity.pojo.Topic;
import com.huang.entity.pojo.TopicComment;
import com.huang.entity.result.Result;
import com.huang.entity.vo.TopicCommentVo;
import com.huang.entity.vo.UserTopicVo;
import com.huang.exception.FileUploadException;
import com.huang.service.TopicService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/user/topic")
public class TopicController {
    @Autowired
    private TopicService topicService;

    /**
     * 视频和图片上传
     */
    @PostMapping("/upload")
    public Result<String> fileUpload(@RequestParam MultipartFile file) {
        String url = "";
        try{
            url = topicService.upload(file);
        }catch (Exception e) {
            e.printStackTrace();
            throw new FileUploadException(ErrorMessage.fileUploadError);
        }
        return Result.success(url);
    }

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Topic topic) {
        topicService.add(topic);
        return Result.accomplish();
    }

    /**
     * 条件查询加排序返回
     */
    @PostMapping
    public Result<List<Topic>> listByCondition(@RequestBody QueryTopicDto dto) {
        List<Topic> list = topicService.listByCondition(dto);
        return Result.success(list);
    }

    /**
     * 获取一个话题的详情,需要查出是否点赞和收藏，所以需要获取到用户信息
     */
    @GetMapping("/{id}")
    public Result<UserTopicVo> getById(@PathVariable Integer id){
        UserTopicVo vo = topicService.getById(id);
        return Result.success(vo);
    }

    /**
     * 给一个话题自增浏览量
     */
    @PutMapping("/updatePageView/{id}")
    public Result incrementView(@PathVariable Integer id) {
        topicService.updatePageView(id);
        return Result.accomplish();
    }

    /**
     * 切换点赞状态
     */
    @PutMapping("/toggleLike")
    public Result toggleLike(@RequestBody TopicStatusToggleDto dto) {
        topicService.toggleLike(dto);
        return Result.accomplish();
    }

    /**
     * 切换收藏状态
     */
    @PutMapping("/toggleBookmark")
    public Result toggleBookmark(@RequestBody TopicStatusToggleDto dto) {
        topicService.toggleBookmark(dto);
        return Result.accomplish();
    }

    /**
     * 添加评论
     */
    @PostMapping("/addComment")
    public Result addComment(@RequestBody TopicComment comment){
        topicService.addComment(comment);
        return Result.accomplish();
    }

    /**
     * 查询一个话题的所有评论列表
     */
    @GetMapping("/commentList")
    public Result<List<TopicCommentVo>> getCommentList(@RequestParam Integer topicId) {
        List<TopicCommentVo> list = topicService.getAllComment(topicId);
        return Result.success(list);
    }

    /**
     * 判断一个帖子是否存在，返回0或1，1表示存在
     */
    @GetMapping("/exist")
    public Result<Integer> isExist(@RequestParam Integer topicId) {
        Integer count = topicService.getCountById(topicId);
        return Result.success(count);
    }

    /**
     * 删除一个帖子，点赞，收藏和评论也需要同步删除
     */
    @DeleteMapping("/delete")
    public Result deleteTopic(@RequestParam Integer topicId) {
        topicService.deleteTopicById(topicId);
        return Result.accomplish();
    }

    /**
     * 删除一条评论
     * 如果是跟评论，需要连带删除所有子级评论
     */
    @DeleteMapping("/deleteComment")
    public Result deleteComment(@RequestParam Integer commentId){
        topicService.deleteCommentById(commentId);
        return Result.accomplish();
    }
}
