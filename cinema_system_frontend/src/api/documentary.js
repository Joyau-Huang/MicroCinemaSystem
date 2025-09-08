// 跟单相关操作
import request from '@/utils/request.js'
export const getMyAllOrdersService = (id, role) => {
    return request.get('/admin/orders/getAllBoxOrderByEmp', {
        params: {
            id,
            role
        }
    })
}

// 获取一个用户未完成的零食订单
export const getSnacksByUserIdService = (userId) => {
    return request.get('/admin/orders/allSnackOrderByUser', {
        params: {
            userId,
        }
    })
}

// 查询一个零食订单的所有零食明细数据
export const getDetailBySnackOrderIdService = (orderId) => {
    return request.get('/admin/orders/snackDetailByOrderId', {
        params: {
            orderId,
        }
    })
}

// 完成一个零食订单
export const finishedSnackOrderService = (orderId) => {
    return request.get('/admin/orders/finishedSnackOrder', {
        params: {
            orderId,
        }
    })
}

// 完成一个包厢订单
export const finishBoxOrdersByIdService = (orderId) => {
    return request.get('/admin/orders/finishedBoxOrder', {
        params: {
            orderId,
        }
    })
}