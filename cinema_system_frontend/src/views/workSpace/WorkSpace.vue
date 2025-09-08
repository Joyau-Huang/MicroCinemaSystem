<script setup>
import { ref, onMounted, watch } from 'vue'
import { Warning, ArrowUp, ArrowDown, View, Check, Close, CopyDocument, Refresh } from '@element-plus/icons-vue'
import StatisticBox from '@/views/workSpace/components/StatisticBox.vue'
import { getWorkSpaceDataService } from '@/api/orderService.js'
import { getAllCheckInfoService, checkApproveService, checkPassService, getALlAppealService, finishAppealService } from '@/api/infoSubmit.js'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
const router = useRouter()
// 审核管理
const reason = ref('')
// 获取当前时间
const currentDate = ref('')
const getCurrentDate = () => {
  // 创建一个 Date 对象，它会自动获取当前的日期和时间
  const currentDate = new Date();
  const year = currentDate.getFullYear();
  // 获取月份，注意 getMonth() 方法返回的月份是从 0 开始计数的，所以要加 1
  const month = String(currentDate.getMonth() + 1).padStart(2, '0');
  const day = String(currentDate.getDate()).padStart(2, '0');
  return `${year}年${month}月${day}日`;
}
const pageData = ref({})  // 数据统计部分的全部数据
const getPageData = async () => {
  const res = await getWorkSpaceDataService()
  if (res.code === 0) {
    pageData.value = res.data
  }
}
onMounted(() => {
  getPageData()
  currentDate.value = getCurrentDate()
})
// vueUse
import { useTransition } from '@vueuse/core'
// 动态变化的数据,今日营收
const source_todayIncome = ref(0)
let outputValue = useTransition(source_todayIncome, {
  duration: 1500,
})
source_todayIncome.value = pageData.value.todayTotalIncome

// 选择器数据
const orderOptions = ref(['审核处理', '申诉处理'])
const orderOptionsSelect = ref('审核处理')
const isAppeal = ref(false)  // 用于控制当前是否展示用户申诉
watch(orderOptionsSelect, (n, o) => {
  isAppeal.value = !isAppeal.value
})

// 获取全部未处理的审核信息
const checkList = ref([])
const appealList = ref([])
const getAllCheckInfo = async () => {
  const res1 = await getAllCheckInfoService()
  if (res1.code === 0) {
    checkList.value = res1.data
  }
}
// 查询全部申诉
const getAllAppeal = async () => {
  const res = await getALlAppealService()
  if (res.code === 0) {
    appealList.value = res.data
  }
}
// 查看一个审核的详情
const drawer = ref(false)
const currentCheckDetail = ref({})
const handleShowCheckDetail = (item) => {
  drawer.value = true
  currentCheckDetail.value = item
}
// 审核通过
const checkApprove = async (itemId) => {
  console.log('itemid', itemId);
  const res = await checkApproveService({
    id: itemId,
    saId: userStore.userInfo.id
  })
  if (res.code === 0) {
    ElMessage.success('操作成功')
    getAllCheckInfo()
  }
}
// 审核驳回
const checkPass = async (id) => {
  if (reason.value == null || reason.value == '') {
    ElMessage.info('请填写批注')
    return;
  }
  const res = await checkPassService({ id: id, saId: userStore.userInfo.id, reason: reason.value })
  if (res.code === 0) {
    ElMessage.success('操作成功')
    reason.value = ''
    getAllCheckInfo()
  }
}
// 未处理任务总数
const taskNumber = ref(0)
onMounted(() => {
  getAllCheckInfo()
  getAllAppeal()
})
// 对任务进行监听，以精确计算当前任务数量
// 监听两个列表的变化
watch([checkList, appealList], () => {
  taskNumber.value = checkList.value.length + appealList.value.length;
});
// 点击展开申诉管理
const isExpand = ref(false)  // 用于表示当前申诉是否被展开
const handleClickShowAppeal = () => {
  let todayData = document.getElementById('todayData')
  let orderData = document.getElementById('orderData')
  let srcData = document.getElementById('srcData')
  srcData.style.display = 'none'
  orderData.style.display = 'none'
  todayData.style.display = 'none'
  isExpand.value = true
  // 在展开的时候，获取一下审核和申诉的全部信息
  getAllCheckInfo()
  getAllAppeal()
  taskNumber.value = checkList.value.length + appealList.value.length
}
// 刷新
const refreshLoading = ref(false)
const refresh = () => {
  refreshLoading.value = true
  getAllCheckInfo()
  getAllAppeal()
  taskNumber.value = checkList.value.length + appealList.value.length
  setTimeout(() => {
    refreshLoading.value = false
    ElMessage.success('刷新成功')
  }, 1000)
}
// 点击收起申诉
const handleClickHideAppeal = () => {
  let todayData = document.getElementById('todayData')
  let orderData = document.getElementById('orderData')
  let srcData = document.getElementById('srcData')
  srcData.style.display = 'block'
  orderData.style.display = 'block'
  todayData.style.display = 'block'
  isExpand.value = false
}
// 复制昵称,这里需要使用剪贴板api
const copyNickname = async(nickname) => {
  try {
    await navigator.clipboard.writeText(nickname)
    ElMessage.success(nickname)
  }catch{
    ElMessage.info('复制失败')
  }
}
// 点击申诉已完成
const finishAppeal = (id) => {
  ElMessageBox.confirm(
    '你确认要将该申诉置为已完成吗？为了保证良好的用户体验，请您在确保已经完成该申诉的处理后再执行此操作，是否继续',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    const res = await finishAppealService(id)
    if (res.code === 0) {
      ElMessage.success('操作成功')
      getAllAppeal()
    }
  }).catch(() => { })
}
// 展示一个申诉的详细信息
const currentAppeal = ref({})
const handleShowAppealDetail = (item) => {
    drawer.value = true
    currentAppeal.value = item
}
</script>

