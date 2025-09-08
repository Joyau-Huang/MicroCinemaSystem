// 数据统计接口
import request from '@/utils/request.js'
export const getBoxTurnoverDataService = ({begin, end}) => {
    return request.get('/admin/dataStat/boxTurnover', {
        params: {
            begin,
            end,
        }
    })
}
// 用户增量
export const getUserIncrDataService = ({begin, end}) => {
    return request.get('/admin/dataStat/userIncrease', {
        params: {
            begin,
            end,
        }
    })
}

// 最热电影top10
export const getMovieCountDataService = ({begin, end}) => {
    return request.get('/admin/dataStat/movieRank', {
        params: {
            begin,
            end,
        }
    })
}

// 各个订单量统计
export const getOrderNumberDataService = ({begin, end}) => {
    return request.get('/admin/dataStat/orderCount', {
        params: {
            begin,
            end,
        }
    })
}

// 各个省的影厅数据
export const provinceHallNumberService = () => {
    return request.get('/admin/dataStat/provinceHallNumber')
}

// 订单页面的数据统计，获取包厢下单用户top10数据
export const getRankListDataService = () => {
    return request.get('/admin/dataStat/boxOrderTop10')
}

// 最受欢迎影厅top5
export const getBestPopularHallTop5Service = () => {
    return request.get('/admin/dataStat/bestPopularHallTop5')
}

// 订单管理的三个今日数据
export const getTodayDataService = () => {
    return request.get('/admin/dataStat/todayOrder')
}