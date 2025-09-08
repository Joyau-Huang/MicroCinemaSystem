import request from '@/utils/request.js'
// 文件上传到emilaPic文件夹中, 该方法后端不经过拦截器，无法在数据库中留下记录
export const uploadToEmailPicService = (obj) => {
    return request.post('/common/uploadToEmailPic', obj)
}


// 向任意角色的人发送邮件，该方法发送的邮件会被记录到数据库中
export const sendOfficalEmail = (obj) => {
    return request.post('/admin/users/email', obj)
}

// 修改员工或高级管理员的个人信息,高管和员工的通用接口
export const updateUserInfoService = (obj) => {
    return request.post('/admin/emp/updateUserInfo', obj)
}

// 文件上传到oss的avatar文件夹下
export const uploadAvatarToOssService = (formdata) => {
    return request.post('/admin/emp/uploadAvatar', formdata)
}

// 根据经纬度，获取详细地址信息
export const getAddressByLatlngService = (lat, lng) => {
    return request.get('/common/baiduService/getAddress', {
        params: {
            longitude: lng,
            latitude: lat
        }
    })
}