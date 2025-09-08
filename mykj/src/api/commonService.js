// 通用接口
import request from '@/utils/request.js'
export const getAddressByLatLng = (longitude, latitude) => {
    return request.get('/common/baiduService/getAddress', {
        params: {
            longitude,
            latitude
        }
    })
}