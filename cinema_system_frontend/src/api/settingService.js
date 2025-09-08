// 设置的相关请求
// 获取全部关键词
import request from '@/utils/request.js'
export const getAllKeyWordsService = () => {
    return request.get('/admin/settings/keyWordList')
}
// 添加一个关键词
export const addKeyWordService = (words) => {
    return request.get('/admin/settings/addKeyword', {
        params: {
            words,
        }
    })
}

// 删除一个关键词
export const deleteKeyWordService = (id) => {
    return request.delete('/admin/settings/deleteKeyword/' + id)
}

// 批量导入关键词
export const batchImportKeywordsSevice = (formdata) => {
    return request.post('/admin/settings/batchImportKeyword', formdata, {
        headers: {
            "Content-Type": 'multipart/form-data'
        }
    })
}

// 删除全部敏感词
export const deleteAllWordService = () => {
    return request.delete('/admin/settings/deleteAllKeyword')
}

// 上传一张轮播图
export const lbtUploadService = (data) => {
    return request.post('/admin/settings/uploadLbtImage', data)
}
// 保存当前设置的轮播图到数据库
export const saveLbtService = (data) => {
    return request.post('/admin/settings/saveLbt', data)
}
// 获取所有轮播图数据
export const getAllLbtService = () => {
    return request.get('/admin/settings/getLbtList')
}

// 获取所有公告
export const getAllNoticeService = () => {
    return request.get('/admin/settings/noticeList')
}

// 新增一条公告
export const addNoticeService = (content) => {
    return request.post('/admin/settings/addNotice', {
        content: content
    })
}

// 删除一条公告
export const deleteNoticeService = (id) => {
    return request.delete('/admin/settings/deleteNotice/' + id)
}

// 查询全部演员推荐数据
export const getActorsService = () => {
    return request.get('/admin/settings/actorList')
}

// 删除一个演员
export const deleteActorService = (id) => {
    return request.delete('/admin/settings/deleteActor/' + id)
}

// 新增一个演员
export const addActorService = (name) => {
    return request.get('/admin/settings/addActor', {
        params: {
            name,
        }
    })
}