// 影厅管理
import request from '@/utils/request.js'
export const getAllCinemaService = () => {
    return request.get('/admin/cinema')
}

// 条件查询
export const getCinemaListByConditionService = ({ city, status }) => {
    return request.post('/admin/cinema/query', {
        city: city,
        status: status
    })
}

// 文件上传到OSS的movieHall/目录下
export const fileUploadToMovieHallService = (formdata) => {
    return request.post('/admin/cinema/picUpload', formdata)
}

// 新增影厅
export const addCinemaService = (obj) => {
    return request.post('/admin/cinema/add', obj)
}

// 关闭店铺
export const closeShopService = (id, status) => {
    return request.post('/admin/cinema/close', {
        id,
        status
    })
}

// 修改影厅信息
export const updateCinemaService = (obj) => {
    return request.post('/admin/cinema/update', obj)
}

// 查询一条影院数据
export const selectSingleCinemaService = (id) => {
    return request.get('/admin/cinema/' + id)
}

// 删除一条影厅数据
export const deleteSingleCinemaService = (id) => {
    return request.delete('/admin/cinema/' + id)
}