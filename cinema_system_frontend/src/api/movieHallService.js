// 影厅，包厢相关
import request from '@/utils/request.js'
export const getMovieHallDataService = () => {
    return request.get('/admin/movieHall')
}

// 获取一个影厅的全部包厢信息
export const getAllBoxByMhIdService = (id) => {
    return request.get('/admin/box/' + id)
}

// 上传包厢图片到oss的movieHall目录下（包厢图片和影厅图片公用一个接口）
export const uploadPicToMovieHallService = (formdata) => {
    return request.post('/admin/movieHall/uploadPic', formdata)
}

// 修改一个包厢的信息
export const updateBoxByIdService = (obj) => {
    return request.post('/admin/box/update', obj)
}

// 添加包厢信息
export const addBoxInfoService = (obj) => {
    return request.post('/admin/box/add', obj)
}

// 删除一个包厢
export const deleteBoxService = (id) => {
    return request.delete('/admin/box/' + id)
}

// 获取所有影厅地址信息，只返回地址数组
export const getAllHallAddress = () => {
    return request.get('/admin/movieHall/addressList')
}

// 获取所有影厅地址信息，返回id和地址(地址为value)
export const getAllHallAddress2 = () => {
    return request.get('/admin/movieHall/addressList2')
}

// 根据城市检索影厅数据
export const queryHallByCityService = (city) => {
    return request.get('/admin/movieHall/queryByCity', {
        params: {
            city: city
        }
    })
}