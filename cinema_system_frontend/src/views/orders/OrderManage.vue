<script setup>
import { ref, onMounted } from 'vue'
import { Search, RefreshLeft, View, InfoFilled, More } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
const router = useRouter()
import DataBox from './components/DataBox.vue';
import RankingList from '@/components/RankingList.vue';
import { useHeightStore } from '@/stores';
import * as echares from 'echarts'
import avatarUrl from '@/img/miao01.jpg'
import { getAllBoxOrdersByFilterService, getBoxOrderInfoById, getAWeekOrderNumberService, getTodayOrderFenLeiCountService } from '@/api/orderService.js'
import { getRankListDataService, getBestPopularHallTop5Service, getTodayDataService } from '@/api/dataStat.js'
const boxOrders = ref([])  // 包厢订单数据
const boxOrdersInfo = ref({})  // 暂存当前点击的订单的详细信息
const refreshLoading = ref(false) // 刷新按钮状态
const filterParams = ref({  // 过滤条件
    ordersNumber: '',
    status: '',
    finished: '',
    dateRange: []   // 时间范围的毫秒值数组
})
// 日期选择器的官方配置，无需改动
const shortcuts = ref([
    {
        text: '上个星期',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
            return [start, end]
        },
    },
    {
        text: '上个月',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
            return [start, end]
        },
    },
    {
        text: '3个月前',
        value: () => {
            const end = new Date()
            const start = new Date()
            start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
            return [start, end]
        },
    },
])

// 获取全部电影订单数据
const getAllBoxOrder = async () => {
    const res = await getAllBoxOrdersByFilterService(filterParams.value)
    if (res.code === 0) {
        boxOrders.value = res.data
    }
}
// 点击查询包厢订单
const handleClickQueryByFilter = () => {
    getAllBoxOrder(filterParams.value)
}

// 查看一个包厢订单的详细信息
const handelClickOpenBoxOrderDetail = async (id) => {
    // 开弹窗
    dialogVisible_movie.value = true
    const res = await getBoxOrderInfoById(id)
    if (res.code === 0) {
        boxOrdersInfo.value = res.data
    }
}
// 点击刷新按钮
const handleClickRefresh = () => {
    refreshLoading.value = true
    getAllBoxOrder(filterParams.value)
    setTimeout(() => {
        refreshLoading.value = false
    }, 1000)
}

// 获取近七日的日期字符串
const timeRange = ref({
    begin: '',
    end: ''
})
var today = new Date(); // 当前日期
var startDate = new Date(today); // 开始日期
startDate.setDate(today.getDate() - 6);
// 格式化日期为 YYYY-MM-DD
const formatDate = (date) => {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
};
onMounted(() => {
    timeRange.value.begin = formatDate(startDate)
    timeRange.value.end = formatDate(today)
})
// 渲染近七日总订单
var orderDateList
var orderNumberList
const renderOrderTable = async () => {
    // 获取数据
    const res = await getAWeekOrderNumberService(timeRange.value)
    if (res.code === 0) {
        orderDateList = res.data.dateList
        orderNumberList = res.data.numberList
    }
    // 渲染
    let orderChart = echares.init(document.getElementById('totalOrders'))
    let options = {
        // 设置标题
        title: {
            text: '近七日订单量趋势',
            left: '10px', // 标题在左侧
            top: '3%',
        },
        tooltip: {
            trigger: 'item'
        },
        xAxis: {
            type: 'category',
            data: orderDateList
        },
        yAxis: {
            type: 'value'
        },
        series: [
            {
                data: orderNumberList,
                type: 'line',
                smooth: true
            }
        ]
    }
    orderChart.setOption(options)
}
// 渲染订单量分类统计
var categoryData = []
const renderOrderFenLei = async () => {
    const res = await getTodayOrderFenLeiCountService(timeRange.value.end)
    if (res.code === 0) {
        // categorySnack = res.data.snack
        // categoryMs = res.data.membership
        // categoryBox = res.data.box
        categoryData.push(res.data.snack)
        categoryData.push(res.data.membership)
        categoryData.push(res.data.box)
    }
    // 渲染
    let categoryChart = echares.init(document.querySelector('.rightContainer_top'))
    let options = {
        tooltip: {
            trigger: 'item'
        },
        legend: {
            top: '5%',
            left: 'center'
        },
        series: [
            {
                name: '今日订单量分类统计',
                type: 'pie',
                radius: ['40%', '70%'],
                avoidLabelOverlap: false,
                padAngle: 5,
                itemStyle: {
                    borderRadius: 10
                },
                label: {
                    show: false,
                    position: 'center'
                },
                emphasis: {
                    label: {
                        show: true,
                        fontSize: 15,
                        fontWeight: 'bold'
                    }
                },
                labelLine: {
                    show: false
                },
                data: categoryData
            }
        ]
    }
    categoryChart.setOption(options)

}
onMounted(() => {
    getAllBoxOrder()
    // 渲染图表
    renderOrderTable();
    renderOrderFenLei()
})

