// 影厅，包厢相关,
import request from '@/utils/request.js'
export const getMovieHallDataService = (city) => {
    return request.get('/user/movieHall/queryByCity', {
        params: {
            city,
        }
    })
}

// 获取一个影厅的全部包厢信息
export const getAllBoxByMhIdService = (id) => {
    return request.get('/user/movieHall/' + id)
}


