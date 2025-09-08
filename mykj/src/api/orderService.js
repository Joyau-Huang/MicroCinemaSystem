// 订单api
import request from '@/utils/request.js'
// 查询某个用户的全部订单的基础数据
export const getBaseOrderInfoListService = (id) => {
    return request.get('/user/orders/list/' + id)
}
// 添加会员订单
export const addMembershipOrdersService = (obj) => {
    return request.post('/user/orders/addMembership', obj)
}

// 新增一个预定包厢的订单
export const addBoxReserveOrderService = (obj) => {
    return request.post('/user/orders/addBoxReserve', obj)
}

// 给后端支付时提前设置订单类型
export const settingsOrdersTypeService = (ordersType) => {
    return request.get('/user/alipay/getOrdersType', {
        params: {
            ordersType,
        }
    })
}

// 添加一个零食订单
export const addSnackOrdersService = (obj) => {
    return request.post('/user/orders/addSnackOrders', obj)
}

// 取消订单
export const cancelOrdersService = (obj) => {
    return request.post('/user/orders/cancel', obj)
}

// 根据订单id获取一个包厢订单的详细信息
export const getboxOrderInfoByIdService = (id) => {
    return request.get('/user/orders/boxOrderInfo/' + id)
} 

// 根据订单id获取一个会员订单的详细信息
export const getMembershipOrderInfoByIdService = (id) => {
    return request.get('/user/orders/msOrderInfo/' + id)
} 

// 根据订单id获取一个零食订单的详细信息
export const getSnackOrderInfoByIdService = (id) => {
    return request.get('/user/orders/snackOrderInfo/' + id)
} 

// 删除一个用户的所有已经拒绝的订单
export const deleteRejectOrdersService = (ids) => {
    return request.delete('/user/orders/deleteReject/' + ids)
}

// 发起微信支付请求，后端模拟，用于快速测试
export const wechatPayService = (orderType, orderNumber) => {
    return request.get('/user/wechatPay/boxOrder', {
        params: {
            orderType,
            orderNumber
        }
    })
}