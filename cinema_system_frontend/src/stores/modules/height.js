// 用于控制全屏与非全屏时候的高度,电影资源页面表格中含有滚动条，这里还不好对齐进行控制
import { defineStore } from "pinia";
import { ref } from 'vue'
export const  useHeightStore = defineStore('heightControl', () => {
    const height = ref({
        dataStatisticHeight: '',
        movieResourceContentHeight: '',
        employeeContentHeight: '',
        cinemaDetailHeight: '',
        orderManageHeight: '',
        allOrdersHeight: '',
        addCinemaHeight: '',
        movieHallHeight: '',
        messageBoxHeight: '',
        settingsHeight: ''
    })

    const flag = ref(false)  // 是否全屏的标识，全屏true
    const setFlag = (obj) => {
        flag.value = obj ? true : false
        if(flag.value === true) {
            // 设置全屏时的高度
            height.value.dataStatisticHeight = '930'
            height.value.movieResourceContentHeight = '860'
            height.value.employeeContentHeight = '1010'
            height.value.cinemaDetailHeight = '940'
            height.value.orderManageHeight = '1015'
            height.value.allOrdersHeight = '885'
            height.value.addCinemaHeight = '970'
            height.value.movieHallHeight = '915'
            height.value.messageBoxHeight = '1010'
            height.value.settingsHeight = '940'
        }else {
            // 设置非全屏时的高度
            height.value.dataStatisticHeight = '760'
            height.value.movieResourceContentHeight = '690'
            height.value.employeeContentHeight = '840'
            height.value.cinemaDetailHeight = '760'
            height.value.orderManageHeight = '840'
            height.value.allOrdersHeight = '710'
            height.value.addCinemaHeight = '800'
            height.value.movieHallHeight = '740'
            height.value.messageBoxHeight = '840'
            height.value.settingsHeight = '765'
        }
    }



    return {
        flag,
        setFlag,
        height
    }
},{ persist: true })