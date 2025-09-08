import request from '@/utils/request.js'
// 条件查询
export const getLogsService = (obj) => {
    return request.post('/admin/log/filterQuery', obj)
}

// 批量删除
export const batchDeleteService = (ids) => {
    return request.delete('/admin/log/batchDeleteService/' + ids)
}