<template>
  <div style="width: 100%; height: 100%;background-color: #ebebeb;overflow: hidden;" id="container">
    <!-- 今日数据 -->
    <div class="todayData" id="todayData">
      <p class="todayDataHeader">
        今日数据
        <span>{{ currentDate }}</span>
        <span class="todayDataDetail routerSpan" @click="router.push('/dataStatistics')">详细数据 &gt;</span>
      </p>
      <section>
        <!-- 今日营收 -->
        <div class="todayContainer">
          <el-statistic prefix="￥" :value="pageData.todayTotalIncome" class="todayDataStatisticsCom">
            <template #title>
              <div style="display: inline-flex; align-items: center; font-size: 16px; font-weight: 500; color: black;">
                今日营收
                <el-tooltip effect="dark" content="今日总营业额😃" placement="top">
                  <el-icon style="margin-left: 4px" :size="12">
                    <Warning />
                  </el-icon>
                </el-tooltip>
              </div>
            </template>
          </el-statistic>
        </div>
        <!-- 今日总订单量 -->
        <!-- <div class="todayContainer">
          <el-statistic prefix="￥" :value="source_todayIncome" class="todayDataStatisticsCom">
          <template #title>
            <div style="display: inline-flex; align-items: center; font-size: 16px; font-weight: 500; color: black;">
              今日订单
              <el-tooltip
                effect="dark"
                content="今日总订单数量🎯"
                placement="top"
              >
                <el-icon style="margin-left: 4px" :size="12">
                  <Warning />
                </el-icon>
              </el-tooltip>
            </div>
          </template>
          </el-statistic>
        </div> -->
        <!--今日付款订单量-->
        <div class="todayContainer">
          <el-statistic prefix="￥" :value="pageData.todayPayOrder" class="todayDataStatisticsCom">
            <template #title>
              <div style="display: inline-flex; align-items: center; font-size: 16px; font-weight: 500; color: black;">
                今日付款订单量
                <el-tooltip effect="dark" content="今日实际已支付订单数量🚩" placement="top">
                  <el-icon style="margin-left: 4px" :size="12">
                    <Warning />
                  </el-icon>
                </el-tooltip>
              </div>
            </template>
          </el-statistic>
        </div>
        <!--今日新增用户数-->
        <div class="todayContainer">
          <el-statistic prefix="￥" :value="pageData.userCount" class="todayDataStatisticsCom">
            <template #title>
              <div style="display: inline-flex; align-items: center; font-size: 16px; font-weight: 500; color: black;">
                今日新增用户
                <el-tooltip effect="dark" content="今日新增用户总数👍" placement="top">
                  <el-icon style="margin-left: 4px" :size="12">
                    <Warning />
                  </el-icon>
                </el-tooltip>
              </div>
            </template>
          </el-statistic>
        </div>
      </section>
    </div>
    <!-- 订单管理 -->
    <div class="orderData" id="orderData">
      <p class="orderDataHeader">
        订单管理
        <span>{{ currentDate }}</span>
        <span class="orderDataDetail routerSpan" @click="router.push('/orders')">详细数据 &gt;</span>
      </p>
      <div class="orderDataContainer">
        <!-- 待接单 -->
        <StatisticBox :number="pageData.orderNotReceive" style="float: left; margin-right: 50px;">
          <template #descriptionIcon>
            <div>
              <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                <path
                  d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                  fill="#2c2c2c" p-id="4323"></path>
                <path
                  d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                  fill="#2c2c2c" p-id="4324"></path>
                <path
                  d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                  fill="#2c2c2c" p-id="4325"></path>
                <path
                  d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                  fill="#2c2c2c" p-id="4326"></path>
                <path
                  d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                  fill="#2c2c2c" p-id="4327"></path>
              </svg>
            </div>
            <p>待接单</p>
          </template>
        </StatisticBox>
        <!-- 已接单 -->
        <StatisticBox style="float: left; margin-right: 50px;" :number="pageData.orderIsReceive">
          <template #descriptionIcon>
            <div>
              <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                <path
                  d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                  fill="#2c2c2c" p-id="4323"></path>
                <path
                  d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                  fill="#2c2c2c" p-id="4324"></path>
                <path
                  d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                  fill="#2c2c2c" p-id="4325"></path>
                <path
                  d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                  fill="#2c2c2c" p-id="4326"></path>
                <path
                  d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                  fill="#2c2c2c" p-id="4327"></path>
              </svg>
            </div>
            <p>已接单</p>
          </template>
        </StatisticBox>
        <!-- 会员订单量 -->
        <StatisticBox style="float: left; margin-right: 50px;" :number="pageData.msOrderCount">
          <template #descriptionIcon>
            <div>
              <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                <path
                  d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                  fill="#2c2c2c" p-id="4323"></path>
                <path
                  d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                  fill="#2c2c2c" p-id="4324"></path>
                <path
                  d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                  fill="#2c2c2c" p-id="4325"></path>
                <path
                  d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                  fill="#2c2c2c" p-id="4326"></path>
                <path
                  d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                  fill="#2c2c2c" p-id="4327"></path>
              </svg>
            </div>
            <p>会员订单数</p>
          </template>
        </StatisticBox>
        <!-- 零食订单数 -->
        <StatisticBox style="float: left; margin-right: 50px;" :number="pageData.snackOrderCount">
          <template #descriptionIcon>
            <div>
              <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                <path
                  d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                  fill="#2c2c2c" p-id="4323"></path>
                <path
                  d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                  fill="#2c2c2c" p-id="4324"></path>
                <path
                  d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                  fill="#2c2c2c" p-id="4325"></path>
                <path
                  d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                  fill="#2c2c2c" p-id="4326"></path>
                <path
                  d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                  fill="#2c2c2c" p-id="4327"></path>
              </svg>
            </div>
            <p>零食订单数</p>
          </template>
        </StatisticBox>
        <!-- <StatisticBox></StatisticBox> -->
      </div>
    </div>
    <!-- 资源总览,css直接复用订单管理的 -->
    <div id="srcData">
      <div class="resourcesPreview">
        <!-- 左边 -->
        <div class="movieHallBox">
          <div class="commonHeader">
            <div class="commonHeaderLeft">
              <div>影厅总览</div>
            </div>
            <div class="commonHeaderRight">
              <div style="cursor: pointer;" class="routerSpan" @click="router.push('/cinema')">影厅管理&gt;</div>
            </div>
          </div>
          <div class="movieHallDataContainer">
            <!-- 今日新增影厅数 -->
            <StatisticBox style="margin-right: 30px;" :number="pageData.hallAdd">
              <template #descriptionIcon>
                <div>
                  <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                    xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                    <path
                      d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                      fill="#2c2c2c" p-id="4323"></path>
                    <path
                      d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                      fill="#2c2c2c" p-id="4324"></path>
                    <path
                      d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                      fill="#2c2c2c" p-id="4325"></path>
                    <path
                      d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                      fill="#2c2c2c" p-id="4326"></path>
                    <path
                      d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                      fill="#2c2c2c" p-id="4327"></path>
                  </svg>
                </div>
                <p>今日新增</p>
              </template>
            </StatisticBox>
            <!-- 当前影厅总数 -->
            <StatisticBox style="margin-right: 40px;" :number="pageData.hallTotal">
              <template #descriptionIcon>
                <div>
                  <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                    xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                    <path
                      d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                      fill="#2c2c2c" p-id="4323"></path>
                    <path
                      d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                      fill="#2c2c2c" p-id="4324"></path>
                    <path
                      d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                      fill="#2c2c2c" p-id="4325"></path>
                    <path
                      d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                      fill="#2c2c2c" p-id="4326"></path>
                    <path
                      d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                      fill="#2c2c2c" p-id="4327"></path>
                  </svg>
                </div>
                <p>当前可用</p>
              </template>
            </StatisticBox>
            <div class="addBox">
              <div class="addBoxIcon">
                <div>
                  <svg t="1737099150372" class="icon" viewBox="0 0 1024 1024" version="1.1"
                    xmlns="http://www.w3.org/2000/svg" p-id="5505" width="28" height="28">
                    <path
                      d="M512 958.016611c-119.648434 0-232.1288-46.367961-316.736783-130.559656-84.640667-84.255342-131.263217-196.255772-131.263217-315.455235 0-119.168499 46.624271-231.199892 131.232254-315.424271 84.607983-84.191695 197.088348-130.559656 316.736783-130.559656s232.1288 46.367961 316.704099 130.559656c84.67163 84.224378 131.263217 196.255772 131.263217 315.391587 0.032684 119.199462-46.591587 231.232576-131.263217 315.455235C744.1288 911.615966 631.648434 958.016611 512 958.016611zM512 129.983389c-102.623626 0-199.071738 39.743475-271.583282 111.936783-72.480581 72.12794-112.416718 168.063432-112.416718 270.079828s39.903454 197.951888 112.384034 270.047144c72.511544 72.191587 168.959656 111.936783 271.583282 111.936783 102.592662 0 199.071738-39.743475 271.583282-111.936783 72.480581-72.160624 112.416718-168.063432 112.384034-270.079828 0-102.016396-39.903454-197.919204-112.384034-270.016181C711.071738 169.759548 614.592662 129.983389 512 129.983389z"
                      fill="#2c2c2c" p-id="5506"></path>
                    <path
                      d="M736.00086 480.00086 544.00086 480.00086 544.00086 288.00086c0-17.664722-14.336138-32.00086-32.00086-32.00086s-32.00086 14.336138-32.00086 32.00086l0 192L288.00086 480.00086c-17.664722 0-32.00086 14.336138-32.00086 32.00086s14.336138 32.00086 32.00086 32.00086l192 0 0 192c0 17.695686 14.336138 32.00086 32.00086 32.00086s32.00086-14.303454 32.00086-32.00086L544.00258 544.00086l192 0c17.695686 0 32.00086-14.336138 32.00086-32.00086S753.696546 480.00086 736.00086 480.00086z"
                      fill="#2c2c2c" p-id="5507"></path>
                  </svg>
                </div>
              </div>
              <div class="addBoxTitle" @click="router.push('/cinema/add')">
                我有新店
              </div>
            </div>
          </div>
        </div>
        <!-- 右边 -->
        <div class="movieBox">
          <div class="commonHeader">
            <div class="commonHeaderLeft">
              <div>影片总览</div>
            </div>
            <div class="commonHeaderRight">
              <div style="cursor: pointer;" class="routerSpan" @click="router.push('/movie')">影片管理&gt;</div>
            </div>
          </div>
          <div class="movieHallDataContainer">
            <!-- 当前电影资源数 -->
            <StatisticBox style="margin-right: 100px;" :number="pageData.totalMovie">
              <template #descriptionIcon>
                <div>
                  <svg t="1737094963375" class="icon" viewBox="0 0 1024 1024" version="1.1"
                    xmlns="http://www.w3.org/2000/svg" p-id="4322" width="42" height="42">
                    <path
                      d="M298.66496 298.66496a21.33504 21.33504 0 0 1 21.33504-21.32992h128a21.33504 21.33504 0 0 1 0 42.66496h-128a21.33504 21.33504 0 0 1-21.33504-21.33504zM298.66496 405.33504A21.33504 21.33504 0 0 1 320 384h256a21.32992 21.32992 0 0 1 0 42.66496h-256a21.33504 21.33504 0 0 1-21.33504-21.32992z"
                      fill="#2c2c2c" p-id="4323"></path>
                    <path
                      d="M277.32992 181.33504h469.33504c29.45536 0 53.33504 23.87456 53.33504 53.32992v321.43872a213.84192 213.84192 0 0 1 53.32992 38.21056V234.66496c0-58.91072-47.75424-106.66496-106.66496-106.66496H277.32992c-58.91072 0-106.66496 47.75424-106.66496 106.66496v554.67008c0 58.91072 47.75424 106.66496 106.66496 106.66496h274.31936a213.888 213.888 0 0 1-38.21568-53.33504H277.32992c-29.45536 0-53.32992-23.87456-53.32992-53.32992V234.66496c0-29.45536 23.87456-53.32992 53.32992-53.32992z"
                      fill="#2c2c2c" p-id="4324"></path>
                    <path
                      d="M746.66496 128c58.91072 0 106.66496 47.75424 106.66496 106.66496v359.64928a213.84192 213.84192 0 0 0-53.32992-38.21056v-321.4336c0-29.46048-23.87968-53.33504-53.33504-53.33504H277.32992c-29.45536 0-53.32992 23.87456-53.32992 53.32992v554.67008c0 29.45536 23.87456 53.32992 53.32992 53.32992h236.10368A213.888 213.888 0 0 0 551.64928 896H277.32992c-58.91072 0-106.66496-47.75424-106.66496-106.66496V234.66496C170.66496 175.75424 218.4192 128 277.32992 128h469.33504z"
                      fill="#2c2c2c" p-id="4325"></path>
                    <path
                      d="M704 885.33504c-76.58496 0-138.67008-62.08512-138.67008-138.67008 0-76.57984 62.08512-138.66496 138.67008-138.66496s138.66496 62.08512 138.66496 138.66496c0 76.58496-62.08 138.67008-138.66496 138.67008z m0 53.32992c106.0352 0 192-85.95968 192-192 0-106.0352-85.9648-192-192-192-106.04032 0-192 85.9648-192 192 0 106.04032 85.95968 192 192 192z"
                      fill="#2c2c2c" p-id="4326"></path>
                    <path
                      d="M684.33408 754.95424a21.28384 21.28384 0 0 1-1.66912-8.28928v-85.32992a21.33504 21.33504 0 1 1 42.66496 0v76.4928l54.0928 54.0928a21.34016 21.34016 0 0 1-30.16704 30.17216l-60.3392-60.3392a21.27872 21.27872 0 0 1-4.5824-6.79936z"
                      fill="#2c2c2c" p-id="4327"></path>
                  </svg>
                </div>
                <p>电影总量</p>
              </template>
            </StatisticBox>
            <!-- <StatisticBox style="margin-right: 40px;"></StatisticBox> -->
            <div class="addBox">
              <div class="addBoxIcon">
                <div>
                  <svg t="1737099150372" class="icon" viewBox="0 0 1024 1024" version="1.1"
                    xmlns="http://www.w3.org/2000/svg" p-id="5505" width="28" height="28">
                    <path
                      d="M512 958.016611c-119.648434 0-232.1288-46.367961-316.736783-130.559656-84.640667-84.255342-131.263217-196.255772-131.263217-315.455235 0-119.168499 46.624271-231.199892 131.232254-315.424271 84.607983-84.191695 197.088348-130.559656 316.736783-130.559656s232.1288 46.367961 316.704099 130.559656c84.67163 84.224378 131.263217 196.255772 131.263217 315.391587 0.032684 119.199462-46.591587 231.232576-131.263217 315.455235C744.1288 911.615966 631.648434 958.016611 512 958.016611zM512 129.983389c-102.623626 0-199.071738 39.743475-271.583282 111.936783-72.480581 72.12794-112.416718 168.063432-112.416718 270.079828s39.903454 197.951888 112.384034 270.047144c72.511544 72.191587 168.959656 111.936783 271.583282 111.936783 102.592662 0 199.071738-39.743475 271.583282-111.936783 72.480581-72.160624 112.416718-168.063432 112.384034-270.079828 0-102.016396-39.903454-197.919204-112.384034-270.016181C711.071738 169.759548 614.592662 129.983389 512 129.983389z"
                      fill="#2c2c2c" p-id="5506"></path>
                    <path
                      d="M736.00086 480.00086 544.00086 480.00086 544.00086 288.00086c0-17.664722-14.336138-32.00086-32.00086-32.00086s-32.00086 14.336138-32.00086 32.00086l0 192L288.00086 480.00086c-17.664722 0-32.00086 14.336138-32.00086 32.00086s14.336138 32.00086 32.00086 32.00086l192 0 0 192c0 17.695686 14.336138 32.00086 32.00086 32.00086s32.00086-14.303454 32.00086-32.00086L544.00258 544.00086l192 0c17.695686 0 32.00086-14.336138 32.00086-32.00086S753.696546 480.00086 736.00086 480.00086z"
                      fill="#2c2c2c" p-id="5507"></path>
                  </svg>
                </div>
              </div>
              <div class="addBoxTitle" @click="router.push('/movie/add')">
                添加资源
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- 申诉信息 -->
    <div class="orderBox" :class="{ 'expanded': isExpand }">
      <header>
        <span style="font-size: 19px;" v-if="!isExpand">客户申诉 / 审核处理</span>
        <div class="custom-style" v-if="isExpand">
          <el-segmented v-model="orderOptionsSelect" :options="orderOptions" size="large" />
        </div>
        <div style="float: right; padding-right: 3px;">
          <div v-if="!isExpand">
            <span @click="handleClickShowAppeal" class="expandDescription">展开 &nbsp;&nbsp;&nbsp;</span>
            <!-- <el-tooltip content="展开" placement="top">
              <el-button circle type="primary" size="large" :icon="ArrowUp" @click="handleClickShowAppeal"></el-button>
            </el-tooltip> -->
            <span class="moreCheck" @click="router.push('/topicManage')">更多审核</span>
          </div>
          <div v-else>
            <!-- <el-tooltip content="收起" placement="top">
              <el-button circle type="primary" size="large" :icon="ArrowDown"
                @click="handleClickHideAppeal"></el-button>
            </el-tooltip> -->
            <span class="expandDescription" @click="handleClickHideAppeal">
              收起
            </span>
          </div>
        </div>
      </header>
      <section style="width: 100%; margin-top: 30px; border-radius: 5px;">
        <div v-if="!isExpand"
            style="width: 100%; height: 70px; padding: 20px 20px; cursor: pointer; border-radius: 5px; background-color: rgb(217, 236, 255);">
            <div style="font-size: 17px;">
              共有{{ taskNumber }}个任务未处理
            </div>
          </div>
        <el-scrollbar height="800" v-if="isExpand">
         
          <div v-if="isExpand && !isAppeal" style="width: 100%; border-radius: inherit;">
            <div> 
               <el-button @click="refresh" :loading="refreshLoading" type="success" size="large" :icon="Refresh" style="float: right; margin-right: 30px; margin-bottom: 30px;">刷新</el-button>
            </div>
            <div>
              <span style="color: rgba(0,0,0,.5); font-size: 16px; padding-top: 20px; line-height: 60px;">批注</span>
              <el-input v-model="reason" style="height: 40px; font-size: 16px;"></el-input>
            </div>
            <div style="margin-top: 30px;">
              <span style="color: rgba(0,0,0,.5); font-size: 16px;">待处理</span>
              <div style="width: 100%; margin-top: 15px;">
                <ul style="width: 100%;">
                  <li style="width: 100%;" class="appealBox" v-for="item in checkList">
                    <div class="left">
                      <span style="font-size: 18px; line-height: 80px; font-family: 'Courier New', Courier, monospace;">{{ item.remark }}</span>
                    </div>
                    <div class="right">
                      <div style="padding-top: 17px; font-size: 16px;" class="fontColor">
                        <div>提交时间: {{ item.createTime }}</div>
                        <div style="padding-top: 2px;">提交者: {{ item.empName }}</div>
                      </div>
                    </div>
                    <div class="operation">
                      <div style="padding-top: 20px;">
                        <el-button size="large" type="primary" circle :icon="View"
                          @click="handleShowCheckDetail(item)"></el-button>
                        <el-button size="large" type="success" circle :icon="Check"
                          @click="checkApprove(item.id)"></el-button>
                        <el-button size="large" type="danger" circle :icon="Close"
                          @click="checkPass(item.id)"></el-button>
                      </div>
                    </div>
                  </li>
                </ul>
              </div>
            </div>
          </div>
          <div v-else-if="isExpand && isAppeal" style="width: 100%; border-radius: inherit;">
            <ul style="width: 100%;">
              <li style="width: 100%;" class="appealItem" v-for="item in appealList">
                <div style="width: 60%; height: 100%;" class="appealLeft" @click="handleShowAppealDetail(item)">
                  <div class="avatarContainer">
                    <img :src="item.avatar" alt="avatar">
                  </div>
                  <div class="nickname">
                    {{ item.nickname }} 于 {{ item.createTime }} 发出的申诉
                  </div>
                </div>
                <div style="display: flex; flex-direction: column; justify-content: center;">
                  <div>
                    <el-button circle :icon="CopyDocument" size="large" color="#626aef"
                      @click="copyNickname(item.nickname)"></el-button>
                    <el-button type="success" size="large" :icon="Check" @click="finishAppeal(item.id)">已完成</el-button>
                  </div>
                </div>
              </li>
            </ul>
          </div>
        </el-scrollbar>
        <!-- 抽屉，展示详情数据 -->
        <el-drawer v-model="drawer" title="详情" direction="ltr" size="80%" :with-header="true">
          <!-- 审核详情 -->
          <div class="drawerDiy" v-if="!isAppeal">
            <div><span style="font-size: 18px;">备注：</span> <span class="remark">{{ currentCheckDetail.remark }}</span>
            </div>
            <div><span style="font-size: 18px;">提交者：</span> <span class="remark">{{ currentCheckDetail.empName }}</span>
            </div>
            <div><span style="font-size: 18px;">所属影厅：</span> <span class="remark">{{ currentCheckDetail.address
                }}</span>
            </div>
            <div style="margin-top: 20px;"><span style="font-size: 18px;">内容</span>
              <div class="drawerContent" v-html="currentCheckDetail.content"></div>
            </div>
          </div>
          <!-- 申诉详情 -->
          <div v-else>
            <div style="width: 100%; border: 1px solid #ccc; border-radius: 8px; padding: 15px 20px;" v-html="currentAppeal.content"></div>
          </div>
        </el-drawer>
      </section>
    </div>
  </div>
