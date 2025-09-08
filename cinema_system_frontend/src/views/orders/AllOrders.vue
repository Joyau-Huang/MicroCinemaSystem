<script setup>
import { ref, onMounted } from 'vue'
import { Search, Refresh, InfoFilled } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
const router = useRouter()
import { useHeightStore } from '@/stores';
const heightStore = useHeightStore()
import {
    getAllBoxOrdersByFilterService,
    getBoxOrderInfoById,
    getAllMsOrdersByFilterService,
    getMsOrderInfoByIdService,
    getAllSnackOrdersByFilterService,
    getSnackInfoByIdService
} from '@/api/orderService.js'
// 包厢订单详情控制
const dialogVisible_movie = ref(false)
const dialogVisible_snack = ref(false)
const dialogVisible_vip = ref(false)
const boxOrders = ref([])  // 包厢订单数据
const msOrders = ref([]) // 会员订单数据
const snackOrders = ref([])  // 零食订单数据
const boxOrdersInfo = ref({})  // 暂存当前点击的包厢订单的详细信息
const msOrdersInfo = ref({})  // 暂存当前点击的会员订单的详细信息
const snackOrdersInfo = ref({})  // 暂存当前点击的零食订单的详细信息
const refreshLoading = ref(false) // 刷新按钮状态
const goBack = () => {
    router.go(-1)
}
const filterParams = ref({  // 过滤条件
    ordersNumber: '',
    status: '',
    finished: '',
    dateRange: []   // 时间范围的毫秒值数组
})
// 获取全部包厢订单数据
const getAllBoxOrder = async () => {
    const res = await getAllBoxOrdersByFilterService(filterParams.value)
    if (res.code === 0) {
        boxOrders.value = res.data
    }
}
// 获取全部会员订单数据
const getAllMsOrders = async () => {
    const res = await getAllMsOrdersByFilterService(filterParams.value)
    if (res.code === 0) {
        msOrders.value = res.data
    }
}
// 获取全部零食订单数据
const getAllSnackOrder = async() => {
    const res = await getAllSnackOrdersByFilterService(filterParams.value)
    if(res.code === 0) {
        snackOrders.value = res.data
    }
}
// 点击查询包厢订单
const handleClickQueryBox = () => {
    getAllBoxOrder(filterParams.value)
}
//点击查询会员订单
const handleClickQueryMembership = () => {
    getAllMsOrders(filterParams.value)
}
// 点击查询零食订单
const handleClickQuerySnack = () => {
    getAllSnackOrder(filterParams.value)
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
// 查看一个会员订单的详细信息
const handelClickOpenMsOrderDetail = async (id) => {
    dialogVisible_vip.value = true
    const res = await getMsOrderInfoByIdService(id)
    if (res.code === 0) {
        msOrdersInfo.value = res.data
    }
}
// 查看一个零食订单的详细信息
const handleClickOpenSnackDetail = async(id) => {
    dialogVisible_snack.value = true
    const res = await getSnackInfoByIdService(id)
    if(res.code === 0) {
        snackOrdersInfo.value = res.data
    }
} 
// 点击刷新按钮包厢
const handleClickRefreshBox = () => {
    refreshLoading.value = true
    getAllBoxOrder(filterParams.value)
    setTimeout(() => {
        refreshLoading.value = false
    }, 1000)
}
// 点击刷新按钮，会员
const handleClickRefreshMembership = () => {
    refreshLoading.value = true
    getAllMsOrders(filterParams.value)
    setTimeout(() => {
        refreshLoading.value = false
    }, 1000)
}
// 点击刷新按钮零食
const handleClickRefreshSnack = () => {
    refreshLoading.value = true
    getAllSnackOrder(filterParams.value)
    setTimeout(() => {
        refreshLoading.value = false
    }, 1000)
}

onMounted(() => {
    getAllBoxOrder()
    getAllMsOrders()
    getAllSnackOrder()
})
// tab页的默认选中
const activeName = ref('first')

// 时间段的默认配置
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

</script>

<template>
    <div
        style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;padding-left: 15px; padding-right: 15px;">
        <header class="header">
            <el-page-header @back="goBack">
                <template #content>
                    <span class="text-large font-600 mr-3"> 所有订单 </span>
                </template>
            </el-page-header>
        </header>
        <main>
            <!-- tab标签页 -->
            <el-tabs v-model="activeName" type="card" class="demo-tabs" @tab-click="handleClick">
                <!-- 包厢订单 -->
                <el-tab-pane label="包厢订单" name="first">
                    <el-scrollbar :height="heightStore.height.allOrdersHeight">
                        <section class="order-box">
                            <div class="tableShow">
                                <div class="queryArea">
                                    <el-form :inline="true" :model="filterParams" class="demo-form-inline">
                                        <el-form-item label="订单号">
                                            <el-input v-model="filterParams.ordersNumber" size="large"
                                                clearable></el-input>
                                        </el-form-item>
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
                                            <el-date-picker v-model="filterParams.dateRange" type="daterange"
                                                unlink-panels range-separator="到" start-placeholder="开始时间"
                                                end-placeholder="结束时间" :shortcuts="shortcuts" size="large"
                                                value-format="x" />
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="primary" size="large" :icon="Search"
                                                @click="handleClickQueryBox">搜索</el-button>
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="success" circle size="large" :icon="Refresh"
                                                :loading="refreshLoading" @click="handleClickRefreshBox"></el-button>
                                        </el-form-item>
                                    </el-form>
                                </div>
                                <main
                                    style="width: 100%; height: 500px;padding-left: 15px; padding-right: 15px;margin-bottom: 30px;">
                                    <el-table :data="boxOrders" stripe style="width: 100%; font-size: 16px;"
                                        v-if="boxOrders.length > 0">
                                        <el-table-column type="index" width="70" />
                                        <el-table-column prop="ordersNumber" label="订单号" min-width="160" />
                                        <el-table-column prop="goodsName" label="商品名称" min-width="140" />
                                        <el-table-column label="订单类型" prop="ordersType"></el-table-column>
                                        <el-table-column label="审核状态" prop="checking">
                                            <template #default="scope">
                                                <span v-if="scope.row.checking == null"></span>
                                                <span v-else-if="scope.row.checking === 0" style="color: palevioletred;">审核中</span>
                                                <span v-else-if="scope.row.checking === 1" style="color: green;">已通过</span>
                                                <span v-else style="color: red;">已拒单</span>
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="price" label="订单金额" />
                                        <el-table-column prop="status" label="支付状态">
                                            <template #default="scope">
                                                <span v-if="scope.row.status === 0" style="color: red;">待支付</span>
                                                <span v-else style="color: green;">已支付</span>
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="finished" label="订单状态">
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
                        </section>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 零食订单 -->
                <el-tab-pane label="零食订单" name="second">
                    <el-scrollbar :height="heightStore.height.allOrdersHeight">
                        <section class="order-snack">
                            <div class="tableShow">
                                <div class="queryArea">
                                    <el-form :inline="true" :model="filterParams" class="demo-form-inline">
                                        <el-form-item label="订单号">
                                            <el-input v-model="filterParams.ordersNumber" size="large"
                                                clearable></el-input>
                                        </el-form-item>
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
                                            <el-date-picker v-model="dateRange" type="daterange" unlink-panels
                                                range-separator="到" start-placeholder="开始时间" end-placeholder="结束时间"
                                                :shortcuts="shortcuts" size="large" value-format="x" />
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="primary" size="large" :icon="Search"
                                                @click="handleClickQuerySnack">搜索</el-button>
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="success" circle size="large" :icon="Refresh"
                                                :loading="refreshLoading" @click="handleClickRefreshSnack"></el-button>
                                        </el-form-item>
                                    </el-form>
                                </div>
                                <main
                                    style="width: 100%; height: 500px;padding-left: 15px; padding-right: 15px;margin-bottom: 30px;">
                                    <el-table :data="snackOrders" stripe style="width: 100%; font-size: 16px;"
                                        v-if="snackOrders.length > 0">
                                        <el-table-column type="index" width="70" />
                                        <el-table-column prop="ordersNumber" label="订单号" min-width="160" />
                                        <el-table-column label="订单类型" prop="ordersType"></el-table-column>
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
                                                    @click="handleClickOpenSnackDetail(scope.row.id)"></el-button>
                                            </template>
                                        </el-table-column>
                                    </el-table>
                                    <el-empty v-else description="暂无数据"></el-empty>
                                </main>
                            </div>
                        </section>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 会员订单 -->
                <el-tab-pane label="会员订单" name="third">
                    <el-scrollbar :height="heightStore.height.allOrdersHeight">
                        <section class="order-vip">
                            <div class="tableShow">
                                <div class="queryArea">
                                    <el-form :inline="true" :model="filterParams" class="demo-form-inline">
                                        <el-form-item label="订单号">
                                            <el-input v-model="filterParams.ordersNumber" size="large"
                                                clearable></el-input>
                                        </el-form-item>
                                        <el-form-item label="支付状态">
                                            <el-select size="large" v-model="filterParams.status" clearable>
                                                <el-option label="待支付" value="0"></el-option>
                                                <el-option label="已支付" value="1"></el-option>
                                            </el-select>
                                        </el-form-item>
                                        <!-- 订单下单支付后就直接完成了，不存在已支付但未完成的情况 -->
                                        <!-- <el-form-item label="订单状态">
                                            <el-select size="large" v-model="filterParams.status" clearable>
                                                <el-option label="未完成" value="0"></el-option>
                                                <el-option label="已支付" value="1"></el-option>
                                            </el-select>
                                        </el-form-item> -->
                                        <el-form-item>
                                            <el-date-picker v-model="dateRange" type="daterange" unlink-panels
                                                range-separator="到" start-placeholder="开始时间" end-placeholder="结束时间"
                                                :shortcuts="shortcuts" size="large" value-format="x" />
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="primary" size="large" :icon="Search"
                                                @click="handleClickQueryMembership">搜索</el-button>
                                        </el-form-item>
                                        <el-form-item>
                                            <el-button type="success" circle size="large" :icon="Refresh"
                                                :loading="refreshLoading"
                                                @click="handleClickRefreshMembership"></el-button>
                                        </el-form-item>
                                    </el-form>
                                </div>
                                <main
                                    style="width: 100%; height: 500px;padding-left: 15px; padding-right: 15px;margin-bottom: 30px;">
                                    <el-table :data="msOrders" stripe style="width: 100%; font-size: 16px;"
                                        v-if="msOrders.length > 0">
                                        <el-table-column type="index" width="70" />
                                        <el-table-column prop="ordersNumber" label="订单号" min-width="160" />
                                        <el-table-column prop="goodsName" label="商品名称" min-width="140" />
                                        <el-table-column label="订单类型" prop="ordersType"></el-table-column>
                                        <el-table-column prop="price" label="订单金额" />
                                        <el-table-column prop="status" label="订单状态">
                                            <template #default="scope">
                                                <span v-if="scope.row.status === 0" style="color: red;">待支付</span>
                                                <span v-else style="color: green;">已支付</span>
                                                <!-- <span v-else style="color: black;">已取消</span> -->
                                            </template>
                                        </el-table-column>
                                        <el-table-column prop="createTime" label="创建时间" min-width="200" />
                                        <el-table-column label="操作" width="150" align="center">
                                            <template #default="scope">
                                                <el-button type="primary" :icon="InfoFilled" plain circle size="large"
                                                    @click="handelClickOpenMsOrderDetail(scope.row.id)"></el-button>
                                            </template>
                                        </el-table-column>
                                    </el-table>
                                    <el-empty v-else description="暂无数据"></el-empty>
                                </main>
                            </div>
                        </section>
                    </el-scrollbar>
                </el-tab-pane>
                <el-tab-pane label="其他" name="fourth">
                    <el-scrollbar :height="heightStore.height.allOrdersHeight">
                        <section class="order-others">
                            <el-empty description="敬请期待" />
                        </section>
                    </el-scrollbar>
                </el-tab-pane>
            </el-tabs>
        </main>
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
                        <el-row>实付价格 &nbsp; <span style="color: red;">￥ {{ boxOrdersInfo.price }}</span> <span style="margin-left: 20px; color: pink;" v-if="boxOrdersInfo.amount">会员优惠前总价： ￥{{ boxOrdersInfo.amount }}</span> </el-row>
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
            <div style="width: 100%; height: 630px; border-radius: 5px;">
                <!-- <div class="fistRow"></div> -->
                <!-- 第一行 -->
                <el-row style="height: 50px; padding-bottom: 10px;">
                    <el-col :span="12" style="display: flex;line-height: 50px; padding-left: 10px;font-size: 16px;">
                        <p>订单号：<span style="color: black;font-weight: 600;"> {{ snackOrdersInfo.ordersNumber }}</span></p>
                        <span style="display: block; margin-left: 15px;" class="el-tag-box">
                            <el-tag v-if="snackOrdersInfo.status === 0" type="warning">未支付</el-tag>
                            <el-tag v-else type="primary">已支付</el-tag>
                        </span>
                    </el-col>
                    <el-col :span="12"
                        style="line-height: 50px; font-size: 16px;display: flex; justify-content: flex-end;padding-right: 15px;">
                        <p>下单时间： {{ snackOrdersInfo.createTime }}</p>
                    </el-col>
                </el-row>
                <!-- 第二大行，详细信息 -->
                <el-row
                    style="border: 1px dashed #ccc; border-radius: 5px; padding-left: 15px; padding-right: 15px; padding-top: 10px; padding-bottom: 30px;">
                    <el-col :span="24">
                        <el-row style="height: 60px;line-height: 60px;font-size: 16px;">
                            <el-col :span="11" :offset="1">用户名:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ snackOrdersInfo.userName }}</el-col>
                            <el-col :span="9" :offset="3">手机号:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ snackOrdersInfo.userPhone }}</el-col>
                        </el-row>
                        <!-- <el-row style="height: 60px; line-height: 60px; font-size: 16px;">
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
                        </el-row> -->
                        <!-- 零食详情 -->
                        <el-scrollbar height="150">
                            <el-row
                                style="font-size: 16px; line-height: 60px;background-color: rgba(253, 246, 236, .7);border-radius: 5px; margin-top: 10px;">
                                <el-col :span="1" :offset="1">详情:</el-col>
                                <el-col :span="20" :offset="1">
                                    <el-row v-for="(subItem, index) in snackOrdersInfo.snackVoList" :key="index"
                                        style="height: 50px; line-height: 50px;border-bottom: 1px dashed #fff;">
                                        <el-col :span="5">&nbsp;&nbsp;{{ subItem.name }} × {{ subItem.number }}</el-col>
                                        <el-col :span="5"><span
                                                style="color: black;">&nbsp;&nbsp;&nbsp;&nbsp;￥{{ subItem.smallTotal }}</span></el-col>
                                    </el-row>
                                </el-col>
                            </el-row>
                        </el-scrollbar>
                    </el-col>
                    <!-- 小计 -->
                    <div style="width: 500px; height: 30px;padding-left: 35px; font-size: 16px; line-height: 60px;">小计：
                        <span style="color: red;">￥ {{ snackOrdersInfo.amount }}</span>
                    </div>
                </el-row>
                <!-- 第三大行，费用 -->
                <el-row style="border: 1px dashed #ccc; border-radius: 5px; border-top: none; margin-bottom: 10px;">
                    <el-col :span="2" :offset="1"
                        style="font-size: 16px; line-height: 60px; padding-left: 10px;">费用</el-col>
                    <el-col :span="21" style="height: 170px; font-size: 16px; line-height: 60px; padding-left: 10px;">
                        <el-row>
                            <el-col :span="5">商品小计: &nbsp;&nbsp;￥{{ snackOrdersInfo.amount }}</el-col>
                            <el-col :span="8" :offset="8">服务费: &nbsp;&nbsp;￥1.00</el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="5">打包费用: &nbsp;&nbsp;￥0.00</el-col>
                            <el-col :span="8" :offset="8">&nbsp;&nbsp;&nbsp;总计: &nbsp;&nbsp;<span
                                    style="color: red;">￥{{ snackOrdersInfo.price }}</span></el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="5">支付渠道: &nbsp;&nbsp;{{ snackOrdersInfo.payChannel }}</el-col>
                            <el-col :span="8" :offset="7"> &nbsp;&nbsp;&nbsp;&nbsp;支付时间: &nbsp;&nbsp;{{ snackOrdersInfo.payTime }}</el-col>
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

        <!-- 弹窗组件-会员订单详情 -->
        <el-dialog v-model="dialogVisible_vip" title="订单信息" width="1000" draggable="true">
            <div style="width: 100%; height: 400px; border-radius: 5px;">
                <!-- <div class="fistRow"></div> -->
                <!-- 第一行 -->
                <el-row style="height: 50px; padding-bottom: 10px;">
                    <el-col :span="12" style="display: flex;line-height: 50px; padding-left: 10px;font-size: 16px;">
                        <p>订单号：<span style="color: black;font-weight: 600;"> {{ msOrdersInfo.ordersNumber }}</span></p>
                        <span style="display: block; margin-left: 15px;" class="el-tag-box">
                            <el-tag v-if="msOrdersInfo.status === 0" type="warning">未支付</el-tag>
                            <el-tag v-else type="primary">已支付</el-tag>
                        </span>
                    </el-col>
                    <el-col :span="12"
                        style="line-height: 50px; font-size: 16px;display: flex; justify-content: flex-end;padding-right: 15px;">
                        <p>下单时间： {{ msOrdersInfo.createTime }}</p>
                    </el-col>
                </el-row>
                <!-- 第二大行，详细信息 -->
                <el-row
                    style="border: 1px dashed #ccc; border-radius: 5px; padding-left: 15px; padding-right: 15px; padding-top: 10px; padding-bottom: 30px;">
                    <el-col :span="24">
                        <el-row style="height: 60px;line-height: 60px;font-size: 16px;">
                            <el-col :span="11" :offset="1">用户名:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ msOrdersInfo.userName
                                }}</el-col>
                            <el-col :span="9" :offset="3">手机号:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; {{ msOrdersInfo.userPhone
                                }}</el-col>
                        </el-row>
                        <el-row style="font-size: 16px; margin-top: 20px;">
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="2" :offset="1">商品信息:&nbsp;</el-col>
                                <el-col :span="21"> &nbsp;&nbsp;&nbsp;{{ msOrdersInfo.membershipName }}</el-col>
                            </el-row>
                            <el-row style="width: 100%; height: 60px; line-height: 60px;">
                                <el-col :span="20" :offset="1">价格:&nbsp; <span style="color: red;">￥ {{
                                        msOrdersInfo.price
                                        }}</span>
                                </el-col>
                            </el-row>
                        </el-row>
                    </el-col>
                </el-row>
                <!-- 第三大行，费用 -->
                <el-row style="border: 1px dashed #ccc; border-radius: 5px; border-top: none;">
                    <el-col :span="2" :offset="1"
                        style="font-size: 16px; line-height: 60px; padding-left: 10px;">费用</el-col>
                    <el-col :span="21" style="height: 110px; font-size: 16px; line-height: 60px; padding-left: 10px;">
                        <el-row>合计： &nbsp; <span style="color: red;">￥ {{ msOrdersInfo.price }}</span></el-row>
                        <el-row>
                            <el-col :span="5">支付渠道: &nbsp;&nbsp;{{ msOrdersInfo.payChannel }}</el-col>
                            <el-col :span="8" :offset="8">支付时间: &nbsp;&nbsp;{{ msOrdersInfo.payTime }}</el-col>
                        </el-row>
                    </el-col>
                </el-row>
            </div>
            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible_vip = false" type="primary" plain size="large">返回</el-button>
                </div>
            </template>
        </el-dialog>
    </div>
</template>

<style scoped>
* {
    user-select: none;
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

.order-box,
.order-snack,
.order-vip,
.order-others {
    height: 1000px;
}

.queryArea {
    padding-left: 15px;
}

/**标签页 */
.demo-tabs>.el-tabs__content {
    padding: 32px;
    color: #6b778c;
    font-size: 32px;
    font-weight: 600;
}

header {
    padding-top: 10px;
    padding-bottom: 5px;
    padding-left: 15px;
    /* border-bottom: 1px dashed #ccc; */
    margin-bottom: 30px;
}

:deep(.el-page-header__title) {
    font-size: 16px;
}

:deep(.el-icon) {
    font-size: 16px;
}
</style>