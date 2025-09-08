// 高级管理员相关请求的定义
import request from '@/utils/request.js'
export const LoginService = ({account, password, role}) => {
    return request.post('/admin/sa/login', {account, password, role})
}
// 解析token,返回相应的数据
export const parseTokenService = () => {
    return request.get('/common/getBaseInfoByToken')
}

// 新增一个高管
export const addSaAdminService = (obj) => {
    return request.post('/admin/sa/add', obj)
}

// 查询全部高管数据
export const getSaListService = () => {
    return request.get('/admin/sa/list')
}

// 删除一个高管
export const deleteSaService = (id) => {
    return request.delete('/admin/sa/delete/' + id)
}