// vueUse
import { useTransition } from '@vueuse/core'
const heightStore = useHeightStore()
// 控制抽屉的开关
const drawerFlag = ref(false)
// 定义数据
const config_today_order = ref({
    headerTitle: '今日付款订单数',
    count: 100,
    description: '较昨日',
    incrementRate: -1.2
})
const config_today_money = ref({
    headerTitle: '今日订单总金额',
    count: 1000,
    description: '较昨日',
    incrementRate: 5.8
})
const config_today_refund = ref({
    headerTitle: '今日拒单量',
    count: 500,
    description: '较昨日',
    incrementRate: -3.4
})
// 三个盒子中的数据
// const config_today_order = ref(null)
// const config_today_money = ref(null)
// const config_today_refund = ref(null)
var todayOrder = 0
var todayMoney = 0
var todayRefund = 0
const getTodayData = async () => {
    // 先将原始配置设为空
    // config_today_money.value = {}
    // config_today_order.value = {}
    // config_today_refund.value = {}
    const res = await getTodayDataService()
    if (res.code === 0) {
        // 修改渲染的数据
        todayOrder = res.data.todayPayedOrderCount
        todayMoney = res.data.monthOrderTotalIncome
        todayRefund = res.data.monthRejectOrderCount
        config_today_order.value = {
            headerTitle: '今日付款订单数',
            count: todayOrder,
            description: '较昨日',
            incrementRate: -1.2
        }
        config_today_money.value = {
            headerTitle: '今日订单总金额',
            count: todayMoney,
            description: '较昨日',
            incrementRate: 5.8
        }
        config_today_refund.value = {
            headerTitle: '今日拒单量',
            count: todayRefund,
            description: '较昨日',
            incrementRate: -3.4
        }
    }
}
// 排行榜数据
const rankListData = ref([])
// 获取包厢下单排行榜top10数据
const getRankListData = async () => {
    const res = await getRankListDataService()
    if (res.code === 0) {
        // 由于是push操作，每次都要清除原来的数据后再进行操作
        rankListData.value = []
        // 后端传递的数据没有rank属性，但是是按照rank顺序来排列的，所以这里进行处理
        let idx = 1;
        for (let i = 0; i < res.data.length; i++) {
            res.data[i].rank = idx++
            rankListData.value.push(res.data[i])
        }
    }
}
// 查看排行榜
const handleGetRankList = () => {
    drawerFlag.value = true
    getRankListData()
}
// 评分数据
const rateValue = ref(4)
// 获取本月最受欢迎的影厅排行榜top5
const bestPopularBoxList = ref([])
const getBestPopularHallTop5 = async () => {
    const res = await getBestPopularHallTop5Service()
    if (res.code === 0) {
        bestPopularBoxList.value = res.data
    }
}
onMounted(() => {
    getBestPopularHallTop5()
    getTodayData()
})
// 搜索表单的数据
const queryData = ref({
    orderNumber: '',
    status: '',
    dateRange: ''
})
// 表格数据,这里表格还是假的，是直接复制过来的，没有换成订单表
const hallList = ref([])
// 弹窗控制
const dialogVisible_movie = ref(false)
const dialogVisible_snack = ref(false)
const dialogVisible_vip = ref(false)
// 服务评分，退款量， 今日订单数（较昨日增长），本月订单总金额（较上月增长）， 年度销售额统计（图表），月度类别销售额占比（票，零食，会员），本周最热店铺top5
</script>


