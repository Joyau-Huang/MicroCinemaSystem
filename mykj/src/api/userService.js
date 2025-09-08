// 用户基本信息修改
import request from '@/utils/request.js'
export const judgeNicknameIsUniqueService = (nickname) => {
    return request.get('/user/users/checkNickname', {
        params: {
            nickname: nickname
        }
    })
}

// 修改用户基本信息
export const updateUserBaseInfoService  = (user) => {
    return request.post('/user/users/updateBaseInfo', user)
}

// 根据id获取用户的详细信息
export const getUserInfoByIdService = (id) => {
    return request.get('/user/users/' + id)
}

// 修改用户密码
export const modifyPasswordService = (data) => {
    return request.post('/user/users/modifyPwd', data)
}

// 上传头像信息
export const uploadAvatarService = (formdata) => {
    return request.post('/user/users/uploadAvatar', formdata)
}