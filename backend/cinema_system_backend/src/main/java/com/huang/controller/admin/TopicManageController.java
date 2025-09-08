package com.huang.controller.admin;

import com.huang.entity.dto.QueryTopicDto;
import com.huang.entity.pojo.Topic;
import com.huang.entity.result.Result;
import com.huang.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/topic")
public class TopicManageController {
    @Autowired
    private TopicService topicService;

    /**
     * 管理端直接根据发表时间兼续排序排列，没有用户端那么多排序方式
     */
    @PostMapping("/list")
    public Result<List<Topic>> listByCondition(@RequestBody QueryTopicDto dto) {
        dto.setOrderWay("最新");
        List<Topic> list = topicService.listByCondition(dto);
        return Result.success(list);
    }

    /**
     * 根据文章id进行删除,也要删除关联的点赞收藏评论数据
     */
    @DeleteMapping("/{id}")
    public Result deleteTopic(@PathVariable Integer id) {
        topicService.deleteTopicById(id);
        return Result.accomplish();
    }
}