<template>
    <el-scrollbar :height="heightStore.height.orderManageHeight">
        <div
            style="width: 100%; height: 100%; background-color: #fff;overflow: hidden;display: flex; flex-direction: column; justify-content: space-between;">
            <header class="title">订单统计</header>
            <div class="dataShow">
                <div class="leftContainer">
                    <section class="row">
                        <div class="bigCell">
                            <div class="bigCellTitle1">店铺等级评分</div>
                            <div class="bigCellContent1">
                                <el-rate v-model="rateValue" disabled show-score text-color="#ff9900"
                                    score-template="{value} 分" />
                            </div>
                        </div>
                        <div class="bigCell" @click="handleGetRankList">
                            <div class="bigCellTitle2">包厢下单排行榜 Top</div>
                            <div class="bigCellContent2">
                                <ul style="width: 100%; height: 100%;">
                                    <li></li>
                                    <li></li>
                                    <li></li>
                                </ul>
                            </div>
                        </div>
                        <div></div>
                    </section>
                    <section class="row">
                        <div class="dataBoxContainer">
                            <DataBox :myConfig="config_today_order">
                                <template #header_icon>
                                    <span
                                        style="display: block; width: 100%; height: 100%;text-align: center; line-height: 64px;border-radius: inherit; background-color: rgba(100, 171, 232, .1);">
                                        <svg t="1737208993059" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                            xmlns="http://www.w3.org/2000/svg" p-id="7154" width="32" height="32">
                                            <path
                                                d="M679.5 616c0-6.4-34.3-132.5-40.7-132.6l-233.1-6.7c-6.4 0-42.6 66.9-42.6 73.3l-27.8 89.9-25.2 42 10.4 35.2c-6.4 0-5.2 26.1-5.2 32.5l10.5 49.5c0 6.4 27.6 22.6 34 22.6l49.4 27 110.3 2c0 6.4 98.2 1.8 104.7 1.8l32-132.7c-0.1-6.3 23.3-103.8 23.3-103.8zM432.1 355.2c-0.1-6.9-2.6-15.7-10.2-26.3-22.8-32.4-145.7-67.4-122.9-138.4 15.4-47.9 102.5 28.2 122.4 1.1 14.6-19.8 16.9-93.4 73-93.4 27.8 0 38 68.3 61.6 62.3 57.6-14.8 147.5-19.1 110.4 49.9-26.7 49.8-52.7 73.3-52.7 106.1 0 6.4 3.4 12 1.1 15.9-23.9 42.1-145.6 33.6-182.7 22.8z m196.1 9.7c7.1 5.7 46.8 25.6 57.7 34.6 42.2 34.9 228.9 141.5 203.9 330C872.8 858 757.1 916.4 685.9 923L470 918c-178.2 0-287.9-40.7-287.9-212.1 0-152.4 155.9-294.8 197.8-324.3 84.8 48.5 214.9-4.7 248.3-16.7z"
                                                fill="#2075A8" p-id="7155"></path>
                                            <path
                                                d="M510.7 634.9h78.6c6.4 0 11.6-5.2 11.6-11.6v-9.4c0-6.4-5.2-11.6-11.6-11.6h-190c-6.4 0-11.6 5.2-11.6 11.6v9.4c0 6.4 5.2 11.6 11.6 11.6h78.6v65.2h-78.6c-6.4 0-11.6 5.2-11.6 11.6v9.4c0 6.4 5.2 11.6 11.6 11.6h78.6v86.1c0 6.4 5.2 11.7 11.7 11.7h9.5c3.1 0 6.1-1.2 8.3-3.4 2.2-2.2 3.4-5.2 3.4-8.3v-86.1h78.6c6.4 0 11.6-5.2 11.6-11.6v-9.4c0-6.4-5.2-11.6-11.6-11.6h-78.6v-65.2zM383.4 365.4c-0.1-6.9-2.6-15.7-10.2-26.3-22.8-32.4-96-117.8-72-141.4 24-23.6 84.7 34.4 108.7 10.8 24-23.6 27.8-95.1 55.7-95.1 27.8 0 55.6 95.1 75.5 84.3 19.9-10.8 147-57.1 77.5 37.9-33.3 45.6-35.7 70.3-35.7 103.1 0 6.4 0.3 11.5 1.1 15.9-99.8 27.5-163.4 21.7-200.6 10.8z m227 22.8c7.1 5.7 15.8 12.6 26.8 21.6 42.2 34.9 239.9 141.4 215.9 330-24 188.5-178.8 188.5-215.9 188.5H421.3c-178.2 0-287.9-40.7-287.9-212.1 0-152.4 189.9-294.8 231.8-324.3 84.8 48.5 211.9 8.2 245.2-3.7zM422.1 545.5l41.1 41.1c4.7 4.7 11.9 4.6 16.5 0l6.7-6.7c2.2-2.2 3.4-5.1 3.4-8.2 0-3.1-1.2-6.1-3.4-8.2l-41.1-41.1c-2.2-2.2-5.1-3.5-8.2-3.5-3.1 0-6.1 1.2-8.2 3.5l-6.7 6.7c-2.2 2.2-3.4 5.2-3.4 8.3-0.1 3 1.1 5.9 3.3 8.1z m123.2-23.2l-41.1 41.1c-2.2 2.2-3.5 5.1-3.5 8.2 0 3.1 1.2 6.1 3.4 8.2l6.7 6.7c2.2 2.2 5.2 3.4 8.3 3.4 3.1 0 6.1-1.2 8.2-3.4l41.1-41.1c4.7-4.7 4.6-11.9 0-16.5l-6.7-6.7c-2.2-2.2-5.2-3.4-8.2-3.4-3.1 0.1-6.1 1.3-8.2 3.5z m0 0"
                                                fill="#4EB3FF" p-id="7156"></path>
                                        </svg>
                                    </span>
                                </template>
                            </DataBox>
                        </div>
                        <div class="dataBoxContainer">
                            <DataBox :myConfig="config_today_money">
                                <template #header_icon>
                                    <span
                                        style="display: block; width: 100%; height: 100%;text-align: center; line-height: 64px;border-radius: inherit; background-color: rgba(245, 203, 43, .2);">
                                        <svg t="1737214968369" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                            xmlns="http://www.w3.org/2000/svg" p-id="8233" width="32" height="32">
                                            <path
                                                d="M755.2 934.4H268.8c-89.6 0-162.133333-72.533333-162.133333-162.133333V251.733333c0-89.6 72.533333-162.133333 162.133333-162.133333h486.4c89.6 0 162.133333 72.533333 162.133333 162.133333v520.533334c0 89.6-72.533333 162.133333-162.133333 162.133333zM268.8 140.8c-59.733333 0-110.933333 51.2-110.933333 110.933333v520.533334c0 59.733333 51.2 110.933333 110.933333 110.933333h486.4c59.733333 0 110.933333-51.2 110.933333-110.933333V251.733333c0-59.733333-51.2-110.933333-110.933333-110.933333H268.8z"
                                                fill="#6A3906" p-id="8234"></path>
                                            <path
                                                d="M699.733333 823.466667H324.266667c-59.733333 0-106.666667-46.933333-106.666667-106.666667V307.2c0-59.733333 46.933333-106.666667 106.666667-106.666667h375.466666c59.733333 0 106.666667 46.933333 106.666667 106.666667v409.6c0 59.733333-46.933333 106.666667-106.666667 106.666667z"
                                                fill="#F5CB2B" p-id="8235"></path>
                                            <path
                                                d="M738.133333 401.066667H285.866667c-12.8 0-25.6-12.8-25.6-25.6s12.8-25.6 25.6-25.6h452.266666c12.8 0 25.6 12.8 25.6 25.6 0 17.066667-8.533333 25.6-25.6 25.6zM584.533333 601.6h-298.666666c-12.8 0-25.6-12.8-25.6-25.6s12.8-25.6 25.6-25.6h298.666666c12.8 0 25.6 12.8 25.6 25.6s-12.8 25.6-25.6 25.6z"
                                                fill="#6A3906" p-id="8236"></path>
                                        </svg>
                                    </span>
                                </template>
                            </DataBox>
                        </div>
                        <div class="dataBoxContainer">
                            <DataBox :myConfig="config_today_refund">
                                <template #header_icon>
                                    <span
                                        style="display: block; width: 100%; height: 100%;text-align: center; line-height: 64px;border-radius: inherit; background-color: rgba(185, 244, 232, .3);">
                                        <svg t="1737215122774" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                            xmlns="http://www.w3.org/2000/svg" p-id="12230" width="32" height="32">
                                            <path
                                                d="M773.1 922.4h-570c-16.6 0-30-13.4-30-30v-640c0-16.6 13.4-30 30-30h570c16.6 0 30 13.4 30 30v640c0 16.6-13.4 30-30 30z"
                                                fill="#B9F4E8" p-id="12231"></path>
                                            <path
                                                d="M773.1 932.4h-570c-22.1 0-40-17.9-40-40v-640c0-22.1 17.9-40 40-40h570c22.1 0 40 17.9 40 40v640c0 22.1-17.9 40-40 40z m-570-700c-11 0-20 9-20 20v640c0 11 9 20 20 20h570c11 0 20-9 20-20v-640c0-11-9-20-20-20h-570z"
                                                fill="#20DAB4" p-id="12232"></path>
                                            <path
                                                d="M355.6 175.4v94c0 1.7-1.3 3-3 3s-3-1.3-3-3v-94c0-1.7 1.3-3 3-3 1.6 0 3 1.4 3 3z"
                                                fill="#40220F" p-id="12233"></path>
                                            <path
                                                d="M352.6 282.4c-7.2 0-13-5.8-13-13v-94c0-7.2 5.8-13 13-13s13 5.8 13 13v94c0 7.2-5.9 13-13 13z"
                                                fill="#20DAB4" p-id="12234"></path>
                                            <path
                                                d="M626.6 175.4v94c0 1.7-1.3 3-3 3s-3-1.3-3-3v-94c0-1.7 1.3-3 3-3s3 1.4 3 3z"
                                                fill="#40220F" p-id="12235"></path>
                                            <path
                                                d="M623.6 282.4c-7.2 0-13-5.8-13-13v-94c0-7.2 5.8-13 13-13s13 5.8 13 13v94c0 7.2-5.8 13-13 13z"
                                                fill="#20DAB4" p-id="12236"></path>
                                            <path
                                                d="M633.3 419.2h-294c-1.7 0-3-1.3-3-3s1.3-3 3-3h294c1.7 0 3 1.3 3 3s-1.3 3-3 3z"
                                                fill="#FFFFFF" p-id="12237"></path>
                                            <path
                                                d="M633.3 429.2h-294c-7.2 0-13-5.8-13-13s5.8-13 13-13h294c7.2 0 13 5.8 13 13s-5.8 13-13 13z"
                                                fill="#20DAB4" p-id="12238"></path>
                                            <path
                                                d="M635.1 572h-294c-1.7 0-3-1.3-3-3s1.3-3 3-3h294c1.7 0 3 1.3 3 3s-1.3 3-3 3z"
                                                fill="#FFFFFF" p-id="12239"></path>
                                            <path
                                                d="M635.1 582h-294c-7.2 0-13-5.8-13-13s5.8-13 13-13h294c7.2 0 13 5.8 13 13s-5.8 13-13 13z"
                                                fill="#20DAB4" p-id="12240"></path>
                                            <path
                                                d="M634.2 733.7h-294c-1.7 0-3-1.3-3-3s1.3-3 3-3h294c1.7 0 3 1.3 3 3s-1.3 3-3 3z"
                                                fill="#FFFFFF" p-id="12241"></path>
                                            <path
                                                d="M634.2 743.7h-294c-7.2 0-13-5.8-13-13s5.8-13 13-13h294c7.2 0 13 5.8 13 13s-5.8 13-13 13z"
                                                fill="#20DAB4" p-id="12242"></path>
                                            <path d="M802.1 812.7m-110 0a110 110 0 1 0 220 0 110 110 0 1 0-220 0Z"
                                                fill="#B9F4E8" p-id="12243"></path>
                                            <path
                                                d="M802.1 932.7c-66.2 0-120-53.8-120-120s53.8-120 120-120 120 53.8 120 120-53.8 120-120 120z m0-220c-55.1 0-100 44.9-100 100s44.9 100 100 100 100-44.9 100-100-44.9-100-100-100z"
                                                fill="#20DAB4" p-id="12244"></path>
                                            <path
                                                d="M762.5 855.4l-0.3-20 84.9-1.2c0.9 0 1.6-0.2 2-0.4v-34.1c-0.4-0.2-1-0.4-1.9-0.4l-84.7 1.2-0.3-20 84.9-1.2c12.1 0 22 8.7 22 19.3V835c0 10.6-9.8 19.3-21.9 19.3l-84.7 1.1z"
                                                fill="#20DAB4" p-id="12245"></path>
                                            <path
                                                d="M776 808.3l-28.5-18.2c-0.6-0.4-0.6-1.3 0-1.7l28.5-18.2c0.7-0.4 1.5 0.1 1.5 0.8v36.4c0.1 0.9-0.8 1.4-1.5 0.9z"
                                                fill="#20DAB4" p-id="12246"></path>
                                            <path
                                                d="M776.6 818.5c-2.1 0-4.1-0.6-5.9-1.7l-28.5-18.2c-3.2-2-5.1-5.5-5.1-9.3s1.9-7.2 5.1-9.3l28.5-18.2c3.4-2.2 7.7-2.3 11.2-0.4 3.5 1.9 5.7 5.6 5.7 9.6v36.4c0 4-2.2 7.7-5.7 9.6-1.7 1-3.5 1.5-5.3 1.5z m-11.8-29.2l2.8 1.8v-3.5l-2.8 1.7z"
                                                fill="#20DAB4" p-id="12247"></path>
                                            <path d="M762.3 845.4m-10 0a10 10 0 1 0 20 0 10 10 0 1 0-20 0Z"
                                                fill="#20DAB4" p-id="12248"></path>
                                        </svg>
                                    </span>
                                </template>
                            </DataBox>
                        </div>
                    </section>
                    <!-- echarts大图表,近七日总订单 -->
                    <section class="row">
                        <div class="table-data-box" id="totalOrders">

                        </div>
                    </section>
                </div>
                <div class="rightContainer">
                    <div class="rightContainer_top">
                        <!-- 月度销售额占比图表区域 -->

                    </div>
                    <!-- 影厅销量排行 -->
                    <div class="rightContainer_bottom">
                        <header>影厅订单量排行
                            <div class="circle"></div>
                        </header>
                        <main>
                            <ul style="width: 100%; height: 100%;">
                                <li v-for="item in bestPopularBoxList">
                                    <div class="prefix">
                                        <div class="avatarBox">
                                            <img :src="item.pic" alt="pic">
                                        </div>
                                    </div>
                                    <div class="center">
                                        <div>{{ item.address }}</div>
                                        <div>￥{{ item.income }}</div>
                                    </div>
                                    <div class="suffix">
                                        <div>
                                            <el-tag type="primary">月销量 {{ item.monthSalesVolume }}</el-tag>
                                        </div>
                                    </div>
                                </li>
                            </ul>
                        </main>
                    </div>
                </div>
            </div>
            <div class="tableShow">
                <div class="queryArea">
                    <el-form :inline="true" :model="filterParams" class="demo-form-inline">
                        <el-form-item label="订单号">
                            <el-input v-model="filterParams.ordersNumber" size="large" clearable></el-input>
                        </el-form-item>
                        <!-- <el-form-item label="所属影厅">
                            <el-input v-model="queryData.movieHall" size="large"></el-input>
                        </el-form-item> -->
                        <el-form-item label="支付状态">
                            <el-select size="large" v-model="filterParams.status" clearable>
                                <el-option label="待支付" value="0"></el-option>
                                <el-option label="已支付" value="1"></el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="订单状态">
                            <el-select size="large" v-model="filterParams.finished" clearable>
                                <el-option label="未完成" value="0"></el-option>
                                <el-option label="已完成" value="1"></el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item>
                            <el-date-picker v-model="filterParams.dateRange" type="daterange" unlink-panels
                                range-separator="到" start-placeholder="开始时间" end-placeholder="结束时间"
                                :shortcuts="shortcuts" size="large" value-format="x" />
                        </el-form-item>
                        <el-form-item>
                            <el-button type="primary" size="large" :icon="Search" circle
                                @click="handleClickQueryByFilter"></el-button>
                        </el-form-item>
                        <el-form-item style="margin-left: 20px;">
                            <div style="display: flex; justify-content: space-between;">
                                <el-button type="success" circle size="large" :icon="RefreshLeft"
                                    :loading="refreshLoading" @click="handleClickRefresh"></el-button>
                                <el-tooltip content="查看更多订单 -> 零食，会员等" placement="top-start">
                                    <el-button type="primary" circle size="large" :icon="More"
                                        @click="router.push('/orders/all')"></el-button>
                                </el-tooltip>
                            </div>
                        </el-form-item>
                    </el-form>
                </div>
                <main style="width: 100%; height: 500px;padding-left: 15px; padding-right: 15px;margin-bottom: 30px;">
                    <el-table :data="boxOrders" stripe style="width: 100%; font-size: 16px;"
                        v-if="boxOrders.length > 0">
                        <el-table-column type="index" width="70" />
                        <el-table-column prop="ordersNumber" label="订单号" min-width="160" />
                        <el-table-column prop="goodsName" label="商品名称" min-width="140" />
                        <el-table-column label="订单类型" prop="ordersType"></el-table-column>
                        <el-table-column label="审核状态" prop="checking">
                            <template #default="scope">
                                <span v-if="scope.row.checking == null"></span>
                                <span v-else-if="scope.row.checking === 0" style="color: red;">审核中</span>
                                <span v-else style="color: green;">已通过</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="price" label="订单金额" />
                        <el-table-column prop="status" label="支付状态">
                            <template #default="scope">
                                <span v-if="scope.row.status === 0" style="color: red;">待支付</span>
                                <span v-else style="color: green;">已支付</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="status" label="订单状态">
                            <template #default="scope">
                                <span v-if="scope.row.finished === 0" style="color: pink;">未完成</span>
                                <span v-else style="color: green;">已完成</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" min-width="200" />
                        <el-table-column label="操作" width="150" align="center">
                            <template #default="scope">
                                <el-button type="primary" :icon="InfoFilled" plain circle size="large"
                                    @click="handelClickOpenBoxOrderDetail(scope.row.id)"></el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <el-empty v-else description="暂无数据"></el-empty>
                </main>
            </div>
        </div>


        <!-- 抽屉组件 -->
        <el-drawer v-model="drawerFlag">
            <template #header>
                <h4 style="color: orange;">用户包厢预定排行榜</h4>
            </template>
            <template #default>
                <div>
                    <!-- 直接放一个排行榜组件 -->
                    <RankingList :data="rankListData"></RankingList>
                </div>
            </template>
            <template #footer>
                <div style="flex: auto">
                    <el-button @click="drawerFlag = false" type="primary">关闭</el-button>
                    <!-- <el-button type="primary" @click="confirmClick">confirm</el-button> -->
                </div>
            </template>
        </el-drawer>

        <!-- 弹窗组件-包厢订单详情 -->
        <el-dialog v-model="dialogVisible_movie" title="订单信息" width="1000" draggable="true">
            <div style="width: 100%; height: 600px; border-radius: 5px;">
                <!-- <div class="fistRow"></div> -->
                <!-- 第一行 -->
                <el-row style="height: 50px; padding-bottom: 10px;">
                    <el-col :span="12" style="display: flex;line-height: 50px; padding-left: 10px;font-size: 16px;">
                        <p>订单号：<span style="color: black;font-weight: 600;"> {{ boxOrdersInfo.ordersNumber }}</span></p>
                        <span style="display: block; margin-left: 15px;" class="el-tag-box">
                            <el-tag v-if="boxOrdersInfo.status === 0" type="warning">未支付</el-tag>
                            <el-tag v-else type="success">已支付</el-tag>
                        </span>
                    </el-col>
                    <el-col :span="12"
                        style="line-height: 50px; font-size: 16px;display: flex; justify-content: flex-end;padding-right: 15px;">
                        <p>下单时间： {{ boxOrdersInfo.createTime }}</p>
                    </el-col>
                </el-row>
                <!-- 第二大行，详细信息 -->
                <el-row
                    style="border: 1px dashed #ccc; border-radius: 5px; padding-left: 15px; padding-right: 15px; padding-top: 30px; padding-bottom: 30px;">
                    <el-col :span="24" style="height: 370px;">
                        <el-row style="height: 60px;line-height: 60px;font-size: 16px;">
                            <el-col :span="11" :offset="1">用户名:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ boxOrdersInfo.userName
                                }}</el-col>
                            <el-col :span="9" :offset="3">手机号:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ boxOrdersInfo.userPhone
                                || '无'
                                }}</el-col>
                        </el-row>
                        <el-row style="height: 60px; line-height: 60px; font-size: 16px;">
                            <el-col :span="23" :offset="1">预定时间: &nbsp;&nbsp;&nbsp; {{ boxOrdersInfo.startTime }}
                                &nbsp;&nbsp;
                                &nbsp;&nbsp;
                            </el-col>
                        </el-row>
                        <el-row style="height: 60px; line-height: 60px; font-size: 16px;">
                            <el-col :span="23" :offset="1">
                                所属影厅: &nbsp;&nbsp;&nbsp;&nbsp;{{ boxOrdersInfo.hallAddress }}
                            </el-col>
                        </el-row>
                        <el-row
                            style="height: 60px; line-height: 60px; font-size: 16px;text-wrap: none; overflow: hidden;background-color: rgba(253, 246, 236, .3);margin-top: 10px;">
                            <el-col :span="2" :offset="1" class="el-tag-box">
                                <el-tag type="warning">备注</el-tag>
                            </el-col>
                            <el-col :span="21">
                                &nbsp;&nbsp;&nbsp;{{ boxOrdersInfo.remark }}
                            </el-col>
                        </el-row>
                        <el-row style="height: 120px; font-size: 16px; margin-top: 20px;">
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="2" :offset="1">影片信息:&nbsp;</el-col>
                                <el-col :span="21"> &nbsp;&nbsp;&nbsp;{{ boxOrdersInfo.movieName || '自选' }}</el-col>
                            </el-row>
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="2" :offset="1">包厢信息:&nbsp;</el-col>
                                <el-col :span="21" class="el-tag-box"> &nbsp;&nbsp; <el-tag type="success"
                                        style="margin-right: 20px;">{{ boxOrdersInfo.span }} 小时</el-tag> {{
                                            boxOrdersInfo.boxName }}</el-col>
                            </el-row>
                        </el-row>
                    </el-col>
                </el-row>
                <!-- 第三大行，费用 -->
                <el-row style="border: 1px dashed #ccc; border-radius: 5px; border-top: none;">
                    <el-col :span="2" :offset="1"
                        style="font-size: 16px; line-height: 60px; padding-left: 10px;">费用</el-col>
                    <el-col :span="21" style="height: 110px; font-size: 16px; line-height: 60px; padding-left: 10px;">
                        <el-row>实付价格 &nbsp; <span style="color: red;">￥ {{ boxOrdersInfo.price }}</span> <span
                                style="margin-left: 20px; color: pink;" v-if="boxOrdersInfo.amount">会员优惠前总价： ￥{{
                                    boxOrdersInfo.amount }}</span> </el-row>
                        <el-row>
                            <el-col :span="5">支付渠道: &nbsp;&nbsp;{{ boxOrdersInfo.payChannel }}</el-col>
                            <el-col :span="8" :offset="8">支付时间: &nbsp;&nbsp;{{ boxOrdersInfo.payTime }}</el-col>
                        </el-row>
                    </el-col>
                </el-row>
            </div>
            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible_movie = false" type="primary" plain size="large">返回</el-button>
                </div>
            </template>
        </el-dialog>

        <!-- 弹窗组件-零食订单详情 -->
        <el-dialog v-model="dialogVisible_snack" title="订单信息" width="1000" draggable="true">
            <div style="width: 100%; height: 600px; border-radius: 5px;">
                <!-- <div class="fistRow"></div> -->
                <!-- 第一行 -->
                <el-row style="height: 50px; padding-bottom: 10px;">
                    <el-col :span="12" style="display: flex;line-height: 50px; padding-left: 10px;font-size: 16px;">
                        <p>订单号：<span style="color: black;font-weight: 600;"> 154389182973823</span></p>
                        <span style="display: block; margin-left: 15px;" class="el-tag-box">
                            <el-tag>已完成</el-tag>
                        </span>
                    </el-col>
                    <el-col :span="12"
                        style="line-height: 50px; font-size: 16px;display: flex; justify-content: flex-end;padding-right: 15px;">
                        <p>下单时间： 2025-01-12</p>
                    </el-col>
                </el-row>
                <!-- 第二大行，详细信息 -->
                <el-row
                    style="border: 1px dashed #ccc; border-radius: 5px; padding-left: 15px; padding-right: 15px; padding-top: 30px; padding-bottom: 30px;">
                    <el-col :span="24" style="height: 370px;">
                        <el-row style="height: 60px;line-height: 60px;font-size: 16px;">
                            <el-col :span="11" :offset="1">用户名:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Joyau</el-col>
                            <el-col :span="9" :offset="3">手机号:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 13566543245</el-col>
                        </el-row>
                        <el-row style="height: 60px; line-height: 60px; font-size: 16px;">
                            <el-col :span="23" :offset="1">预定时间: &nbsp;&nbsp;&nbsp; 2024-11-07 &nbsp;&nbsp;到&nbsp;&nbsp;
                                2024-11-08</el-col>
                        </el-row>
                        <el-row style="height: 60px; line-height: 60px; font-size: 16px;">
                            <el-col :span="23" :offset="1">
                                所属影厅: &nbsp;&nbsp;&nbsp;&nbsp;江西省南昌市青山湖万达店
                            </el-col>
                        </el-row>
                        <el-row
                            style="height: 60px; line-height: 60px; font-size: 16px;text-wrap: none; overflow: hidden;background-color: rgba(253, 246, 236, .3);margin-top: 10px;">
                            <el-col :span="2" :offset="1" class="el-tag-box">
                                <el-tag type="warning">备注</el-tag>
                            </el-col>
                            <el-col :span="21">
                                &nbsp;&nbsp;&nbsp;123456
                            </el-col>
                        </el-row>
                        <el-row style="height: 120px; font-size: 16px; margin-top: 20px;">
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="2" :offset="1">影片信息:&nbsp;</el-col>
                                <el-col :span="21"> &nbsp;&nbsp;&nbsp;自选</el-col>
                            </el-row>
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="2" :offset="1">包厢信息:&nbsp;</el-col>
                                <el-col :span="21" class="el-tag-box"> &nbsp;&nbsp; <el-tag type="success"
                                        style="margin-right: 20px;">大包</el-tag> 梦幻星空包厢</el-col>
                            </el-row>
                        </el-row>
                    </el-col>
                </el-row>
                <!-- 第三大行，费用 -->
                <el-row style="border: 1px dashed #ccc; border-radius: 5px; border-top: none;">
                    <el-col :span="2" :offset="1"
                        style="font-size: 16px; line-height: 60px; padding-left: 10px;">费用</el-col>
                    <el-col :span="21" style="height: 110px; font-size: 16px; line-height: 60px; padding-left: 10px;">
                        <el-row>合计： &nbsp; <span style="color: red;">￥ 81.99</span></el-row>
                        <el-row>
                            <el-col :span="5">支付渠道: &nbsp;&nbsp;支付宝支付</el-col>
                            <el-col :span="8" :offset="8">支付时间: &nbsp;&nbsp;2024-11-08 15:53:44</el-col>
                        </el-row>
                    </el-col>
                </el-row>
            </div>
            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible_snack = false" type="primary" plain size="large">返回</el-button>
                </div>
            </template>
        </el-dialog>

    </el-scrollbar>
