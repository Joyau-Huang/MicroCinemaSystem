// 全局状态
import { defineStore } from "pinia";
import { ref } from 'vue'
export const useGlobalFlag = defineStore('globalFlag', () => {
    const openCommentTourForMoviePage = ref(false)  // 漫游引导
    const myMovieSelection = ref({
        movieId: '',
        movieName: '',
        moviePic: '',
        movieDescription: ''
    })  // 我的片单
    const setOCTFM = () => {
        openCommentTourForMoviePage.value = true
    }
    const resetOCTFM = () => {
        openCommentTourForMoviePage.value = false
    }
    const myLocalation = ref({   // 默认地址为北京
        longitude: '116.404',
        latitude: ' 39.915',
        // address: '北京市东城区锡拉胡同6号'
        address: ''
    })  // 用户当前位置
    const setMyLocalation = (point) => {
        myLocalation.value = point
    }
    const setmyMovieSelection = ({movieId, moviePic, movieName, movieDescription}) => {
        myMovieSelection.value = {
            movieId: movieId,
            moviePic: moviePic,
            movieName: movieName,
            movieDescription: movieDescription
        }
    }
    const removeMyMovieSelection = () => {
        myMovieSelection.value = {
            movieId: '',
            movieName: '',
            moviePic: '',
            movieDescription: ''
        }
    }
    return {
        openCommentTourForMoviePage,
        setOCTFM,
        resetOCTFM,
        myMovieSelection,
        setmyMovieSelection,
        myLocalation,
        setMyLocalation,
        removeMyMovieSelection
    }
}, { persist: true })