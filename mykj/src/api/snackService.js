import request from '@/utils/request.js'
export const getAllSnackDataService = () => {
    return request.get('/user/snack')
}