</template>

<style scoped>
:deep(.vertical-text) {
    /* 竖向文字样式 */
    writing-mode: vertical-rl;
    text-orientation: upright;
}

.fistRow {
    width: 100%;
    height: 50px;
    border: 1px solid black;
    border-radius: inherit;
}

/**修改弹窗组件默认样式 */
:deep(.el-tag-box .el-tag) {
    width: 62px;
    font-size: 16px;
    height: 44px;
}

:deep(.el-dialog__title) {
    font-size: 16px;
    font-weight: 550;
}

/**修改评分组件的默认样式 */
:deep(.el-tag) {
    width: 120px;
    font-size: 16px;
    height: 30px;
    padding: 5px 10px 5px 10px;
    border-radius: 7px;
}

:deep(.el-rate .el-rate__icon) {
    font-size: 50px;
}

:deep(.el-rate__text) {
    font-size: 30px;
}

/**elementPlus的输入框样式 */
.demo-form-inline .el-input {
    --el-input-width: 250px;
    /* --el-input-height: 40px; */
}

.demo-form-inline .el-select {
    --el-select-width: 220px;
    /* --el-select-height: 40px; */
}

* {
    user-select: none;
}

.dataShow,
.tableShow {
    width: 100%;
    /* border: 1px solid black; */
    border-radius: 5px;
}

