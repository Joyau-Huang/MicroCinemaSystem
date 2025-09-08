// 电影相关
import request from '@/utils/request.js'
// 电影数据分页查询 + 条件查询 + 排序
export const getMovieListLimitService = (filterParmas) => {
    return request.post('/user/movie/limitByFilter', filterParmas)
}

// 根据关键词模糊查询匹配的电影信息
export const getMovieListDataBySearchWordService = (word) => {
    return request.get('/user/movie/searchByWord', {
        params: {
            word,
        }
    })
}

// 查询一部电影的全部数据
export const getMovieInfoById = (id) => {
    return request.get('/user/movie/' + id)
}

// 发表一条影评
export const publishCommentService = (data) => {
    return request.post('/user/movie/addComment', data)
}

// 获取全部影评
export const getAllMovieCommentService = (movieId) => {
    return request.get('/user/movie/commentList', {
        params: {
            movieId: movieId
        }
    })
}

// 获取违禁词
export const getAllSensitiveWordService = () => {
    return request.get('/user/movie/keywordList')
}

// 判断一个用户是否观看过某部影片,返回观看次数
export const checkUserLookThisService = (userId, movieId) => {
    return request.get('/user/movie/haveSeen', {
        params: {
            userId,
            movieId
        }
    })
}

// 获取一个用户对一个电影的评分
export const getUserRateService = (userId, movieId) => {
    return request.get('/user/movie/rateByMovieId', {
        params: {
            userId,
            movieId
        }
    })
}

// 为某部电影添加评分
export const addRateToMovieService = (userId, movieId, rate) => {
    return request.get('/user/movie/addRate', {
        params: {
            userId,
            movieId,
            rate
        }
    })
}


// 获取全部电影的类型
export const getAllMovieTypeService = () => {
    return request.get('/user/movie/typeList')
}

// 获取全部电影地区数据
export const getAllMovieRegionService = () => {
    return request.get('/user/movie/regionList')
}

// 获取全部演员推荐
export const getAllActorService = () => {
    return request.get('/user/movie/actorList')
}