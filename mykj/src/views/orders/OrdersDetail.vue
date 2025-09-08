<script setup>
// 注意，该页面已经被弃用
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
            <div class="goodsInfo" style="padding-left: 30px; padding-top: 20px;">
                <h3 style="font-size: 24px; font-weight: 500;">商品信息</h3>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">产品名称：
                    <span style="padding-left: 200px; color: black; font-size: 18px;">联合会员</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">周期：
                    <span style="padding-left: 233px; color: black; font-size: 18px;">30天</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">产品信息：
                    <span style="padding-left: 200px; color: black; font-size: 18px;">这是会员描述</span>
                </p>
            </div>
            <div class="ordersInfo" style="padding-left: 30px; padding-top: 20px;">
                <h3 style="font-size: 24px; font-weight: 500;">订单信息</h3>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">订单号：
                    <span style="text-align: left; padding-left: 217px; color: black; font-size: 18px;">123456678</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">支付渠道：
                    <span style="text-align: left; padding-left: 200px; color: black; font-size: 18px;">支付宝支付</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">支付凭证：
                    <span style="text-align: left; padding-left: 200px; color: black; font-size: 18px;">12345678</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">付款金额：
                    <span style="text-align: left; padding-left: 200px; color: black; font-size: 18px;">￥ 99.9</span>
                </p>
                <p style="font-size: 18px; color: rgb(146, 150, 170); height: 50px; line-height: 50px; margin-top: 20px;">付款时间：
                    <span style="text-align: left; padding-left: 200px; color: black; font-size: 18px;">2025-12-12</span>
                </p>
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
    border-bottom: 1px solid #ccc;
}

.goodsInfo {
    width: 100%;
    height: 300px;
    background-color: #fff;
    border-radius: 5px;
    border-bottom: 1px solid #ccc;
}

.ordersInfo {
    margin-top: 20px;
    width: 100%;
    height: 350px;
    background-color: #fff;
    border-radius: 5px;
}
</style>