</template>

<style scoped>
* {
  user-select: none;
}
.expandDescription {
  font-size: 16px; 
  color: rgba(1,1,1, .5); 
  transform: translateX(-20px); 
  cursor: pointer;
}
.expandDescription:hover {
  color: orangered;
}
.moreCheck {
  font-size: 17px; 
  cursor: pointer; 
  color: slategray; 
  margin-left: 10px;
}

.moreCheck:hover {
  color: orange;
}

.appealItem {
  height: 80px;
  display: flex;
  margin-bottom: 30px;
  justify-content: flex-start;
}

.appealItem .appealLeft {
  background-color: #c4bff045;
  border-radius: 8px;
  padding-left: 20px;
  margin-right: 30px;
  cursor: pointer;
  transition: all .5s;
  display: flex;
  justify-content: space-between;
}

.appealItem .appealLeft:hover {
  box-shadow: rgba(99, 99, 99, 0.2) 0px 2px 8px 0px;
}

.appealItem .appealLeft .avatarContainer {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  background-color: rgb(141, 225, 251);
  transform: translateY(5px);
  overflow: hidden;
}

.appealItem .appealLeft .avatarContainer img {
  width: 100%;
  height: 100%;
  border-radius: inherit;
}

.appealItem .appealLeft .nickname {
  flex: 3;
  font-size: 18px;
  color: #3c4454;
  padding-left: 20px;
  line-height: 80px;
}

