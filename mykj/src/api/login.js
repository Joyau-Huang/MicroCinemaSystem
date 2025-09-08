// 登录相关请求封装
import request from '@/utils/request.js'
import axios from 'axios'
// 发送验证码,参数为手机号 + 图形验证码
export const sendVerificationService = ({phone, captcha}) => {
    return request.get('/common/phoneCheckCode', {
        params: {
            phone: phone,
            captcha: captcha
        }
    })
}
// 直接请求后端，发送一条验证码
export const sendCodeToPhoneService = (phone) => {
    return request.get('/common/sendPhoneCheckCode', {
        params: {
            phone
        }
    })
}
// 普通登录 = 昵称 + 密码
export const normalLoginService = ({nickname, password}) => {
    return request.post('/user/users/login', {
        nickname,
        password
    })
}
// 手机号登录+注册
export const phoneLoginAndRegisterService = ({phone, captcha, phoneCode}) => {
    return request.post('/user/users/phoneLogin', {
        phone,
        captcha,
        phoneCode
    })
}
// 使用昵称和密码注册账号,这里解构两个属性传递给后端即可，确认密码只在前端校验
export const registerService = ({nickname, password}) => {
    return request.post('/user/users/register', {
        nickname,
        password
    })
}
// 获取图形验证码
export const generatorShapeCodeService = () => {
    let timeStamp = +new Date()  // 防止浏览器缓存
    return axios.get('/api/common/getShapeVerification?timeStamp=' + timeStamp, {
        responseType: 'blob',   // 设置相应类型为blob,以正确处理二进制数据
    })
}
// 修改密码
export const updatePwdService = (obj) => {
    return request.put('/user/users/updatePasswordByPhone', obj)
}

// 注册时nickname的唯一性接口，这里使用axios发送，而不使用request发送，否则会由于没登录，而导致请求发送失败,注意要加上baseUrl
export const nicknameUniqueService = (nickname) => {
    return axios.get('/api/user/users/checkNickname', {
        params: {
            nickname: nickname
        }
    })
}

// 获取用户基本信息
export const getBaseUserInfoService = () => {
    return request.get('/common/getBaseUserInfoByToken')
}