.tableShow {
    margin-top: 20px;
}

.dataShow {
    display: flex;
    padding-left: 15px;
    padding-right: 15px;
}

.dataShow .leftContainer,
.dataShow .rightContainer {
    height: 800px;
}

.dataShow .leftContainer {
    flex: 5;
    margin-right: 15px;
    border-radius: inherit;
    /* background-color: rgba(200, 28, 56, .1); */
    display: flex;
    flex-direction: column;
    justify-content: space-between;
}

.leftContainer .row {
    /* border: 1px solid red; */
    border-radius: inherit;
}

.leftContainer .row:nth-child(1) {
    flex: 2;
    display: flex;
    justify-content: space-between;
    margin-bottom: 20px;
}

.leftContainer .row:nth-child(2) {
    flex: 2;
    display: flex;
    justify-content: space-between;
}

.leftContainer .row:nth-child(2) .dataBoxContainer:nth-child(1),
.leftContainer .row:nth-child(2) .dataBoxContainer:nth-child(2) {
    margin-right: 15px;
}

.leftContainer .row:nth-child(2) .dataBoxContainer:nth-child(1),
.leftContainer .row:nth-child(2) .dataBoxContainer:nth-child(2),
.leftContainer .row:nth-child(2) .dataBoxContainer:nth-child(3) {
    flex: 1;
    border-radius: inherit;
}