/**自定义抽屉样式 */
.remark {
  color: rgb(84, 231, 231);
}

.drawerDiy {
  font-size: 18px;
  color: rgb(37, 37, 37);
}

.drawerContent {
  border: 1px solid rgb(89, 89, 90);
  min-height: 50px;
  border-radius: 5px;
  margin-top: 8px;
  padding: 15px 20px;
}

.fontColor {
  color: #666666;
}

.appealBox {
  /* background-color: rgba(177, 215, 239, 0.5); */
  height: 80px;
  /* line-height: 80px; */
  border-radius: 5px;
  margin-bottom: 35px;
  transition: all .3s;
  display: flex;
  justify-content: space-between;
}

.appealBox:hover {
  cursor: pointer;
  box-shadow: rgba(149, 157, 165, 0.2) 0px 8px 24px;
}

.appealBox .left,
.appealBox .right,
.appealBox .operation {
  padding-left: 15px;
}

.appealBox .left {
  flex: 14;
  margin-right: 10px;
  overflow: hidden;
  background-color: rgb(162, 193, 248, .3);
  border-radius: inherit;
  font-size: 16px;
  font-family: 'Courier New', Courier, monospace;
}

.appealBox .right {
  flex: 3;
  margin-right: 10px;
}

.appealBox .operation {
  flex: 2;
}

