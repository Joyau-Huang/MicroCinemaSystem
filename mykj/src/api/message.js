// 用户端的消息就是管理端发送的邮件
import request from '@/utils/request.js'
export const getMessageService = (id) => {
    return request.get('/user/message/list/' + id)
}

// 根据消息id查询某一条消息的详细信息
export const getMessageByMsgIdService = (id) => {
    return request.get('/user/message/' + id)
}

// 根据id对某条消息进行逻辑删除
export const loginDeleteEmailByIdService = (id) => {
    return request.delete('/user/message/' + id)
}