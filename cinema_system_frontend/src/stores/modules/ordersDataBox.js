// 该配置已被弃用 2025-1-19
// 数据盒子中的数据通过这个文件进行中转
import { defineStore } from "pinia";
import { ref } from 'vue'
export const useOrdersDataBox = defineStore('ordersDataBox', () => {
    // 月销售额数据
    const monthly_sales_volume = ref({
        title: '月销售额数据',
        number: 123,
        incrementRate: '-1.2',
        description: '较昨日'
    })
    // 修改月销售额数据
    const setMSV = (obj) => {
        monthly_sales_volume.value = obj
    }
    return {
        monthly_sales_volume,
        setMSV,
    }
}, { persist: true })