/**通用样式 */
.routerSpan:hover {
  color: rgb(133, 201, 243);
}

.todayData,
.orderData {
  width: 100%;
  padding-left: 15px;
  padding-top: 15px;
  padding-right: 10px;
  padding-bottom: 15px;
  border-radius: 3px;
  /* border: 1px solid rgb(4, 169, 235); */
  background-color: #fff;
  overflow: hidden;
}

.todayDataHeader,
.orderDataHeader {
  display: flex;
  flex-direction: row;
  justify-content: flex-start;
  height: 40px;
  margin-bottom: 15px;
  /* border: 1px solid orange; */
  line-height: 45px;
  vertical-align: baseline;
  font-size: 19px;
  /* font-weight: 700; */
  color: #3c4454;
  position: relative;
}

.todayDataHeader span,
.orderDataHeader span {
  display: block;
  color: #666666;
  font-size: 18px;
  font-weight: 400;
  line-height: 46px;
}

.todayDataHeader span:nth-child(1),
.orderDataHeader span:nth-child(1) {
  margin-left: 15px;
}

.todayDataHeader span:nth-child(2),
.orderDataHeader span:nth-child(2) {
  position: absolute;
  top: 0;
  right: 0;
  cursor: pointer;
}

.todayContainer {
  float: left;
  /* width: 100%; */
  /* background-color: pink; */
  height: 125px;
  margin-right: 50px;
}

