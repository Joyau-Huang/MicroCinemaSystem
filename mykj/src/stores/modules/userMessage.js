import { defineStore } from "pinia";
import { ref } from 'vue'
export const useUserMessageStore = defineStore('user-messageBox', () => {
    const messageList = ref([])
    const count = ref(0)  // 消息的条数
    const setMessageList = (list) => {
        messageList.value = list
    }
    const updateCount = () => {
        count.value = messageList.value.length 
    }
    return {
        messageList, 
        setMessageList,
        count,
        updateCount,
    }
}, { persist: true })