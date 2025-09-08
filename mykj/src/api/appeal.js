import request from '@/utils/request.js'

export const addAppealService = (obj) => {
    return request.post('/user/appeal/add', obj)
}

// 获取我的全部申诉
export const getAppealService = (id) => {
    return request.get('/user/appeal/list', {
        params: {
            id,
        }
    })
}

// 撤回
export const recallService = (id) => {
    return request.get('/user/appeal/recall', {
        params: {
            id,
        }
    })
}