/**改变el组件的默认样式 */
.todayDataStatisticsCom {
  width: 200px;
  height: 100%;
  /* background-color: rgb(249, 218, 160); */
  background-color: rgba(135, 77, 241, .3);
  border-radius: 6px;
  padding: 10px;
  cursor: pointer;
}

:deep(.todayDataStatisticsCom .el-statistic__content) {
  margin-top: 25px;
  font-size: 30px;
}

/**订单管理 */
.orderData {
  margin-top: 20px;
}

.orderData .orderDataContainer {
  width: 100%;
  border-radius: 3px;
  /* display: flex;
  justify-content: space-between; */
}

.resourcesPreview {
  height: 200px;
  margin-top: 20px;
  display: flex;
  justify-content: space-around;
}

.resourcesPreview .movieHallBox,
.resourcesPreview .movieBox {
  padding: 15px;
  background-color: #fff;
  border-radius: 3px;
}

.resourcesPreview .movieHallBox {
  flex: 1;
  margin-right: 20px;
  /* border: 1px solid black; */
  border-radius: 3px;
}

.resourcesPreview .movieBox {
  flex: 1;
  /* border: 1px solid black; */
}

.commonHeader {
  width: 100%;
  height: 40px;
  margin-bottom: 10px;
  display: flex;
  justify-content: space-between;
}

