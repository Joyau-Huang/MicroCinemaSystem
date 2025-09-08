// 会员管理模块
import request from '@/utils/request.js'
export const getMembershipDataService = () => {
    return request.get('/admin/membership')
}

// 更新信息
export const updateMembershipInfo = (data) => {
    return request.post('/admin/membership/update', data)
}

// 新增会员信息
export const addMembershipInfo = (data) => {
    return request.post('/admin/membership/add', data)
}

// 查看一种会员是否有人在使用
export const membershipIdUesdService = (id) => {
    return request.get('/admin/membership/inUse/' + id)
}

// 删除一条会员数据
export const deleteMsService = (id) => {
    return request.delete('/admin/membership/' + id)
}