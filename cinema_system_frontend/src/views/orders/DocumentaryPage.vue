<script setup>
import { ref, onMounted, watch, onUnmounted } from 'vue'
import { useUserStore } from '@/stores'
import { getMyAllOrdersService, finishBoxOrdersByIdService, getSnacksByUserIdService } from '@/api/documentary.js'
const userStore = useUserStore()
import { useRouter } from 'vue-router'
const router = useRouter()
const selectTodayFlag = ref(false)  // 是否只看今天的标志
// 查询我的全部订单数据
const boxOrders = ref([])
const getMyAllOrders = async () => {
    const res = await getMyAllOrdersService(userStore.userInfo.id, userStore.userInfo.role)
    if (res.code === 0) {
        boxOrders.value = res.data
    }
}
// 轮询操作，由于页面一加载，就会铲鲟一次最新数据，所以每次离开后再进来都是获取的最新数据，但是如果一直不离开这个页面
// 只能进行主动刷新操作，为了解决这个问题，此处只在该页面上进行短轮询
const polling = ref(null)  // 记录id
const startPolling = () => {
    if (!polling.value) {
        polling.value = setInterval(function () {
            ElMessage.success('完成一次订单轮询')
            getMyAllOrders()
        }, 30000)
    }
}
const stopPolling = () => {
    if (polling.value) {
        clearInterval(polling.value)
    }
    polling.value = null
}


// 过滤开始时间在今日的订单
const getStartTimeInToday = (data) => {
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    return data.filter(item => {
        const startTime = new Date(item.startTime);
        startTime.setHours(0, 0, 0, 0);
        return startTime.getTime() === today.getTime();
    });
}
// 只看今天
const handleSelectToday = () => {
    selectTodayFlag.value = true
    boxOrders.value = getStartTimeInToday(boxOrders.value)
}
// 查看全部，其实就是刷新一次
const handleShowAll = () => {
    getMyAllOrders()
    // 改变状态
    selectTodayFlag.value = false
}

// 获取该用户的所有未完成的零食订单
const snacks = ref([])
// 完成一个包厢订单,特别注意，完成一个包厢订单前必须要检查该用户的零食订单是否已经完成
const hadleFinishBoxOrder = async (orderId, userId) => {
    const res = await getSnacksByUserIdService(userId)
    if (res.code === 0) {
        snacks.value = res.data
    }
    if (snacks.value.length > 0) {
        ElNotification({
            title: '操作失败',
            message: '该用户还有零食订单未完成，无法完成该订单，请确认后重试',
            type: 'error',
        })
        return;
    }
    ElMessageBox.confirm(
        '你确定已经完成了该订单吗，点击确定后，该订单将被标记为已完成，已完成的订单不会在跟单系统中显示，为了确保良好的用户体验，请您仔细检查后再继续操作',
        '提示',
        {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(async () => {
        const res = await finishBoxOrdersByIdService(orderId)
        if (res.code === 0) {
            ElMessage.success('操作成功')
            getMyAllOrders()
        }
    }).catch(() => { })
}
// 跳转到零食跟单界面
const handleClickShowSnack = (id, nickname) => {
    router.push({
        path: '/documentarySnack',
        query: {
            userId: id,
            nickname: nickname
        }
    })
}
onMounted(() => {
    getMyAllOrders()
    // 开启轮询
    startPolling()
})

// 页面销毁，结束轮询
onUnmounted(() => {
    stopPolling()
})
</script>


<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header style="width: 100%; height: 60px; padding: 10px 20px;">
            <el-button v-if="!selectTodayFlag" text type="primary" size="large"
                @click="handleSelectToday">只看今天</el-button>
            <el-button v-else text type="primary" size="large" @click="handleShowAll">查看全部</el-button>
        </header>
        <main style="padding: 20px 20px;">
                <el-table :data="boxOrders" height="730" v-if="boxOrders.length > 0" style="font-size: 16px;">
                    <el-table-column label="编号" width="60" type="index"></el-table-column>
                    <el-table-column label="订单号" prop="ordersNumber"></el-table-column>
                    <el-table-column label="昵称" prop="userName"></el-table-column>
                    <el-table-column label="所选包厢" prop="boxName"></el-table-column>
                    <el-table-column label="开始时间" prop="startTime"></el-table-column>
                    <el-table-column label="时长/小时" prop="span" width="100"></el-table-column>
                    <el-table-column label="所选影片">
                        <template #default="scope">
                            <span v-if="scope.row.movieName">{{ scope.row.movieName }}</span>
                            <span v-else>用户自选</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="备注" prop="remark"></el-table-column>
                    <el-table-column label="联系方式" prop="userPhone" width="140"></el-table-column>
                    <el-table-column label="操作">
                        <template #default="scope">
                            <div style="display: flex; justify-content: space-between;">
                                <el-button type="success"
                                    @click="hadleFinishBoxOrder(scope.row.id, scope.row.userId)">设为完成</el-button>
                                <el-button type="success"
                                    @click="handleClickShowSnack(scope.row.userId, scope.row.userName)">查看零食</el-button>
                            </div>
                        </template>
                    </el-table-column>
                </el-table>
                <el-empty v-else description="当前条件下，你还没有订单哦"></el-empty>
        </main>
    </div>
</template>

<style scoped></style>