.leftContainer .row:nth-child(3) {
    flex: 6;
    margin-top: 15px;
    border: 1px solid rgb(173, 172, 172);
}

.leftContainer .row .bigCell {
    flex: 1;
    border-radius: inherit;
    /* border: 1px solid skyblue; */
    cursor: pointer;
    transition: all .5s;
}

.leftContainer .row .bigCell:hover {
    box-shadow: rgba(0, 0, 0, 0.07) 0px 1px 1px, rgba(0, 0, 0, 0.07) 0px 2px 2px, rgba(0, 0, 0, 0.07) 0px 4px 4px, rgba(0, 0, 0, 0.07) 0px 8px 8px, rgba(0, 0, 0, 0.07) 0px 16px 16px;
}

.leftContainer .row .bigCell:nth-child(1) {
    margin-right: 15px;
    /* background-color: rgb(69, 255, 188); */
    background-color: rgba(145, 204, 117, .7);
    border-radius: 10px;
}

.leftContainer .row .bigCell:nth-child(2) {
    background-color: rgba(250, 200, 88, .7);
    border-radius: 10px;
}

.bigCell .bigCellContent1 {
    /* border: 1px solid red; */
    padding-left: 40px;
    margin-top: 30px;
}

.bigCell .bigCellContent2 {
    width: 180px;
    height: 80px;
    /* border: 1px solid red; */
    margin-left: 50%;
    transform: translateX(-50%);
    margin-top: 30px;
}

