// 零食相关操作
import request from '@/utils/request.js'
export const getAllSnackDataService = () => {
    return request.get('/admin/snack')
}

// 上传图片，到oss的snack/目录下
export const uploadPicToSnackService = (fd) => {
    return request.post('/admin/snack/uploadPic', fd)
}

// 修改信息
export const updateSnackInfoService = (data) => {
    return request.post('/admin/snack/update', data)
}

// 新增信息
export const addSnackInfoService = (data) => {
    return request.post('/admin/snack/add', data)
}

// 删除
export const deleteSnackInfoService = (id) => {
    return request.delete('/admin/snack/delete/' + id)
}