.commonHeaderLeft,
.commonHeaderRight {
  flex: 1;
  display: flex;
  /* background-color: skyblue; */
}

.commonHeaderLeft {
  justify-content: flex-start;
  font-size: 19px;
  /* font-weight: 700; */
  color: #3c4454;
  line-height: 40px;
}

.commonHeaderRight {
  justify-content: flex-end;
  font-size: 18px;
  font-weight: 400;
  color: #3c4454;
  line-height: 40px;
}

.movieHallDataContainer {
  width: 100%;
  height: 110px;
  /* background-color: pink; */
  display: flex;
  align-items: center;
}

.addBox {
  width: 110px;
  height: 90px;
  /* background-color: rgb(241, 176, 36); */
  /* background-color: rgba(64, 158, 255, .5); */
  background-color: rgba(135, 77, 241, .3);
  border-radius: 5px;
  cursor: pointer;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.addBox .addBoxIcon,
.addbox .addBoxTitle {
  width: 100%;
  /* height: 20px; */
  /* background-color: palegreen; */
  font-size: 18px;
}

.addBox .addBoxIcon {
  display: flex;
  justify-content: center;
}

/**订单信息 */
.parentContainer {
  position: relative;
}

.orderBox {
  width: 100%;
  margin-top: 30px;
  background-color: #fff;
  padding: 15px;
  transition: height 1.5s ease, top 1.5s ease;
}

/* 展开状态下的样式 */
.orderBox.expanded {
  top: 0;
  height: 89vh;
}

.orderBox header {
  padding-left: 10px;
  padding-right: 10px;
  width: 100%;
  height: 40px;
  /* background-color: pink; */
  border-radius: 3px;
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  text-align: center;
  line-height: 40px;
}

.orderBox .title {
  font-size: 20px;
  font-weight: 700;
  color: #3c4454;
}

/**选择器 */
.custom-style .el-segmented {
  font-size: 16px;
  font-weight: 400;
  --el-segmented-item-selected-color: var(--el-text-color-primary);
  --el-segmented-item-selected-bg-color: rgba(64, 158, 255, .5);
  --el-border-radius-base: 16px;
}
</style>