.bigCell .bigCellTitle1,
.bigCell .bigCellTitle2 {
    /* border: 1px solid red; */
    padding-top: 10px;
    padding-left: 50px;
    font-size: 20px;
    color: #fff;
}

.bigCell .bigCellContent2 ul {
    display: flex;
    justify-content: space-between;
    align-items: flex-end;
}

.bigCell .bigCellContent2 ul li {
    list-style: none;
    width: 50px;
    /* background-color: pink; */
    /* background-color: #c0e2ff; */
    background-color: rgb(126, 211, 244);
    height: 30px;
    border-radius: 5px 5px 0 0;
}

.bigCell .bigCellContent2 ul li:nth-child(1) {
    animation: li1 1.1s forwards;
}

.bigCell .bigCellContent2 ul li:nth-child(2) {
    animation: li2 1.3s forwards;
}

.bigCell .bigCellContent2 ul li:nth-child(3) {
    animation: li3 1.5s forwards;
}

@keyframes li1 {
    from {
        height: 0px;
    }

    to {
        height: 40px;
    }
}

@keyframes li2 {
    from {
        height: 0px;
    }

    to {
        height: 54px;
    }
}

@keyframes li3 {
    from {
        height: 0px;
    }

    to {
        height: 70px;
    }
}

.leftContainer .row .table-data-box {
    width: 100%;
    height: 100%;
    border-radius: inherit;
    /* border: 1px solid red; */
}

