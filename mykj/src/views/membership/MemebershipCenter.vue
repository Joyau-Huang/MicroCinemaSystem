<script setup>
import { ref, onMounted } from 'vue'
import { getAllMembershipData, getAllMembershipInfoByUserIdService } from '@/api/membershipService.js'
import { addMembershipOrdersService } from '@/api/orderService.js'
import { SetUp } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
const membershipList = ref([])
const list_snack = ref([])
const list_movie = ref([])
const list_complex = ref([])
const dialogVisible = ref(false)
const myMembershipList = ref([
    { membershipNumber: '会员号', type: '影视会员',  name: '标准会员', pastTime: '2025-01-10', description: '会员描述' }
])  // 我的会员信息，没过期的
onMounted(async () => {
    const res = await getAllMembershipData()
    if (res.code === 0) {
        membershipList.value = res.data
    }
    // 分别设置三个列表的数据
    list_snack.value = membershipList.value.filter(item => item.type === 1)
    list_movie.value = membershipList.value.filter(item => item.type === 2)
    list_complex.value = membershipList.value.filter(item => item.type === 3)
})

const params = ref({   // 基础参数
    userName: userStore.userInfo.nickname,
    userPhone: userStore.userInfo.phone,
    userId: userStore.userInfo.id,
    ordersType: '会员购买',
})
// 点击立即购买
const handleClickBuy = async (membershipId, price, name) => {
    params.value.membershipId = membershipId
    params.value.membershipName = name
    params.value.price = price
    const res = await addMembershipOrdersService(params.value)
    if (res.code === 0) {
        ElNotification({
            title: '下单成功',
            message: '请前往我的订单查看详情',
            type: 'success',
        })
    }
}
// 点击查看我的会员信息
const selectMyMsInfo = async () => {
    dialogVisible.value = true
    // 查询我的所有未过期会员
    const res = await getAllMembershipInfoByUserIdService(userStore.userInfo.id)
    if(res.code === 0) {
        myMembershipList.value = res.data
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header
            style="width: 100%; height: 60px; margin-bottom: 20px; padding-top: 15px; padding-left: 20px; padding-right: 20px;position: relative; border-bottom: 1px solid #ccc;">
            <div style="position: absolute; top: 10px; right: 30px;">
                <el-tooltip content="查看我的会员信息" placement="left">
                    <el-button type="primary" size="large" circle :icon="SetUp" @click="selectMyMsInfo"></el-button>
                </el-tooltip>
            </div>
        </header>
        <el-scrollbar>
            <main style="padding-bottom: 50px;">
                <div style="margin: 0px auto; margin-bottom: 20px; max-width: 1600px;">
                    <el-alert
                        title="注意：会员的折扣福利不可叠加， 零食会员和影视会员的福利分开计算，如果购买了联合会员，那么按照联合会员的福利进行计算， 为了您更方便的管理资产，请在购买会员前绑定手机号"
                        type="warning" effect="dark" />
                </div>
                <!-- 零食会员 -->
                <p style="padding-left: 20px; margin-bottom: 5px;"> <el-tag type="warning" size="large">零食会员</el-tag>
                </p>
                <section
                    style="width: 100%; min-height: 200px; border-radius: 8px; padding: 20px; margin-bottom: 30px; overflow: hidden;">
                    <div class="membershipBox" v-for="item in list_snack" :key="item.id"
                        style="width: 320px; cursor: pointer; float: left; height: 215px; border: 1px solid rgba(1,1,1,.1); border-radius: 5px; margin-right: 30px; margin-bottom: 30px;">
                        <div
                            style="overflow: hidden; height: 50px; line-height: 50px; font-size: 22px; padding-left: 20px;">
                            {{ item.name }}</div>
                        <div style="overflow: hidden; height: 70px; padding-left: 20px">{{ item.description }}</div>
                        <div style="overflow: hidden; height: 40px; padding-left: 15px; padding-right: 15px;">
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: left;">价格
                                ￥ {{ item.price }}</span>
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: right; text-align: right;">周期
                                / {{ item.period }}天</span>
                        </div>
                        <div style="width: 100%; height: 50px; position: relative;">
                            <div class="buyBtn"
                                style="font-size: 16px; width: 90px; height: 35px; line-height: 35px; border-radius: 3px; color: rgb(49, 108, 129); text-align: center; position: absolute; top: 5px; left: 15px;"
                                @click="handleClickBuy(item.id, item.price, item.name)">立即购买</div>
                        </div>
                    </div>
                </section>
                <!-- 影视会员 -->
                <p style="padding-left: 20px; margin-bottom: 5px;"> <el-tag type="primary" size="large">影视会员</el-tag>
                </p>
                <section
                    style="width: 100%; min-height: 200px; border-radius: 8px; padding: 20px; margin-bottom: 30px; overflow: hidden;">
                    <div class="membershipBox" v-for="item in list_movie" :key="item.id"
                        style="width: 320px; cursor: pointer; float: left; height: 215px; border: 1px solid rgba(1,1,1,.1); border-radius: 5px; margin-right: 30px; margin-bottom: 30px;">
                        <div
                            style="overflow: hidden; height: 50px; line-height: 50px; font-size: 22px; padding-left: 20px;">
                            {{ item.name }}</div>
                        <div style="overflow: hidden; height: 70px; padding-left: 20px">{{ item.description }}</div>
                        <div style="overflow: hidden; height: 40px; padding-left: 15px; padding-right: 15px;">
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: left;">价格
                                ￥ {{ item.price }}</span>
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: right; text-align: right;">周期
                                / {{ item.period }}天</span>
                        </div>
                        <div style="width: 100%; height: 50px; position: relative;">
                            <div class="buyBtn"
                                style="font-size: 16px; width: 90px; height: 35px; line-height: 35px; border-radius: 3px; color: rgb(49, 108, 129); text-align: center; position: absolute; top: 5px; left: 15px;"
                                @click="handleClickBuy(item.id, item.price, item.name)">立即购买</div>
                        </div>
                    </div>
                </section>
                <!-- 联合会员 -->
                <p style="padding-left: 20px; margin-bottom: 5px;"> <el-tag type="success" size="large">联合会员</el-tag>
                </p>
                <section
                    style="width: 100%; min-height: 200px; border-radius: 8px; padding: 20px; margin-bottom: 30px; overflow: hidden;">
                    <div class="membershipBox" v-for="item in list_complex" :key="item.id"
                        style="width: 320px; cursor: pointer; float: left; height: 215px; border: 1px solid rgba(1,1,1,.1); border-radius: 5px; margin-right: 30px; margin-bottom: 30px;">
                        <div
                            style="overflow: hidden; height: 50px; line-height: 50px; font-size: 22px; padding-left: 20px;">
                            {{ item.name }}</div>
                        <div style="overflow: hidden; height: 70px; padding-left: 20px">{{ item.description }}</div>
                        <div style="overflow: hidden; height: 40px; padding-left: 15px; padding-right: 15px;">
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: left;">价格
                                ￥ {{ item.price }}</span>
                            <span
                                style="font-size: 16px; display: block; width: 50%; height: 100%; line-height: 40px; float: right; text-align: right;">周期
                                / {{ item.period }}天</span>
                        </div>
                        <div style="width: 100%; height: 50px; position: relative;">
                            <div class="buyBtn"
                                style="font-size: 16px; width: 90px; height: 35px; line-height: 35px; border-radius: 3px; color: rgb(49, 108, 129); text-align: center; position: absolute; top: 5px; left: 15px;"
                                @click="handleClickBuy(item.id, item.price, item.name)">立即购买</div>
                        </div>
                    </div>
                </section>
                <!--弹层组件，展示我的会员信息-->
                <el-dialog v-model="dialogVisible" title="我的会员" width="1500" draggable>
                  <div style="padding: 10px 15px; margin-bottom: 30px;">
                    <div v-if="myMembershipList.length > 0">
                        <el-table :data="myMembershipList" style="font-size: 16px;">
                        <el-table-column prop="membershipNumber" label="会员号" />
                        <el-table-column property="name" label="会员名称" />
                        <el-table-column prop="type" label="类型" min-width="150">
                            <template #default="scope">
                                <el-tag type="warning" v-if="scope.row.type === 1">零食会员</el-tag>
                                <el-tag type="primary" v-else-if="scope.row.type === 2">影视会员</el-tag>
                                <el-tag type="success" v-else>联合会员</el-tag>
                            </template>
                        </el-table-column>
                        <el-table-column property="pastTime" label="过期时间" />
                        <el-table-column property="description" label="会员描述" />
                    </el-table>
                    </div>
                    <el-empty v-else description="您还没有购买会员哦..."></el-empty>
                  </div>
                </el-dialog>

            </main>
        </el-scrollbar>
    </div>
</template>

<style scoped>
:deep(.el-tag) {
    font-size: 16px;
}

.buyBtn {
    background-color: rgb(218, 227, 229);
    transition: all .5s;
}

.buyBtn:hover {
    background-color: rgb(198, 217, 222);
}

.membershipBox {
    transition: all .5s;
}

.membershipBox:hover {
    box-shadow: rgba(99, 99, 99, 0.2) 0px 2px 8px 0px;
}
</style>