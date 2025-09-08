import request from '@/utils/request.js'
// 获取全部包厢订单
export const getAllBoxOrdersByFilterService = (params) => {
    return request.post('/admin/orders/boxOrderList', params)
}
// 根据订单id获取一个包厢订单的详细
export const getBoxOrderInfoById = (id) => {
    return request.get('/admin/orders/boxOrderInfo/' + id)
}
//  获取全部会员订单
export const getAllMsOrdersByFilterService = (params) => {
    return request.post('/admin/orders/msList', params)
}
// 根据会员订单id获取一个会员订单的详细
export const getMsOrderInfoByIdService = (id) => {
    return request.get('/admin/orders/msOrderInfo/' + id)
}

// 获取全部零食订单
export const getAllSnackOrdersByFilterService = (params) => {
    return request.post('/admin/orders/snackList', params)
}

// 根据零食订单id获取一个订单的详细
export const getSnackInfoByIdService = (id) => {
    return request.get('/admin/orders/snackOrderInfo/' + id)
}


// 根据包厢id获取该包厢所有的未接单
export const getOrdersByBoxIdService = (boxId) => {
    return request.get('/admin/orders/queryByBoxId', {
        params: {
            boxId,
        }
    })
}

// 获取一个影厅的所有未接单
export const getAllIngOrdersByHallService = (id) => {
    return request.get('/admin/orders/ingOrder/' + id)
}


// 根据订单id接单
export const receiveOrderService = (id) => {
    return request.get('/admin/orders/receive', {
        params: {
            id,
        }
    })
} 

// 拒单
export const rejectOrderService = ({id, reason}) => {
    return request.post('/admin/orders/reject', {
        id,
        reason,
    })
} 

// 获取一个星期内每天的所有订单之和
export const getAWeekOrderNumberService = ({begin, end}) => {
    return request.get('/admin/dataStat/orderSum', {
        params: {
            begin,
            end,
        }
    })
}

// 订单量分类统计
export const getTodayOrderFenLeiCountService = (today) => {
    return request.get('/admin/dataStat/orderFenLei', {
        params: {
            today,
        }
    })
}


// 获取工作台中所有的展示数据
export const getWorkSpaceDataService = () => {
    return request.get('/admin/orders/workspaceData')
}