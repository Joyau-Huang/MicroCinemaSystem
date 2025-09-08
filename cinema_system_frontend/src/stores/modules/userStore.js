import { defineStore } from "pinia";
import { ref } from 'vue'
export const useUserStore = defineStore('user', () => {
    const userInfo = ref({})  // 后端传递过来的完整信息
    const display_userInfo = ref({})  // 经过处理后，前端需要展示的部分信息
    const setUserInfo = (list) => {
        userInfo.value = list
    }
    const setDisplayUserInfo = (list) => {
        display_userInfo.value = list
    }  
    // 由于在layout中提供了修改头像和联系方式的接口，故这里提供两个方法用于修改当前登录对象的头像和联系方式，这样就不需要退出登录就可以展示修改之后的信息
    const setUserInfo_avatar = (url) => {
        userInfo.value.avatar = url
        display_userInfo.value.avatar = url
    }

    const setUserInfo_phone = (phoneNumber) => {
        userInfo.value.phone = phoneNumber
    }
    return {
        userInfo, 
        setUserInfo,
        display_userInfo,
        setDisplayUserInfo,
        setUserInfo_avatar,
        setUserInfo_phone
    }
},{
    persist: true
})