.dataShow .rightContainer {
    flex: 3;
    border-radius: inherit;
    /* background-color: rgba(16, 205, 82,.1); */
    display: flex;
    flex-direction: column;
    justify-content: space-between;
}

.dataShow .rightContainer .rightContainer_top {
    margin-bottom: 15px;
    flex: 2;
    border: 1px solid rgb(173, 172, 172);
    border-radius: inherit;
}

.dataShow .rightContainer .rightContainer_bottom {
    flex: 3;
    border: 1px solid rgb(173, 172, 172);
    border-radius: inherit;
}

.rightContainer .rightContainer_bottom header {
    /* border: 1px solid purple; */
    width: 100%;
    height: 50px;
    padding-top: 15px;
    padding-left: 55px;
    color: black;
    font-weight: 600;
    text-align: left;
    position: relative;
}

.rightContainer .rightContainer_bottom .circle {
    position: absolute;
    width: 12px;
    height: 12px;
    background-color: rgb(92, 123, 217);
    border-radius: 50%;
    top: 21px;
    left: 35px;
}

.rightContainer .rightContainer_bottom main {
    /* border: 1px solid red; */
    padding: 20px;
    padding-top: 0;
    padding-bottom: 0;
}

.rightContainer .rightContainer_bottom main ul li {
    list-style: none;
    width: 100%;
    height: 70px;
    /* background-color: pink; */
    /* background-color: rgba(238, 102, 102, .3); */
    /* background-color: #AEFFC8; */
    /* background-color: rgba(125, 244, 161, .3); */
    /* border: 1px solid #ccc; */
    border-radius: 5px;
    margin-bottom: 14px;
    transition: all .5s;
    display: flex;
    justify-content: space-between;
}

.rightContainer .rightContainer_bottom main ul li .prefix {
    position: relative;
    flex: 2;
    /* border: 1px solid gold; */
}

.rightContainer .rightContainer_bottom main ul li .prefix .avatarBox {
    position: absolute;
    width: 100px;
    height: 60px;
    top: 4px;
    /* right: 38px; */
    left: 10px;
    background-color: #fff;
    border-radius: 8px;
    border: 1px solid #ccc;
}

.rightContainer .rightContainer_bottom main ul li .prefix .avatarBox img {
    width: 100%;
    height: 100%;
    border-radius: inherit;
}

.rightContainer .rightContainer_bottom main ul li .center {
    flex: 5;
    /* border: 1px solid rebeccapurple; */
}

.rightContainer .rightContainer_bottom main ul li .center div:nth-child(1) {
    height: 45%;
    /* border: 1px solid red; */
    font-size: 15px;
    padding-left: 20px;
    color: black;
    padding-top: 8px;
    overflow: hidden;
}

.rightContainer .rightContainer_bottom main ul li .center div:nth-child(2) {
    height: 55%;
    /* border: 1px solid red; */
    padding-left: 20px;
    font-size: 16px;
    color: #585555;
    padding-top: 2px;
}

.rightContainer .rightContainer_bottom main ul li .suffix {
    flex: 3;
    /* border: 1px solid palegoldenrod; */
}

.rightContainer .rightContainer_bottom main ul li .suffix div {
    padding-top: 23px;
    margin-left: 50%;
    transform: translateX(-70%);
}

.rightContainer .rightContainer_bottom main ul li:hover {
    box-shadow: rgba(0, 0, 0, 0.07) 0px 1px 1px, rgba(0, 0, 0, 0.07) 0px 2px 2px, rgba(0, 0, 0, 0.07) 0px 4px 4px, rgba(0, 0, 0, 0.07) 0px 8px 8px, rgba(0, 0, 0, 0.07) 0px 16px 16px;
    cursor: pointer;
}

.title {
    padding-left: 15px;
    padding-top: 5px;
    font-size: 18px;
    font-weight: 700;
    text-align: left;
    margin-bottom: 10px;
}

.tableShow {
    border: 1px solid #ccc;
    margin-top: 30px;
    width: 98%;
    margin-left: 15px;
    margin-right: 15px;
}

.tableShow .queryArea {
    width: 100%;
    height: 80px;
    border-radius: inherit;
    /* background-color: rgba(38, 118, 224, .1); */
    margin-top: 15px;
    padding-left: 15px;
    padding-right: 15px;
}
</style>