// 发送邮件的请求全部封装到这里
import request from '@/utils/request.js'
export const sendEmailService = (obj) => {
    return request.post('/common/email', obj)
}