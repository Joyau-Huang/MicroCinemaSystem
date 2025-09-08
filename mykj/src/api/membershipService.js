// 会员接口
import request from '@/utils/request.js'
export const getAllMembershipData = () => {
    return request.get('/user/membership')
}

// 获取一个用户的所有未过期会员
export const getAllMembershipInfoByUserIdService = (id) => {
    return request.get('/user/membership/self/' + id)
}