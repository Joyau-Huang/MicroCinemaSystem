<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
const router = useRouter()

</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <el-scrollbar>
            <div class="successContainer">
                <div>
                    <el-result icon="success" title="支付成功" sub-title="该订单已完成，请注意查收您的资产">
                        <template #extra>
                            <el-button type="primary" @click="router.push('/orders')">返回</el-button>
                        </template>
                    </el-result>
                </div>
            </div>
        </el-scrollbar>
    </div>
</template>

<style scoped>
.successContainer {
    width: 100%;
    height: 280px;
    background-color: #fff;
    border-radius: 5px;
    user-select: none;
    margin: 170px auto;
}

.goodsInfo {
    width: 100%;
    height: 300px;
    background-color: #fff;
    border-radius: 5px;
}

.ordersInfo {
    width: 100%;
    height: 300px;
    background-color: #fff;
    border-radius: 5px;
    margin-bottom: 10px;
}
</style>