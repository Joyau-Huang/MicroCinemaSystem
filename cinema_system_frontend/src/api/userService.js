import request from '@/utils/request.js'
/**
 * 拉取用户信息列表
 * 参数可能包括：昵称，性别，年龄，地址
 * 携带的参数可能比较多，这里使用post
 */

// 注意，这里只查询没有被封禁的账号信息
export const getUserListService = (obj) => {
    return request.post('/admin/users', obj)
}

// 批量禁用user账号
export const batchBanAccountService = (ids) => {
    return request.delete('/admin/users/batchBan/' + ids)
}

// 批量解除用户账号封禁状态
export const batchRelieveAccountService = (ids) => {
    return request.post('/admin/users/batchRelieve', ids)
}

