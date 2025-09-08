import { defineStore } from "pinia"
import { ref } from 'vue'
// 用户端第一个参数全部加上user-前缀，防止与管理端冲突
export const useUserStore = defineStore('user-userStore', () => {
    const display_userInfo = ref({})
    const setDisplay_userInfo = (obj) => {
        display_userInfo.value = obj
    }
    // 用户完整信息
    const userInfo = ref({})
    const setUserInfo = (obj) => {
        userInfo.value = obj
    }
    // 清除所有用户信息
    const removeAll = () => {
        setDisplay_userInfo({})
        setUserInfo({})
    }
    return {
        display_userInfo,
        setDisplay_userInfo,
        userInfo,
        setUserInfo,
        removeAll,
    }
},{ persist: true })