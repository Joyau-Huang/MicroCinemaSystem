<script setup>
import { ref, onMounted, watch } from 'vue'
import { EditPen, DeleteFilled, Plus } from '@element-plus/icons-vue'
import snack from '@/img/empty.png'
import {
    getAllSnackDataService,
    uploadPicToSnackService,
    updateSnackInfoService,
    addSnackInfoService,
    deleteSnackInfoService
} from '@/api/snackService.js'
const formData = ref({}) // 修改和新增表单的数据
const allData = ref([])
const snackList = ref([])
const fruitList = ref([])
const waterList = ref([])
const formRef = ref(null)
const rules = ref({
    name: [
        { required: true, message: '不能为空', trigger: 'blur' }
    ],
    category: [
        { required: true, message: '不能为空', trigger: 'change' }
    ],
    price: [
        { required: true, message: '不能为空', trigger: 'blur' }
    ]
})
// 拉取列表
const getSnackData = async() => {
     // 拉取全部数据（零食加水果加饮料）
     const res = await getAllSnackDataService()
    if (res.code === 0) {
        allData.value = res.data
    }
    // 分别计算三种数据的值
    snackList.value = allData.value.filter(item => item.category === '零食')
    fruitList.value = allData.value.filter(item => item.category === '水果')
    waterList.value = allData.value.filter(item => item.category === '饮料')
}
onMounted(() => {
   getSnackData()
})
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

// 自定义文件上传
const handleHttpRequest = async (data) => {
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 发送请求
    const res = await uploadPicToSnackService(filedata)
    if (res.code === 0) {
        formData.value.pic = res.data
    }
}
const handleUploadFile = async (uploadFile) => {
    let url = URL.createObjectURL(uploadFile.raw)
    imageUrl.value = url
}
// 弹框
const dialogVisible = ref(false)
// 判断当前弹框时修改还是新增，以确定按钮文字，和执行操作
const dvIsEdit = ref(true)   // 默认是编辑
const handleClickEdit = (item) => {
    dialogVisible.value = true
    dvIsEdit.value = true
    // 添加状态属性
    item.flag = item.status === 1 ? true : false
    // 监听状态的变化
    watch(formData, (newValue, oldValue) => {
        // 由于监听的是对象，newValue和oldValue其实是一样的，不过都是新数据，我们处理逻辑即可
        formData.value.status = formData.value.flag ? 1 : 0

    }, {
        deep: true
    })
    formData.value = item
    imageUrl.value = item.pic
}
// 取消编辑
const handleClickCancel = () => {
    // 把formData进行清理，防止对新增操作造成影响,必须保留flag,才能在新增的时候对flag进行监听
    formData.value = {
        status: 1,
        flag: true
    }
    dialogVisible.value = false
}
// 修改信息
const updateInfo = () => {
    // 校验
    formRef.value.validate().then(async(result) => {
         // 修改信息
    const res = await updateSnackInfoService(formData.value)
    if (res.code === 0) {
        // 修改成功
        ElMessage.success('修改成功')
    }
    dialogVisible.value = false
    }).catch(() => {
        
    })
}
// 处理添加
const handleClickAdd = () => {
    dialogVisible.value = true
    dvIsEdit.value = false
    imageUrl.value = ''
    formData.value = {  // 默认数据
        status: 1,
        flag: true
    }
}
const handleAdd = () => {
    // 校验
    formRef.value.validate().then(async() => {
        // 校验通过
        const res = await addSnackInfoService(formData.value)
        if(res.code === 0) {
            // 添加成功
            ElMessage.success('添加成功')
            dialogVisible.value = false
            // 更新列表
            getSnackData()
        }
    }).catch(() => {})
}
// 点击删除按钮
const handleClickDelete = (id) => {    
    ElMessageBox.confirm(
    '你确定要删除这条数据吗',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async() => {
    const res = await deleteSnackInfoService(id)
    if(res.code === 0) {
        ElMessage.success('删除成功')
        // 刷新数据
        getSnackData()
    }
    }).catch(() => {})
}
</script>

