<script setup>
import { ref, onMounted } from 'vue'
import { Back } from '@element-plus/icons-vue'
import { useRouter, useRoute } from 'vue-router';
import { getSnacksByUserIdService, getDetailBySnackOrderIdService, finishedSnackOrderService } from '@/api/documentary.js'
const router = useRouter()
const route = useRoute()
const drawer = ref(false)
// 获取该用户的所有未完成的零食订单
const snacks = ref([])
const getSnacks = async () => {
    const res = await getSnacksByUserIdService(route.query.userId)
    if (res.code === 0) {
        snacks.value = res.data
    }
}
onMounted(() => {
    getSnacks()
})
// 一个订单设为已完成
const handleClickFinished = (orderId) => {
    ElMessageBox.confirm(
        '你确定已经完成了该订单吗，点击确定后，该订单将被标记为已完成，已完成的订单不会在跟单系统中显示，为了确保良好的用户体验，请您仔细检查后再继续操作',
        '提示',
        {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(async() => {
        const res = await finishedSnackOrderService(orderId)
        if(res.code === 0) {
            getSnacks()
            ElMessage.success('操作成功')
        }
    }).catch(() => {})
}
// 查看零食明细
const snackDetail = ref([])
const handleClickSnakcDetail = async(orderId) => {
    drawer.value = true
    const res = await getDetailBySnackOrderIdService(orderId)
    if(res.code === 0) {
        snackDetail.value = res.data
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%; overflow: hidden; background-color: #fff;">
        <header style="width: 100%; height: 50px; margin-bottom: 10px; padding: 10px 5px;">
            <el-button text size="large" :icon="Back" @click="router.back()">返回</el-button>
        </header>
        <main style="width: 100%;">
            <div style="padding: 10px 20px; font-size: 17px; margin-bottom: 30px;">
                <span class="fontColor">当前查看的用户为：</span> <span style="color: green;">{{ route.query.nickname }}</span>
            </div>
            <el-table :data="snacks" style="font-size: 16px;" v-if="snacks.length > 0" height="700">
                <el-table-column label="编号" width="60" type="index"></el-table-column>
                <el-table-column label="订单号" prop="ordersNumber"></el-table-column>
                <el-table-column label="支付时间" prop="payTime"></el-table-column>
                <el-table-column label="操作">
                    <template #default="scope">
                        <el-button type="success" @click="handleClickFinished(scope.row.id)">设为完成</el-button>
                        <el-button type="success" @click="handleClickSnakcDetail(scope.row.id)">查看明细</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <el-empty v-else description="当前用户暂无零食订单"></el-empty>

            <!-- 抽屉 -->
            <el-drawer v-model="drawer" title="零食订单明细" direction="ltr" size="50%" :with-header="true">
                <div style="width: 100%;">
                    <div class="detailItem" v-for="item in snackDetail" :key="item.id">
                        <div style="width: 130px; height: 130px; overflow: hidden; background-color: #fff; border-radius: 5px;">
                            <img :src="item.pic" alt="pic" style="width: 100%; height: 100%; border-radius: inherit;" >
                        </div>
                        <div style="margin-left: 30px; height: 100%; line-height: 140px;">{{ item.name }}</div>
                        <div style="height: 100%; line-height: 140px;">&nbsp; ✖ {{ item.number }}</div>
                    </div>
                </div>
            </el-drawer>
        </main>
    </div>
</template>

<style scoped>
.fontColor {
    color: rgb(33, 33, 33);
}
.detailItem {
    width: 100%; 
    height: 150px; 
    padding-left: 20px;
    cursor: pointer; 
    background-color: rgb(247, 238, 240); 
    border-radius: 5px;
    margin-bottom: 30px;
    padding-top: 10px;
    display: flex;
    justify-content: flex-start;
    font-size: 19px;
    color: rgb(52, 51, 51);
}
.detailItem:hover {
    box-shadow: rgba(99, 99, 99, 0.2) 0px 2px 8px 0px;
}
</style>