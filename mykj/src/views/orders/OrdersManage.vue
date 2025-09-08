<script setup>
import { ref, watch, onMounted, onUnmounted } from 'vue'
import { Refresh, InfoFilled, Filter, Delete, StarFilled } from '@element-plus/icons-vue'
import alipayIcon from '@/img/pay/alipay.png'
import weChatPayIcon from '@/img/pay/wechatPay.png'
import unionPayIcon from '@/img/pay/unionPay.png'
import { getBaseOrderInfoListService, 
    settingsOrdersTypeService, 
    cancelOrdersService,
    getboxOrderInfoByIdService,
    getMembershipOrderInfoByIdService,
    getSnackOrderInfoByIdService,
    deleteRejectOrdersService,
    wechatPayService
 } from '@/api/orderService.js'
import { useRouter } from 'vue-router'
const router = useRouter()
import { useUserStore } from '@/stores'
const userStore = useUserStore()
const dialogVisible = ref(false)  // 弹层，支付
const dialogVisible_movie = ref(false)  // 弹层，包厢订单信息
const dialogVisible_vip = ref(false)  // 弹层，会员订单详情
const dialogVisible_snack = ref(false)  // 弹层，零食订单详情
const refreshLoading = ref(false)
// 假数据， 全局订单状态，待支付0，已支付1, 已取消2
const orders = ref([])
// 获取基础订单数据
const getOrders = async () => {
    const res = await getBaseOrderInfoListService(userStore.userInfo.id)
    if (res.code === 0) {
        orders.value = res.data
    }
}
onMounted(() => {
    getOrders()
})
// 暂存当前选择的订单信息,一行表格数据
const myRow = ref()
const countdown = ref('00:15:00'); // 初始化倒计时的时间
let timer = null; // 定义变量接收定时器
// 订单倒计时逻辑， from deepSeek
const startCountdown = (expireTime) => {
    if(timer != null) {
        clearInterval(timer)  // 如果定时器不为空，则先清空原来的定时器，防止多开
    }
      timer = setInterval(() => {
        const now = new Date().getTime();
        const distance = expireTime - now;
        if (distance <= 0) {
          clearInterval(timer);
          countdown.value = '00:00:00';  // 置0
          // 取消订单的逻辑，不在前端直接发起请求，而是通过后端定时任务进行处理
        } else {
          const hours = Math.floor((distance % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60));
          const minutes = Math.floor((distance % (1000 * 60 * 60)) / (1000 * 60));
          const seconds = Math.floor((distance % (1000 * 60)) / 1000);
          countdown.value = `${String(hours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
        }
      }, 1000);
    };
// 点击立即支付
const handleClickPayBtn = (row) => {
    dialogVisible.value = true
    myRow.value = row
    startCountdown(new Date(myRow.value.expireTime).getTime());  // 开始倒计时
}
// 关闭弹窗，清空定时器
const handleCloseDialog = () => {
    clearInterval(timer)
}
// 判断订单是否过期,参数， ISO 8601格式的时间字符串, from deepseek
const isExpire = (time) => {
    const expireDate = new Date(time);
  const now = new Date();
  return expireDate < now;
}
// 选择支付宝支付
const handleClickAlipay = async () => {
    // 发送请求之前判断该订单是否已经过期，因为过期后端由定时任务维护，有一定延迟，前端需要做校验
    if(isExpire(myRow.value.expireTime)) {
        ElMessage.error('该订单已过期，请重新下单')
        dialogVisible.value = false
        return;
    }

    // 由于pay方法只支持接收单个参数，即订单号，但是订单的唯一性定位还需要类型，所有这里先向后端传递订单类型
    const res = await settingsOrdersTypeService(myRow.value.ordersType)
    if (res.code === 0) {
        // 后端的流实在这个接口中获取的，所以表单会渲染在这个页面
        window.open('http://localhost:80/user/alipay/pay?ordersNumber=' + myRow.value.ordersNumber)
        // 打开支付页面就直接清除定时器
        clearInterval(timer)
    }
}

// 使用微信支付，后端是模拟的
const handleClickWechatPay = async () => {
    if(isExpire(myRow.value.expireTime)) {   // 订单有效性校验
        ElMessage.error('该订单已过期，请重新下单')
        dialogVisible.value = false
        return;
    }
    // 由于后端是模拟的，所有可以直接传递类型和订单号，就可以直接确定唯一的一个订单，比支付宝灵活
    const res = await wechatPayService(myRow.value.ordersType, myRow.value.ordersNumber)
    if(res.code === 0) {
        ElMessage.success('支付成功')
        getOrders()
    }
    setTimeout(() => {
        dialogVisible.value = false
    }, 2000)
}
// 点击查看详情
const handleClickDetail = (orderId, orderType) => {
    router.push({
        path: '/ordersDetail',
        query: {
            orderId: orderId,
            orderType: orderType
        }
    })
}
// 取消订单
const cancelOrders = (id, ordersType) => {
    ElMessageBox.confirm(
        '你确定要取消这个订单吗？',
        '提醒',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(async () => {
        const res = await cancelOrdersService({ id: id, ordersType: ordersType })
        if (res.code === 0) {
            ElMessage({
                type: 'success',
                message: '订单取消成功',
            })
            clearInterval(timer)  // 清除定时器
            getOrders()  // 刷新订单列表
        }
    }).catch(() => { })
}
// 点击刷新按钮
const handleClickRefresh = () => {
    refreshLoading.value = true
    setTimeout(function() {
        getOrders()
        ElMessage.success('获取订单成功')
        refreshLoading.value = false
    }, 1500)
}
// 点击查看详情
const boxOrdersInfo = ref({})  // 定义变量记录当前查看的订单数据
const snackOrdersInfo = ref({})  // 定义变量记录当前查看的订单数据
const msOrdersInfo = ref({})  // 定义变量记录当前查看的订单数据
const handleClickView = async(row) => {
    console.log(row);
    let orderType = row.ordersType
    if(orderType === '会员购买') {
        const res = await getMembershipOrderInfoByIdService(row.id)
        if(res.code === 0) {
            msOrdersInfo.value = res.data
            dialogVisible_vip.value = true
        }
    }else if(orderType === '包厢预定') {
        const res = await getboxOrderInfoByIdService(row.id)
        if(res.code === 0) {
            boxOrdersInfo.value = res.data
            dialogVisible_movie.value = true
        }
    }else {
        const res = await getSnackOrderInfoByIdService(row.id)
        if(res.code === 0) {
            snackOrdersInfo.value = res.data
            dialogVisible_snack.value = true
        }
    }
}
// 过滤已经支付完成的订单
const filterPayedOrders = () => {
    orders.value = orders.value.filter(item => item.status != 1)
}
// 过滤已经完成的订单
const filterFinishOrders = () => {
    orders.value = orders.value.filter(item => item.finished != 1)
}
// 删除已拒单的历史记录
const removeRejectOrders = async() => {
    // 订单表的批量删除
    let rejectOrder = []
    rejectOrder = orders.value.filter(item => item.checking === 2)
    let ids = []
    if(rejectOrder != null && rejectOrder.length > 0) {
        for(let i = 0;i < rejectOrder.length;i++) {
            ids.push(rejectOrder[i].id)
        }
    }
    console.log(ids);
    if(ids == null || ids.length == 0) {
        ElMessage.info('你还没有被拒绝的订单哦')
        return; // 该用户没有已拒单
    }
    const res = await deleteRejectOrdersService(ids)
    if(res.code === 0) {
        ElMessage.success('删除成功')
        getOrders() // 刷新列表
    }
}
  // 组件卸载时清除定时器
  onUnmounted(() => {
      if (timer) {
        clearInterval(timer);
      }
    });
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden; padding: 30px 30px;">
        <header style="width: 100%; height: 50px; margin-bottom: 30px; display: flex; justify-content: space-between;">
            <div style="min-width: 1300px; margin-right: 100px;">
                    <el-alert title="您的订单都将在这里展示,请注意, 下单后请尽快支付, 订单在下单后15分钟内未支付, 将自动取消, 订单取消后, 无法找回, 需要重新下单，包厢订单由于需要审核，它将在审核通过后再开始计时" type="warning" />
                </div>
                <div style="height: 100%; margin-right: 50px;">
                    <el-tooltip content="删除已拒单历史记录" placement="left">
                    <el-button @click="removeRejectOrders" type="danger" size="large" circle :icon="Delete" style="margin-right: 20px;"></el-button>
                   </el-tooltip>
                   <el-tooltip content="过滤已支付订单" placement="top">
                    <el-button @click="filterPayedOrders" type="primary" size="large" circle :icon="Filter" style="margin-right: 20px;"></el-button>
                   </el-tooltip>
                   <el-tooltip content="过滤已完成订单" placement="top">
                    <el-button @click="filterFinishOrders" type="primary" size="large" circle :icon="StarFilled" style="margin-right: 20px;"></el-button>
                   </el-tooltip>
                    <el-button @click="handleClickRefresh" size="large" type="success" circle :icon="Refresh" :loading="refreshLoading"></el-button>
                </div>
        </header>
        <div class="tableBox">
            <el-table :data="orders" :default-sort="{ prop: 'createTime', order: 'descending' }"  stripe style="width: 100%; font-size: 16px;" v-if="orders.length > 0">
                <el-table-column type="index" width="70" />
                <el-table-column  width="80">
                    <template #default="scope">
                        <el-button type="primary" circle :icon="InfoFilled" plain @click="handleClickView(scope.row)"></el-button>
                    </template>    
                </el-table-column>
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
                        <span v-if="scope.row.finished === 0" style="color: pink;">待完成</span>
                        <span v-else style="color: green;">已完成</span>
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="创建时间" sortable min-width="120" />
                <el-table-column fixed="right" label="操作" min-width="150">
                    <template #default="scope">
                       <div style="display: flex; justify-content: space-between;">
                        <div v-if="scope.row.status === 0 && (scope.row.checking === 1 || scope.row.checking == null)">
                            <el-button type="primary" @click="handleClickPayBtn(scope.row)">
                                立即支付
                            </el-button>
                            <el-button type="danger"
                                @click="cancelOrders(scope.row.id, scope.row.ordersType)">取消订单</el-button>
                        </div>
                       </div>
                        <!-- <div v-else>
                            <el-button type="primary" @click="handleClickDetail(scope.row.id, scope.row.ordersType)">
                                查看详情
                            </el-button>
                        </div> -->
                        <!-- <el-button type="danger">删除记录</el-button> -->
                    </template>
                </el-table-column>
            </el-table>
            <el-empty v-else description="暂无数据..."></el-empty>
        </div>

        <!-- 弹框组件，选择支付通道 -->
        <el-dialog v-model="dialogVisible" title="订单支付" width="800" draggable :before-close="handleCloseDialog">
            <div class="dialogBody">
                <div class="infoBox">
                    <h3 class="one">支付订单</h3>
                    <p class="two">支付剩余时间：<span style="color: orange;">{{ countdown }}</span> </p>
                    <p class="three">{{ myRow.price }}元</p>
                    <p class="four">订单号：{{ myRow.ordersNumber }}</p>
                </div>
                <div class="payChannelBox">
                    <div class="payChannel" @click="handleClickAlipay">
                        <img class="payIcon1" :src="alipayIcon" alt="alipay">
                    </div>
                    <div class="payChannel" @click="handleClickWechatPay">
                        <img class="payIcon2" :src="weChatPayIcon" alt="wechatPay">
                    </div>
                    <div class="payChannel">
                        <img class="payIcon3" :src="unionPayIcon" alt="unionPay">
                    </div>
                </div>
            </div>
            <template #footer>
                <div class="dialog-footer">
                    <el-button @click="dialogVisible = false">取消</el-button>
                </div>
            </template>
        </el-dialog>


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
                <!--第四大行，拒单原因-->
                <el-row v-if="boxOrdersInfo.reason" style="margin-top: 10px; border-radius: 5px; border-top: none; background-color: pink;padding: 15px 0px;">
                    <span style="padding-left: 30px;">拒单原因：</span>
                    <span>{{ boxOrdersInfo.reason }}</span>
                </el-row>
            </div>
            <template #footer>
                <div class="dialog-footer" style="margin-top: 50px;">
                    <el-button @click="dialogVisible_movie = false" type="primary" plain size="large">返回</el-button>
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
    </div>
</template>

<style scoped>
.dialogBody {
    width: 100%;
    border-radius: 5px;
}

.dialogBody .infoBox {
    width: 100%;
    height: 200px;
}

.one {
    text-align: center;
    height: 50px;
    line-height: 50px;
    font-size: 24px;
}

.two,
.four {
    height: 30px;
    line-height: 30px;
    font-size: 18px;
    color: #ccc;
    text-align: center;
    margin-top: 10px;
}

.three {
    height: 60px;
    line-height: 60px;
    text-align: center;
    font-size: 26px;
    color: black;
}

.dialogBody .payChannelBox {
    padding-top: 15px;
    padding-left: 15px;
    margin-top: 30px;
    margin-bottom: 15px;
    width: 100%;
    overflow: hidden;
}

.dialogBody .payChannelBox .payChannel {
    float: left;
    margin-right: 20px;
    margin-bottom: 20px;
    width: 100px;
    height: 50px;
    border: 1px solid #f4f3f3;
    border-radius: 8px;
    background-color: rgb(255, 255, 255);
    cursor: pointer;
    overflow: hidden;
    transition: all .5s;
}

.dialogBody .payChannelBox .payChannel:hover {
    box-shadow: rgba(0, 0, 0, 0.1) 0px 4px 12px;
}

.dialogBody .payChannelBox .payIcon1 {
    width: 100%;
    border-radius: inherit;
    transform: translate(0px, -24px);
}

.dialogBody .payChannelBox .payIcon2 {
    width: 100%;
    border-radius: inherit;
    transform: translate(0px, -12px);
}

.dialogBody .payChannelBox .payIcon3 {
    width: 50%;
    border-radius: inherit;
    transform: translate(23px, 2px);
}

.tableBox {
    width: 99%;
    border-radius: 2px;
}
</style>