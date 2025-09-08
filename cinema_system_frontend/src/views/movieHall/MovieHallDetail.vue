<script setup>
import { ref, onMounted, onUnmounted, watch } from 'vue'
import { Back, Finished, DeleteFilled, EditPen, View } from '@element-plus/icons-vue'
import { Plus } from '@element-plus/icons-vue'
import { useRouter, useRoute } from 'vue-router'
import {
    getAllBoxByMhIdService,
    uploadPicToMovieHallService,
    updateBoxByIdService,
    addBoxInfoService,
    deleteBoxService,
} from '@/api/movieHallService'
import { getOrdersByBoxIdService, getAllIngOrdersByHallService, receiveOrderService, rejectOrderService } from '@/api/orderService.js'
import { judgeIsAnminService } from '@/api/employeeService.js'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
import empty from '@/img/empty.png'
const router = useRouter()
const route = useRoute()
const formData = ref({})  // 表单数据
const formRef = ref(null)
const currentSelectBox = ref()  // 当前选择对照订单的包厢id
const currentSelectBoxName = ref('')  // 当前对照组的名字
const currentSelectBoxOrders = ref([])  // 当前对照组的未接订单
const rejectFormData = ref({})   // 拒单原因填写
const rejectForm = ref(null)  // 文本域表单，拒单
const currentHallIngOrders = ref([])  // 当前影厅的所有未接单
// 获取当前影厅的所有未结单
const getAllIngOrdersByHall = async () => {
    const res = await getAllIngOrdersByHallService(route.query.mhId)
    if (res.code === 0) {
        currentHallIngOrders.value = res.data
    }
}
const rules = ref({
    name: [
        { required: true, message: '不能为空', trigger: 'blur' }
    ],
    price: [
        { required: true, message: '不能为空', trigger: 'change' }
    ],
    capacity: [
        { required: true, message: '不能为空', trigger: 'change' }
    ]
})
// 进入页面，先进行鉴权操作，如果不是高管或该影厅的管理员，直接拦截到上一个页面，并弹出错误提示
let timer
onMounted(async () => {
    // 获取该影厅的管理员id
    const res = await judgeIsAnminService(route.query.mhId)
    if (userStore.userInfo.role == 2 && userStore.userInfo.id != res.data) {
        ElNotification({
        title: '危险操作',
        message: '你没有权限，请勿越权操作',
        type: 'error',
     })
     timer = setTimeout(function() {
        router.replace('/movieHall')
     })
    }
})
// 页面销毁，将定时器同步销毁
onUnmounted(() => {
    clearTimeout(timer)
    timer = null
})
// 自定义文件上传
// 文件上传相关
// 接收文件上传组件
const imageUrl = ref('')
const posterUploadRef = ref(null)
const handleExceed = (files) => {
    posterUploadRef.value.clearFiles()
    nextTick(() => {
        posterUploadRef.value.handleStart(files[0])
    })
}

// 文件上传之前的判断
const beforeUpload = async (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 2) {
        ElMessage.error('海报大小不能超过2MB!')
        return false
    }
    return true
}
const handleHttpRequest = async (data) => {
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 发送请求
    const res = await uploadPicToMovieHallService(filedata)
    if (res.code === 0) {
        formData.value.pic = res.data
    }
}
const handleUploadFile = async (uploadFile) => {
    let url = URL.createObjectURL(uploadFile.raw)
    imageUrl.value = url
}

