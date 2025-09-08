// 电影相关操作的请求
import request from '@/utils/request.js'
// 拉取电影列表（分页,已弃用）
// export const getMovieListService = (obj) => {
//     return request.get('/admin/movie', {
//         params: obj
//     });
// }

// 拉取电影列表 多条件查询  + 分页
export const getMovieListService = (obj) => {
    return request.post('/admin/movie/movieList', obj)
}

// 获取所有电影类型数据
export const getAllTypeService = () => {
    return request.get('/admin/movie/typeList')
}

// 获取所有电影地区数据
export const getAllRegionService = () => {
    return request.get('/admin/movie/regionList')
}

// 获取所有电影合作方数据
export const getAllPartnerService = () => {
    return request.get('/admin/movie/partnerList')
}
// 电影海报上传,使用el-upload上传到aliyunOss，上传海报，超时时间为5秒
export const uploadPosterService = (obj) => {
    return request.post('/admin/movie/uploadPoster', obj)
}
// 上传预告片，超时时间为60秒，使用同一个后端接口
export const uploadPreviewService = (obj) => {
    return request.post('/admin/movie/uploadPoster', obj, {
        timeout: 60000
    })
}
// 新增一部电影
export const addSingleMovieService  = (obj) => {
    return request.post('/admin/movie/addSingleMovie', obj)
}

// 查询一部电影的完整信息
export const selectMovieDetail = (id) => {
    return request.get('/admin/movie/' + id)
} 

// 修改电影信息
export const updateMovieService = (obj) => {
    return request.post('/admin/movie/update', obj)
}

// 删除一部电影
export const deleteSingleMovieService = (id) => {
    return request.delete('/admin/movie/' + id)
}

// 批量删除电影
export const deleteMovieBatchService = (ids) => {
    return request.delete('/admin/movie/batchDelete/' + ids)
}

// 导出全部数据
export const exportAllDataToExcelService = () => {
    return request.post('/admin/movie/exportAll', {}, {
        responseType: 'blob'
    })
}

// 批量导入数据,该请求已经在MoviePage中重新定义了，故已被弃用
export const batchImportMovieService = (formdata) => {
    return request.post('/admin/movie/batchImport', formdata)
}

// 导出选中的数据
export const exportSelectedMovieData = (ids) => {
    return request.post('/admin/movie/exportSelectedData/' + ids, {}, {
        responseType: 'blob'
    })
}

// 测试后台响应输出流
export const testDownloadService = () => {
    return request.post('/admin/movie/testDownload', {}, {
        responseType: 'blob'
    })
}