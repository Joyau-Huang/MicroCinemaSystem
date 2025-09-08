import request from '@/utils/request.js'

export const markdownUploadImgService = (data) => {
    return request.post('/user/topic/upload', data)
}

// 新增话题
export const addTopicService = (data) => {
    return request.post('/user/topic/add', data)
}

// 条件查询（这里暂时不做分页）
export const getTopicListByConditionService = ({ orderWay, condition}) => {
    return request.post('/user/topic', {
        orderWay,
        condition
    })
}

// 根据id获取一个话题的详细信息
export const getTopicDataByIdService = (id) => {
    return request.get('/user/topic/' + id)
}

// 给一个话题的浏览次数加1
export const incrementTopicViewService = (id) => {
    return request.put('/user/topic/updatePageView/' + id)
}

// 切换某个用户对某个话题的点赞状态
export const toggleLikeStatusService = ({flag, topicId}) => {
    return request.put('/user/topic/toggleLike', {
        flag,
        topicId
    })
}

// 切换某个用户对某个话题的收藏状态
export const toggleBookmarkStatusService = ({flag, topicId}) => {
    return request.put('/user/topic/toggleBookmark', {
        flag,
        topicId
    })
}

// 发表评论
export const addTopicCommentService = (obj) => {
    return request.post('/user/topic/addComment', obj)
}

// 获取一个话题的所有评论
export const getCommentByIdService = (topicId) => {
    return request.get('/user/topic/commentList', {
        params: {
            topicId
        }
    })
}

// 删除一篇帖子，需要连带删除点赞和收藏以及评论
export const deleteTopicService = (topicId) =>  {
    return request.delete('/user/topic/delete', {
        params: {
            topicId
        }
    })
}

// 判断一个帖子是否存在
export const isExistService = (topicId) => {
    return request.get('/user/topic/exist', {
        params: {
            topicId
        }
    })
} 

// 删除一条评论
export const deleteCommentService = (commentId) => {
    return request.delete('/user/topic/deleteComment', {
        params: {
            commentId
        }
    })
}