const isEdit = ref(true)
const dialogVisible = ref(false)
const boxList = ref(null)  // 影厅数据，包厢情况等
const currentAddress = ref('')
const getBoxList = async (mhId) => {
    const res = await getAllBoxByMhIdService(mhId)
    if (res.code === 0) {
        boxList.value = res.data
    }
}
onMounted(() => {
    let mhId = route.query.mhId
    currentAddress.value = route.query.address
    // 发送请求，获取该影厅的信息及对应的包厢信息
    getBoxList(mhId)
})
// 点击获取当前需要比对的订单
const getCurrentBoxIdOrders = async () => {
    getAllIngOrdersByHall()
    if (currentSelectBox.value != null) {
        const res = await getOrdersByBoxIdService(currentSelectBox.value)
        if (res.code === 0) {
            currentSelectBoxOrders.value = res.data
        }
    }
}
// 点击管理订单
const drawer = ref(false) // 抽屉控制
const handleClickOrderManage = () => {
    drawer.value = true
    getCurrentBoxIdOrders()
}
// 点击编辑
const handleClickEdit = (item) => {
    isEdit.value = true
    dialogVisible.value = true
    item.flag = item.status === 1 ? true : false
    // 监听状态的变化
    watch(formData, (newValue, oldValue) => {
        // 由于监听的是对象，newValue和oldValue其实是一样的，不过都是新数据，我们处理逻辑即可
        formData.value.status = formData.value.flag ? 1 : 0
    }, {
        deep: true
    })
    formData.value = item
    imageUrl.value = item.pic  // 图片回显
}
const handleUpdate = () => {
    formRef.value.validate().then(async (result) => {
        const res = await updateBoxByIdService(formData.value)
        if (res.code === 0) {
            ElMessage.success('修改成功')
            dialogVisible.value = false
        }
    }).catch(() => { })
}
// 点击新增
const handleClickAdd = () => {
    isEdit.value = false
    dialogVisible.value = true
    imageUrl.value = ''
    // 给默认数据
    formData.value = {
        movieHall: route.query.mhId,
        status: 1,
        flag: true,
        number: 0
    }
}
const handleAdd = () => {
    formRef.value.validate().then(async (result) => {
        const res = await addBoxInfoService(formData.value)
        if (res.code === 0) {
            ElMessage.success('添加成功')
            dialogVisible.value = false
            // 刷新列表
            getBoxList(route.query.mhId)
        }
    }).catch(() => { })
}
// 点击删除
const handleClickDelete = (id) => {
    ElMessageBox.confirm(
        '你确定要删除这条数据吗',
        '提示',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(async () => {
        const res = await deleteBoxService(id)
        if (res.code === 0) {
            ElMessage.success('删除成功')
            // 刷新数据
            getBoxList(route.query.mhId)
        }
    }).catch(() => { })
}
// 查看当前一个包厢的未完成订单,这里放在当前影厅订单中进行比对
const displayOrdersIng = async (item) => {
    currentSelectBox.value = item.id
    currentSelectBoxName.value = item.name
    getCurrentBoxIdOrders()
}
// 接单
const handleClickReceiveOrder = async (id) => {
    const res = await receiveOrderService(id)
    if (res.code === 0) {
        // 接单成功
        // 刷新当前包厢已接单和当前影厅未结单
        getCurrentBoxIdOrders()
        ElNotification({
            title: '操作成功',
            message: '您已成功接单',
            type: 'success',
            position: 'top-left'
        })
    }
}
// 拒单
const handelclickRejectOrder = async (id) => {
    if (rejectFormData.value.rejectReason == null || rejectFormData.value.rejectReason == '') {
        ElMessage.error('请填写拒单原因')
        return;
    }
    const res = await rejectOrderService({ id: id, reason: rejectFormData.value.rejectReason })
    if (res.code === 0) {
        ElNotification({
            title: '操作提示',
            message: '您已成功拒接一个订单',
            type: 'info',
            position: 'top-left'
        })
    }
    // 清空拒单原因
    rejectFormData.value.rejectReason = ''
    // 刷新列表
    getCurrentBoxIdOrders()
}
</script>

<template>
    <div>
        <header class="header" style="display: flex; justify-content: space-between;">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
            <div
                style="color: aliceblue; height: 45px;  line-height: 45px; margin-right: 30px; border-radius: 5px; background-color: rgba(135, 77, 241, .8); padding: 0px 15px;">
                {{ currentSelectBoxName || '未选择' }}</div>

        </header>
        <el-divider></el-divider>
        <section>
            <div class="topBox">
                <span style="color: green;">{{ currentAddress }}</span>
                <div class="operatorBox">
                    <el-tooltip content="订单管理" placement="top">
                        <el-button @click="handleClickOrderManage" circle type="primary" :icon="Finished" size="large"
                            style="margin-right: 20px; transform: translateY(-6px);"></el-button>
                    </el-tooltip>
                    <el-tooltip content="添加包厢" placement="top">
                        <el-button circle type="primary" :icon="Plus" size="large"
                            style="margin-right: 20px; transform: translateY(-6px);"
                            @click="handleClickAdd"></el-button>
                    </el-tooltip>
                </div>
            </div>
        </section>
        <el-scrollbar height="710">
            <main style="margin-top: 20px; overflow: hidden;border-radius: 5px; padding: 10px 30px;">
                <div class="snackItemBox" v-for="item in boxList" :key="item.id">
                    <div class="imgBox">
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
                        <div style="width: 35%; display: flex; justify-content: space-between;">
                            <div>
                                <el-icon color="rgb(67, 67, 66)" size="20" @click="displayOrdersIng(item)">
                                    <View />
                                </el-icon>
                            </div>
                            <div>
                                <el-icon color="rgb(67, 67, 66)" size="20" @click="handleClickEdit(item)">
                                    <EditPen />
                                </el-icon>
                            </div>
                            <div>
                                <el-icon color="rgb(67, 67, 66)" size="20" @click="handleClickDelete(item.id)">
                                    <DeleteFilled />
                                </el-icon>
                            </div>
                        </div>
                    </div>
                </div>
            </main>

            <!-- 抽屉组件，展示该影厅的所有待接单 -->
            <el-drawer v-model="drawer" title="待接单" direction="btt" :with-header="true" size="750">
                <div style="width: 100%;border-radius: 8px; padding: 0px 15px;" v-if="true">
                    <!-- 包厢今天的所有订单 -->
                    <div class="firstRow">
                        <p
                            style="font-size: 18px; color: orange; padding-left: 15px; height: 40px; line-height: 40px;margin-bottom: 10px;">
                            🚩该包厢今天的订单</p>
                        <el-table style="font-size: 16px;" :data="currentSelectBoxOrders">
                            <el-table-column label="编号" type="index" width="60"></el-table-column>
                            <el-table-column label="用户名" prop="userName"></el-table-column>
                            <el-table-column label="下单时间" prop="createTime"></el-table-column>
                            <el-table-column label="开始时间" prop="startTime"></el-table-column>
                            <el-table-column label="时长" prop="span"></el-table-column>
                            <el-table-column label="电影信息">
                                <template #default="scope">
                                    <span>{{ scope.row.movieName ? scope.row.movieName : '用户自选' }}</span>
                                </template>
                            </el-table-column>
                            <el-table-column label="包厢信息" prop="boxName"></el-table-column>
                            <el-table-column label="备注" prop="remark"></el-table-column>
                            <el-table-column label="审核状态">
                                <template #default="scope">
                                    <!-- <span v-if="scope.row.checking == null"></span> -->
                                    <span v-if="scope.row.checking === 0" style="color: red;">审核中</span>
                                    <span v-else style="color: green;">已通过</span>
                                </template>
                            </el-table-column>
                            <el-table-column label="支付状态">
                                <template #default="scope">
                                    <div style="width: 100px; color: green;" v-if="scope.row.status === 1"> 已支付 </div>
                                    <div style="width: 100px; color: red;" v-else> 未支付 </div>
                                </template>
                            </el-table-column>
                        </el-table>
                    </div>
                    <!-- 影厅今天的所有未接单 -->
                    <div class="secondRow">
                        <p
                            style="font-size: 18px; color: orange; padding-left: 15px; height: 40px; line-height: 40px;margin-bottom: 10px;">
                            📜该影厅当前未接单</p>
                        <el-table style="font-size: 16px;" :data="currentHallIngOrders">
                            <el-table-column label="编号" type="index" width="60"></el-table-column>
                            <el-table-column label="用户名" prop="userName"></el-table-column>
                            <el-table-column label="下单时间" prop="createTime"></el-table-column>
                            <el-table-column label="开始时间" prop="startTime"></el-table-column>
                            <el-table-column label="时长" prop="span"></el-table-column>
                            <el-table-column label="电影信息">
                                <template #default="scope">
                                    <span>{{ scope.row.movieName ? scope.row.movieName : '用户自选' }}</span>
                                </template>
                            </el-table-column>
                            <el-table-column label="包厢信息" prop="boxName"></el-table-column>
                            <el-table-column label="备注" prop="remark"></el-table-column>
                            <el-table-column label="审核状态">
                                <template #default="scope">
                                    <!-- <span v-if="scope.row.checking == null"></span> -->
                                    <span v-if="scope.row.checking === 0" style="color: red;">审核中</span>
                                    <span v-else style="color: green;">已通过</span>
                                </template>
                            </el-table-column>
                            <el-table-column label="操作">
                                <template #default="scope">
                                    <el-button type="success"
                                        @click="handleClickReceiveOrder(scope.row.id)">接单</el-button>
                                    <el-button type="danger"
                                        @click="handelclickRejectOrder(scope.row.id)">拒单</el-button>
                                </template>
                            </el-table-column>
                        </el-table>
                    </div>
                    <!-- 拒单原因填写 -->
                    <div style="margin-top: 100px; width: 100%; height: 60px; border-radius: 3px;">
                        <el-form ref="rejectForm" :model="rejectFormData" label-position="top">
                            <el-form-item label="拒单原因" prop="reason">
                                <el-input v-model="rejectFormData.rejectReason"
                                    style="width: 100%; height: 40px;"></el-input>
                            </el-form-item>
                        </el-form>
                    </div>

                </div>
                <el-empty description="暂无订单" v-else></el-empty>
            </el-drawer>

            <!-- 弹窗组件，修改和添加包厢信息 -->
            <el-dialog v-model="dialogVisible" title="操作" width="800" draggable>
                <div style="width: 100%; border: 1px solid #ccc; border-radius: 8px; padding: 15px;">
                    <el-form :model="formData" label-position="top" ref="formRef" :rules="rules">
                        <el-form-item label="包厢名称" prop="name">
                            <el-input type="text" size="large" v-model="formData.name" style="width: 240px"></el-input>
                        </el-form-item>
                        <!-- 由于与新增公用一个弹层，故必须能够更换图片 -->
                        <div style="display: flex; justify-content: space-between;">
                            <el-form-item label="包厢图片">
                                <!-- <div style=" width: 50%; height: 200px; border: 1px solid #ccc; border-radius: 2px; overflow: hidden;">
                                <img :src="snack" alt="snack" style="width: 100%; border-radius: inherit;">
                            </div> -->
                                <!-- 文件上传, 这里不与表单数据相绑定 -->
                                <el-upload class="avatar-uploader" ref="posterUploadRef" :limit="1"
                                    :on-exceed="handleExceed" :auto-upload="true" :show-file-list="true"
                                    :before-upload="beforeUpload" :http-request="handleHttpRequest"
                                    :on-change="handleUploadFile">
                                    <img v-if="imageUrl" :src="imageUrl" class="avatar" />
                                    <el-icon v-else class="avatar-uploader-icon">
                                        <Plus />
                                    </el-icon>
                                </el-upload>
                            </el-form-item>
                            <el-form-item label="包厢描述" style="margin-right: 40px;">
                                <el-input type="textarea" v-model="formData.description" style="width: 400px;"
                                    rows="8"></el-input>
                            </el-form-item>
                        </div>
                        <el-form-item label="包厢类型">
                            <el-select v-model="formData.type" size="large" style="width: 240px">
                                <el-option label="大包" value="大包" />
                                <el-option label="中包" value="中包" />
                                <el-option label="小包" value="小包" />
                            </el-select>
                        </el-form-item>
                        <div style="display: flex; justify-content: space-between; margin-top: 30px;">
                            <el-form-item label="每小时价格" prop="price">
                                <el-input-number v-model="formData.price" :precision="2" :step="1" :min="0" :max="10000"
                                    size="large" />
                            </el-form-item>
                            <el-form-item label="可容纳人数" prop="capacity" style="margin-right: 50px;">
                                <el-input-number v-model="formData.capacity" :step="1" :min="0" :max="100"
                                    size="large" />
                            </el-form-item>
                        </div>
                        <div style="display: flex; justify-content: space-between;">
                            <!-- <el-form-item label="购买人数" v-if="formData.count">
                                <el-tag type="success">{{ formData.count }}</el-tag>
                            </el-form-item> -->
                            <el-form-item label="状态">
                                <div style="margin-right: 140px;">
                                    <el-switch v-model="formData.flag" class="ml-2"
                                        style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949" />
                                </div>
                            </el-form-item>
                        </div>
                    </el-form>
                </div>
                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="dialogVisible = false">取消</el-button>
                        <el-button type="primary" @click="handleUpdate" v-if="isEdit">
                            提交修改
                        </el-button>
                        <el-button type="primary" @click="handleAdd" v-else>
                            提交
                        </el-button>
                    </div>
                </template>
            </el-dialog>

        </el-scrollbar>
    </div>
</template>

<style scoped>
.firstRow {
    margin-bottom: 30px;
}

.secondRow {
    margin-top: 60px;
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