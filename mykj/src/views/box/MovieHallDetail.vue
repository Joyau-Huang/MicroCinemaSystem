<script setup>
import { ref, onMounted, watch } from 'vue'
import { Back, Finished, DeleteFilled, EditPen, View, SuccessFilled } from '@element-plus/icons-vue'
import { Plus } from '@element-plus/icons-vue'
import { useRouter, useRoute } from 'vue-router'
import { getAllBoxByMhIdService } from '@/api/movieHallService.js'
import { addBoxReserveOrderService } from '@/api/orderService.js'
import { useUserStore } from '@/stores'
import empty from '@/img/empty.png'
import { useGlobalFlag } from '@/stores'
const gf = useGlobalFlag()
const userStore = useUserStore()
const router = useRouter()
const route = useRoute()
const boxList = ref([])
const dialogVisible = ref(false)
const drawer = ref(false)
const formRef = ref(null)
const rule = ref({
    startTime: [
        { required: true, message: '必填项', trigger: 'blur' }
    ],
    span: [
        { required: true, message: '必填项', trigger: 'change' }
    ]
})
const formdata = ref({
    startTime: '',   // 开始时间，毫秒值
    span: 1,
    remark: ''
})
const getBoxList = async () => {
    const res = await getAllBoxByMhIdService(route.query.mhId)
    if (res.code === 0) {
        boxList.value = res.data
    }
}
onMounted(() => {
    getBoxList()
})
// 查看当前一个包厢的未完成订单
const displayOrdersIng = (id) => {
    ElMessage.success('查看' + id + '包厢的未完成订单')
    // 问题，dialog与抽屉不能同时打开，解决方案，推荐安装贴图软件，这里不做解决
}