<template>
    <div style="width: 100%; height: 100%; padding: 30px 15px; overflow: hidden;">
        <el-scrollbar height="780">
            <header class="globalOperator">
                <div style="margin-right: 30px;">
                    <el-button :icon="Plus" type="primary" size="large" @click="handleClickAdd">添加</el-button>
                </div>
            </header>
            <el-tabs tab-position="left" style="height: 100%" class="demo-tabs">
                <el-tab-pane label="零食">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 30px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in snackList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">已售{{ item.count }}份</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status">
                                        <span style="color: green;" v-if="item.status === 1">{{ item.status === 1 ?
                                            '售卖中' : '停售中' }}</span>
                                        <span style="color: red;" v-else>{{ item.status === 1 ? '售卖中' : '停售中' }}</span>
                                    </div>
                                    <div style="width: 27%; display: flex; justify-content: space-between;">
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
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 水果 -->
                <el-tab-pane label="水果">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 30px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in fruitList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">已售{{ item.count }}份</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status">
                                        <span style="color: green;" v-if="item.status === 1">{{ item.status === 1 ?
                                            '售卖中' : '停售中' }}</span>
                                        <span style="color: red;" v-else>{{ item.status === 1 ? '售卖中' : '停售中' }}</span>
                                    </div>
                                    <div style="width: 27%; display: flex; justify-content: space-between;">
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
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 饮料 -->
                <el-tab-pane label="酒水饮料">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 30px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in waterList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">已售{{ item.count }}份</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status">
                                        <span style="color: green;" v-if="item.status === 1">{{ item.status === 1 ?
                                            '售卖中' : '停售中' }}</span>
                                        <span style="color: red;" v-else>{{ item.status === 1 ? '售卖中' : '停售中' }}</span>
                                    </div>
                                    <div style="width: 27%; display: flex; justify-content: space-between;">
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
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
            </el-tabs>


            <!-- 弹框组件，修改信息 -->
            <el-dialog v-model="dialogVisible" title="操作" width="700" draggable>
                <div
                    style="width: 100%; height: 650px;border: 1px dashed #ccc; border-radius: 5px; padding: 10px 15px;">
                    <el-form :model="formData" label-position="top" :rules="rules" ref="formRef">
                        <el-form-item label="商品名称" prop="name">
                            <el-input type="text" size="large" v-model="formData.name" style="width: 240px"></el-input>
                        </el-form-item>
                        <!-- 由于与新增公用一个弹层，故必须能够更换图片 -->
                        <el-form-item label="商品预览">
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
                        <el-form-item label="商品分类" prop="category">
                            <el-select v-model="formData.category" size="large" style="width: 240px">
                                <el-option label="零食" value="零食" />
                                <el-option label="水果" value="水果" />
                                <el-option label="酒水饮料" value="饮料" />
                            </el-select>
                        </el-form-item>
                        <div style="display: flex; justify-content: space-between; margin-top: 30px;">
                            <el-form-item label="成本">
                                <el-input-number v-model="formData.cost" :precision="2" :step="0.1" :min="0" :max="1000"
                                    size="large" />
                            </el-form-item>
                            <el-form-item label="售价" prop="price">
                                <el-input-number v-model="formData.price" :precision="2" :step="0.1" :min="0"
                                    :max="1000" size="large" />
                            </el-form-item>
                        </div>
                        <div style="display: flex; justify-content: space-between;">
                            <el-form-item label="购买人数" v-if="formData.count">
                                <el-tag type="success">{{ formData.count }}</el-tag>
                            </el-form-item>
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
                        <el-button @click="handleClickCancel">取消</el-button>
                        <el-button type="primary" @click="updateInfo" v-if="dvIsEdit">
                            修改
                        </el-button>
                        <el-button type="primary" @click="handleAdd" v-else>
                            确认新增
                        </el-button>
                    </div>
                </template>
            </el-dialog>

        </el-scrollbar>
    </div>
</template>

<style scoped>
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

.globalOperator {
    width: 100%;
    height: 60px;
    /* background-color: pink; */
    margin-bottom: 10px;
    display: flex;
    justify-content: flex-end;
    padding: 10px 20px;
}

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
    line-height: 50px;
    color: #3a3a3a;
    font-size: 16px;
    white-space: nowrap;
    overflow: hidden;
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
    flex: 1;
    padding-left: 5px;
    color: orangered;
    font-weight: 600;
    font-size: 17px;
    /* border: 1px solid black; */
}

.snackItemBox .count {
    flex: 1;
    padding-left: 70px;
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

.demo-tabs>.el-tabs__content {
    padding: 32px;
    color: #6b778c;
    font-size: 32px;
    font-weight: 600;
}

/* .el-tabs--right .el-tabs__content,
.el-tabs--left .el-tabs__content {
  height: 100%;
} */
:deep(.el-tabs__item) {
    font-size: 20px;
    margin-bottom: 25px;
}
</style>