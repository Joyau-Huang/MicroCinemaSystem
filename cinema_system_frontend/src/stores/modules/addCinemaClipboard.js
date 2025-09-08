// 新增影厅的数据暂存
import { defineStore } from "pinia";
import { ref } from 'vue'
export const useAddCinemaClipboard = defineStore('addCinemaClipboard', () => {
    const cinemaData = ref({})
    const setCinemaData = (value) => {
        cinemaData.value = value
    }
    return {
        cinemaData,
        setCinemaData
    }
}, { persist: true })