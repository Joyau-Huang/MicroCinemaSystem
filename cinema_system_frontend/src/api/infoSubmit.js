import request from '@/utils/request.js'
export const submitAnInfoService = (data) => {
    return request.post('/admin/infoSubmit/add', data)
}

// 查询某个影厅管理员的全部提交记录
export const getMyRecordsService = (empId) => {
    return request.get('/admin/infoSubmit/list', {
        params: {
            empId,
        }
    })
}

// 逻辑删除某条记录
export const deleteRecordService = (id) => {
    return request.delete('/admin/infoSubmit/delete/' + id)
} 

// 高级管理员获取全部未处理的审核数据
export const getAllCheckInfoService = () => {
    return request.get('/admin/infoSubmit/all')
}

// 通过一条审核
export const checkApproveService = ({id, saId}) => {
    return request.post('/admin/infoSubmit/approve', {
        id: id,
        saId: saId
    })
}

// 驳回一条审核
export const checkPassService = ({id, saId, reason}) => {
    return request.post('/admin/infoSubmit/pass', {
        id: id,
        saId: saId,
        reason: reason
    })
}


// 查询全部申诉
export const getALlAppealService = () => {
    return request.get("/admin/appeal/all")
}

// 完成一个申诉
export const finishAppealService = (id) => {
    return request.get('/admin/appeal/finish', {
        params: {
            id: id,
        }
    })
}