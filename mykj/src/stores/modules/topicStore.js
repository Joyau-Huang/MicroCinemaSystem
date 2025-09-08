import { defineStore } from "pinia";
import { ref } from 'vue'
export const useTopicStore = defineStore('fantasy-topic', () => {
    const content = ref('')
    const title = ref('')
    const pic = ref('https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/logo3.png')
    const position = ref({
        width: 0,
        height: 0,
        offsetX: 0,
        offsetY: 0
    })
    const setContent = (newContent) => {
        content.value = newContent
    }
    const setTitle = (newTitlt) => {
        title.value = newTitlt
    }
    const setPic = (url) => {
        pic.value = url
    }
    const setPosition = (config) => {
        position.value = config
    }
    return {
        content,
        setContent,
        title,
        setTitle,
        pic,
        setPic,
        position,
        setPosition
    }
}, {
    persist: true
})