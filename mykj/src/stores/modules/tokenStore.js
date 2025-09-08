// 维护token数据
import { defineStore } from 'pinia'
import { ref } from 'vue'
import request from '@/utils/request.js'

export const useTokenStore = defineStore('user-token', () => {
    const token = ref('')
    const setToken = (s) => {
        token.value = s
    }
    const removeToken = () => {
        token.value = ''
    }
    // 要导出的数据在下面返回
    return {
        token,
        setToken,
        removeToken,
    }
},
    // 持久化插件的配置
    {
        persist: true
    }
)