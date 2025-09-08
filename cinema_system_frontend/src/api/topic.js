import request from '@/utils/request.js'

export const getTopicListByConditionService = (obj) => {
    return request.post('/admin/topic/list', obj)
}

export const deleteTopicService = (id) => {
    return request.delete('/admin/topic/' + id)
}