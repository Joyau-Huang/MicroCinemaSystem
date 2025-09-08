// 快捷键相关
import { defineStore } from 'pinia'
import { ref } from 'vue'
export const useShortcutKeys = defineStore('shortcut', () => {
    const nextPage = ref([17, 39])   // 翻页快捷键  ctrl + end
    const fullScreen = ref([17, 70])  // 全屏快捷键  ctrl + f
    const backPage = ref([17, 37])  // 上一页快捷键  ctrl + home
    const fast_settings = ref([18, 73])  // 快速打开设置  alt + i
    // 设置
    const setNextPage = (keyCode) => {
        nextPage.value = keyCode
    }
    const setFullScreen = (keyCode) => {
        fullScreen.value = keyCode
    }
    const setBackPage = (keyCode) => {
        backPage.value = keyCode
    }
    const setFastSettings = (keyCode) => {
        fast_settings.value = keyCode
    }
    return {
        nextPage,
        fullScreen,
        backPage,
        fast_settings,
        setNextPage,
        setFullScreen,
        setBackPage,
        setFastSettings,
    }
}, { persist: true })