const parmas = ref({
    userName: userStore.userInfo.nickname,
    userPhone: userStore.userInfo.phone,
    userId: userStore.userInfo.id,
    ordersType: '包厢预定',
    movieHall: route.query.mhId,
    hallAddress: route.query.address
})
// 点击预定按钮
const handleClickXiaDanYdBtn = (item) => {
    dialogVisible.value = true
    console.log(item);
    // 组装参数
    parmas.value.boxId = item.id
    parmas.value.movieId = gf.myMovieSelection.movieId
    parmas.value.movieName = gf.myMovieSelection.movieName
    parmas.value.boxImg = item.pic
    parmas.value.price = item.price
    parmas.value.boxName = item.name
}
// 点击下单
const handleClickAddOrder = (item) => {
    // 组装参数
    parmas.value.startTime = formdata.value.startTime
    parmas.value.span = formdata.value.span
    parmas.value.remark = formdata.value.remark
    // 校验表单
    formRef.value.validate(async (result) => {
        const res = await addBoxReserveOrderService(parmas.value)
        if (res.code === 0) {
            ElNotification({
                title: '下单成功',
                message: '请前往我的订单及时付款',
                type: 'success',
            })
        }
        dialogVisible.value = false
    }).catch(() => { })
}
// 查看包厢详情
const currentItem = ref({})
const handleBoxDetail = (item) => {
    drawer.value = true
    currentItem.value = item
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
        </header>
        <el-divider></el-divider>
        <el-scrollbar height="710">
            <main style="margin-top: 20px; overflow: hidden;border-radius: 5px; padding: 10px 30px;">
                <div class="snackItemBox" v-for="item in boxList" :key="item.id">
                    <div class="imgBox" @click="handleBoxDetail(item)">
                        <img :src="item.pic || empty" alt="item">
                    </div>
                    <div class="snackName">
                        <div style="width: 80%; margin-right: 30px;">{{ item.name }}</div>
                        <span style="display: block; width: 20%; padding-right: 20px;">
                            <el-tag type="success" size="large">{{ item.type }}</el-tag>
                        </span>
                    </div>
                    <div class="snackPrice">
                        <div class="price">￥{{ item.price }} / 小时</div>
                        <div class="count">{{ item.number }}人购买</div>
                    </div>
                    <div class="snackOperator">
                        <div class="status">
                            <span style="color: green;" v-if="item.status === 1">{{ item.status === 1 ?
                                '正常' : '维修中' }}</span>
                            <span style="color: red;" v-else>{{ item.status === 1 ? '正常' : '维修中' }}</span>
                        </div>
                        <div style="width: 15%; display: flex; justify-content: flex-end;">
                            <div v-if="item.status === 1" @click="handleClickXiaDanYdBtn(item)">
                                <el-tooltip content="预定" placement="left">
                                    <el-icon color="green" size="20">
                                        <SuccessFilled />
                                    </el-icon>
                                </el-tooltip>
                            </div>
                        </div>
                    </div>
                </div>
                <!-- 弹层 -->
                <el-dialog v-model="dialogVisible" title="包厢预定" width="700">
                    <el-form :model="formdata" label-position="top" ref="formRef" :rules="rule">
                        <!-- 填写预定开始时间 ，时间跨度，备注信息 -->
                        <el-form-item label="预定时间" prop="startTime">
                            <el-date-picker v-model="formdata.startTime" type="datetime" placeholder=""
                                format="YYYY/MM/DD hh:mm:ss" value-format="x" />
                        </el-form-item>
                        <el-form-item label="预定时长" prop="span">
                            <el-input-number v-model="formdata.span" :step="0.5" :precision="1" :min="0.5" :max="12" />
                        </el-form-item>
                        <el-form-item label="添加备注">
                            <el-input v-model="formdata.remark"></el-input>
                        </el-form-item>

                    </el-form>
                    <template #footer>
                        <div class="dialog-footer">
                            <el-button @click="dialogVisible = false">取消</el-button>
                            <el-button type="primary" @click="handleClickAddOrder(item)">
                                下单
                            </el-button>
                        </div>
                    </template>
                </el-dialog>

                <!-- 抽屉，展示包厢详情 -->
                <el-drawer v-model="drawer" title="基本信息" direction="btt" size="50%">
                    <div style="width: 100%; display: flex; justify-content: flex-start;">
                        <div style="width: 520px; height: 330px; background-color: pink; border-radius: 5px; overflow: hidden;">
                            <img :src="currentItem.pic" alt="" style="width: 100%; height: 100%; border-radius: inherit;">
                        </div>
                        <div style="margin-left: 30px;">
                            <p class="fontClass" style="font-weight: 600;">{{ currentItem.name }}</p>
                            <p class="fontClass">{{ currentItem.description }} </p>
                            <p class="fontClass"> <span>最多可容纳人数：</span> {{ currentItem.capacity }}<span>人</span></p>
                            <p class="fontClass"> <span>价格：</span> <span style="color: red;">{{ '￥' + currentItem.price + ' / 小时' }}</span> </p>
                        </div>
                    </div>
                </el-drawer>
            </main>
        </el-scrollbar>
    </div>
</template>

    <style scoped>

.fontClass {
    font-size: 17px;
    color: #3a3a3a;
    height: 40px;
    line-height: 40px;
    margin-bottom: 30px;
}
    /**文件上传 */
    :deep(.avatar-uploader .avatar) {
        width: 178px;
        height: 178px;
        display: block;
    }

    :deep(.avatar-uploader .el-upload) {
        border: 1px dashed var(--el-border-color);
        /* border: 1px dashed #ccc; */
        border-radius: 6px;
        cursor: pointer;
        position: relative;
        overflow: hidden;
        transition: var(--el-transition-duration-fast);
    }

    :deep(.avatar-uploader .el-upload:hover) {
        border-color: var(--el-color-primary);
    }

    :deep(.el-icon.avatar-uploader-icon) {
        font-size: 28px;
        color: #8c939d;
        width: 178px;
        height: 178px;
        text-align: center;
    }

    * {
        user-select: none;
    }

    .topBox {
        width: 100%;
        height: 50px;
        padding: 10px 15px;
        display: flex;
        justify-content: space-between;
        /* transform: translateY(-10px); */
    }

    .header {
        width: 100%;
        height: 30px;
        margin-bottom: 20px;
        display: flex;
        justify-content: flex-start;
        padding-left: 10px;
        /* line-height: 30px; */
        padding-top: 5px;
    }

    /**展示盒子样式 */
    .snackItemBox {
        float: left;
        /* background-color: rgb(67, 67, 66); */
        margin-right: 50px;
        margin-bottom: 50px;
        width: 310px;
        /* height: 270px; */
        height: 380px;
        /* background-color: pink; */
        border-radius: 8px;
        transition: all .3s;
        border: 1px solid #ccc;
    }

    .imgBox {
        width: 100%;
        height: 260px;
        /* background-color: aquamarine; */
        border-radius: inherit;
        border-bottom-right-radius: 0;
        border-bottom-left-radius: 0;
        overflow: hidden;
    }

    .imgBox img {
        width: 100%;
        border-radius: inherit;
        /**稍微偏上一些 */
        transform: translateY(-20px);
    }

    .snackItemBox:nth-of-type(4n) {
        margin-right: 0px;
    }

    .snackItemBox:hover {
        cursor: pointer;
        transform: translate(2px, -2px);
    }

    .snackName {
        width: 100%;
        height: 40px;
        /* background-color: aqua; */
        border-radius: inherit;
        text-align: left;
        padding-left: 5px;
        line-height: 40px;
        color: #3a3a3a;
        font-size: 16px;
        white-space: nowrap;
        overflow: hidden;
        display: flex;
        justify-content: space-between;
    }

    .snackPrice {
        width: 100%;
        border-radius: inherit;
        /* background-color: papayawhip; */
        height: 40px;
        display: flex;
        line-height: 40px;
        justify-content: space-between;
    }

    .snackItemBox .price {
        flex: 2;
        padding-left: 5px;
        color: orangered;
        font-weight: 600;
        font-size: 17px;
        /* border: 1px solid black; */
    }

    .snackItemBox .count {
        flex: 1;
        /* padding-left: 95px; */
        padding-left: 60px;
        font-size: 15px;
        color: #747474;
        /* border: 1px solid black; */
    }

    .snackOperator {
        width: 100%;
        height: 38px;
        border-radius: inherit;
        border-top-left-radius: 0px;
        border-top-right-radius: 0px;
        /* background-color: #ccc; */
        padding-top: 8px;
        display: flex;
        justify-content: space-between;
        border-top: 1px dashed #ccc;
        padding-right: 20px;
    }

    .snackOperator .status {
        display: flex;
        justify-content: center;
        /* border: 1px solid black; */
        padding-left: 10px;
        /* transform: translateY(-5px); */
    }
</style>