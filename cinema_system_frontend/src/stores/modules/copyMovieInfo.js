// 该仓库用于暂存复制的电影信息
import { defineStore } from "pinia";
import { ref } from 'vue'
export const useCopyMovieInfoStore = defineStore('copyMovieInfo', () => {
    // 一部电影的完整数据
    const movieInfo = ref({})
    // 电影表格的查询参数,要设置默认查询条件
    const queryParams = ref({
        name: '',
        director: '',
        typeId: '',
        partnerId: '',
        pageSize: 20,
        currentPage: 1
    })
    // 设置
    const copyMovieInfo = (obj) => {
        movieInfo.value = obj
    }
    // 设置
    const setQueryParams = (obj) => {
        queryParams.value = obj
    }
    return {
        movieInfo,
        copyMovieInfo,
        queryParams,
        setQueryParams,
    }
},{ persist: true })