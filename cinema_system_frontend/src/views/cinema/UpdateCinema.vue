<script setup>
import { ref, onMounted, nextTick, watch } from 'vue'
import { Plus, RefreshLeft } from '@element-plus/icons-vue'
import { BMap, BCityList, BScale, BLocation, BMarker } from 'vue3-baidu-map-gl'  // 百度地图
import { getAddressByLatlngService } from '@/api/common.js'   // 定位服务
import { useRouter, useRoute } from 'vue-router'
import {
    fileUploadToMovieHallService,
    updateCinemaService,
    selectSingleCinemaService,
    deleteSingleCinemaService
} from '@/api/cinemaService.js'
const router = useRouter()
const route = useRoute()
// 高度控制
import { useHeightStore } from '@/stores'
const hs = useHeightStore()
// 地图配置
// 地图
const type = ref('BMAP_NORMAL_MAP')
const mapSetting = ref({
    enableDragging: true,
    enableInertialDragging: true,
    enableScrollWheelZoom: true,
    enableContinuousZoom: true,
    enableResizeOnCenter: true,
    enableDoubleClickZoom: false,
    enableKeyboard: true,
    enablePinchToZoom: true,
    enableAutoResize: true,
    enableTraffic: false
})
const imageUrl = ref()
// 图片上传
const picUploadRef = ref(null)
const handleExceed = (files) => {
    picUploadRef.value.clearFiles()
    nextTick(() => {
        picUploadRef.value.handleStart(files[0])
    })
}
const beforeUpload = (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 2) {
        ElMessage.error('图片大小不能超过2MB!')
        return false
    }
    return true
}
// 文件预览
const handleUploadChange = (data) => {
    imageUrl.value = URL.createObjectURL(data.raw)
}
// 自定义上传
const handleHttpRequest = (data) => {
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 上传
    fileUploadToMovieHallService(filedata).then(res => {
        let ossUrl = res.data
        imageUrl.value = ossUrl
        formdata.value.pic = ossUrl
        ElMessage.success('文件上传成功')
    }).catch(err => {
        ElMessage.error('图片上传失败')
    })
}
// 表单校验
const rules = ref({
    city: [
        { required: true, message: '必填项', trigger: 'blur' }
    ],
    rent: [
        { required: true, message: '必填项', trigger: 'change' }
    ]
})
const formdata = ref({
    id: '',
    city: '',
    address: '',
    latitude: '',
    longitude: '',
    pic: '',
    boxNumber: '',
    rent: ''
})
// 获取数据
const getData = async () => {
    const res = await selectSingleCinemaService(route.query.id)
    if (res.code === 0) {
        // 只设置需要的属性，如createTime,status等属性，不需要向后端传递
        formdata.value.id = res.data.id
        formdata.value.city = res.data.city
        formdata.value.address = res.data.address
        formdata.value.latitude = res.data.latitude
        formdata.value.longitude = res.data.longitude
        formdata.value.pic = res.data.pic
        formdata.value.boxNumber = res.data.boxNumber
        formdata.value.rent = res.data.rent
        imageUrl.value = res.data.pic
    }
}
onMounted(() => {
    // 将id设置进查询条件
    formdata.value.id = route.query.id
    // 发送请求，获取当前数据
    getData()
})
const goBack = () => {
    router.back()
}
// 清空数据
const removeAllData = () => {
    formdata.value = {}
}
// 刷新
const handleRefresh = () => {
    getData()
}
// 提交修改
const formRef = ref()
const handleUpdate = () => {
    // 数据校验
    formRef.value.validate().then(res => {
        // 发送请求
        ElMessageBox.confirm(
            '你确定要对该影厅的数据进行修改吗',
            '提示',
            {
                confirmButtonText: '确认',
                cancelButtonText: '取消',
                type: 'warning'
            }
        ).then(() => {
            updateCinemaService(formdata.value).then(res => {
                ElMessage.success('修改成功')
            })
        }).catch(() => { })
    }).catch(err => {
        ElMessage.error('请完善信息')
    })
}
// 彻底删除
const handleRemoveCinema = () => {
    ElMessageBox.confirm(
        '该操作无法撤回，你确定要删除该影厅吗',
        '警告',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(async () => {
        const res = await deleteSingleCinemaService(formdata.value.id)
        if (res.code === 0) {
            ElMessage.success('删除成功，即将返回详情页面')
            // 直接返回到上一级路由，查询数据
            setTimeout(() => {
                router.push('/cinema/detail')
            }, 2000)
        }
    })
}

// 地图操作
const markerPosition = ref({
    // lat: 39.915185, lng: 116.405901，为默认标点位置
    lat: 39.915185,
    lng: 116.405901
})
// 鼠标左键点击地图
const handleClickMap = async(e) => {
    // 保留小数点后7位
    let lat = e.latlng.lat.toFixed(7)
    let lng = e.latlng.lng.toFixed(7)
    // 向后端请求地理位置信息
    let address
    const res = await getAddressByLatlngService(lat, lng)
    if(res.code === 0) {
        address = res.data
    }
    formdata.value.latitude = lat
    formdata.value.longitude = lng
    formdata.value.address = address
    // 更新标记点
    markerPosition.value = {
        lat: lat,
        lng: lng
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header style="width: 100%; height: 40px; padding-left: 20px; padding-top: 8px;">
            <el-page-header @back="goBack">
                <template #content>
                    <div style="display: flex; justify-content: space-between; margin-top: 8px;">
                        <span class="text-large font-600 mr-3" style="display: block; line-height: 30px;"> 新增影厅 </span>
                        <div
                            style="margin-left: 1000px; margin-right: 30px; width: 300px; display: flex; justify-content: space-between;">
                            <el-button type="primary" @click="handleUpdate">提交修改</el-button>
                            <el-button type="info" @click="removeAllData">清空内容</el-button>
                            <el-button type="danger" @click="handleRemoveCinema">彻底删除</el-button>
                            <!-- <el-tooltip content="获取上次保存的数据" placement="bottom">
                               
                            </el-tooltip> -->
                            <el-button type="success" @click="handleRefresh">回退修改</el-button>
                        </div>
                    </div>
                </template>
            </el-page-header>
        </header>
        <el-scrollbar :height="hs.height.addCinemaHeight">
            <main
                style="width: 100%; height: 970px; padding-left: 30px; padding-right: 15px; padding-top: 30px; display: flex; justify-content: space-between;margin-bottom: 30px;">
                <section class="left">
                    <el-form label-position="top" :model="formdata" :rules="rules" ref="formRef">
                        <el-form-item label="所在城市" prop="city">
                            <el-input v-model="formdata.city"
                                style="width: 280px; height: 40px; font-size: 16px;"></el-input>
                        </el-form-item>
                        <el-form-item label="详细地址">
                            <el-input v-model="formdata.address"
                                style="width: 600px; height: 40px; font-size: 16px;"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <div>
                                <el-form-item label="经度">
                                    <el-input v-model="formdata.latitude"
                                        style="width: 280px; height: 40px; margin-right: 40px;"></el-input>
                                </el-form-item>
                            </div>
                            <div>
                                <el-form-item label="纬度">
                                    <el-input v-model="formdata.longitude"
                                        style="width: 280px; height: 40px;"></el-input>
                                </el-form-item>
                            </div>
                        </el-form-item>
                        <el-form-item label="图片">
                            <el-upload class="avatar-uploader" ref="picUploadRef" :limit="1" :on-exceed="handleExceed"
                                :auto-upload="true" :show-file-list="true" :before-upload="beforeUpload"
                                :http-request="handleHttpRequest" :on-change="handleUploadChange" accept=".jpg, .png">
                                <img v-if="imageUrl" :src="imageUrl" class="avatar" />
                                <el-icon v-else class="avatar-uploader-icon">
                                    <Plus />
                                </el-icon>
                            </el-upload>
                        </el-form-item>
                        <el-form-item>
                            <div>
                                <el-form-item label="包厢数量">
                                    <el-input-number v-model="formdata.boxNumber" :min="0" :max="100" :step="1"
                                        style="width: 250px; height: 40px; margin-right: 60px;" />
                                </el-form-item>
                            </div>
                            <div>
                                <el-form-item label="月租金" prop="rent">
                                    <el-input-number v-model="formdata.rent" :step="1000" :min="0" :max="1000000"
                                        :precision="2" style="width: 250px; height: 40px;" />
                                </el-form-item>
                            </div>
                        </el-form-item>
                    </el-form>
                </section>
                <section class="right">
                    <div class="map">
                        <BMap @click="handleClickMap"
                            ak="NJfcKXv6gzQu1s1aOtzHU995MnpDpoxP" :heading="80" :tilt="73" :center="{
                                lng: 116.28019,
                                lat: 40.049191
                            }" :zoom="19" :minZoom="3" :mapType="type" :enableDragging="mapSetting.enableDragging"
                            :enableInertialDragging="mapSetting.enableInertialDragging"
                            :enableScrollWheelZoom="mapSetting.enableScrollWheelZoom"
                            :enableContinuousZoom="mapSetting.enableContinuousZoom"
                            :enableDoubleClickZoom="mapSetting.enableDoubleClickZoom"
                            :enableKeyboard="mapSetting.enableKeyboard"
                            :enablePinchToZoom="mapSetting.enablePinchToZoom" :enableTraffic="mapSetting.enableTraffic">
                            <BCityList />
                            <BScale />
                            <BLocation />
                              <!-- 红色图标1 -->
                            <BMarker :position="markerPosition" icon="loc_red" />
                        </BMap>
                    </div>
                </section>
            </main>
        </el-scrollbar>
    </div>
</template>

<style scoped>
* {
    user-select: none;
}

.map {
    width: 100%;
    height: 900px;
    /* background-color: rgba(223, 185, 115, .3); */
    border-radius: 8px;
}

.left {
    padding-left: 20px;
    padding-top: 20px;
    flex: 1;
    margin-right: 30px;
    border: 1px dashed orange;
    border-radius: 8px;
}

.right {
    padding-left: 15px;
    padding-right: 15px;
    padding-top: 20px;
    flex: 1;
    border: 1px dashed orange;
    border-radius: 8px;
}

:deep(.el-form-item__label) {
    font-size: 17px;
    color: orange;
}

:deep(.el-page-header__icon) {
    font-size: 20px;
}

:deep(.el-page-header__title) {
    font-size: 16px;
}

:deep(.el-page-header__content) {
    font-size: 16px;
}

:deep(.avatar-uploader .avatar) {
    /* width: 178px;
    height: 178px; */
    width: 320px;
    height: 320px;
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
    /* width: 178px;
    height: 178px; */
    width: 320px;
    height: 320px;
    text-align: center;
}
</style>