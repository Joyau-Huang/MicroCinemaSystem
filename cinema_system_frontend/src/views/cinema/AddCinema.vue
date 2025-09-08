<script setup>
import { ref, onMounted, nextTick, watch } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { BMap, BCityList, BScale, BLocation, BMarker } from 'vue3-baidu-map-gl'  // 百度地图
import { getAddressByLatlngService } from '@/api/common.js'
import {
    fileUploadToMovieHallService,
    addCinemaService
} from '@/api/cinemaService.js'
import { useAddCinemaClipboard } from '@/stores/modules/addCinemaClipboard'  // 数据暂存
const clipboard = useAddCinemaClipboard()
const router = useRouter()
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
// 高度控制
import { useHeightStore } from '@/stores'
const hs = useHeightStore()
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
    city: '',
    address: '',
    latitude: '',
    longitude: '',
    pic: '',
    boxNumber: '',
    rent: ''
})
// 监听表单数据变化，将最新值存储到剪贴板
watch(formdata, (newValue, oldValue) => {
    // 由于监听对象，newValue和oldValue始终是一致的，但是这里只需要将新数据进行赋值即可，所以没关系
    clipboard.setCinemaData(newValue)
}, {
    deep: true
})
onMounted(() => {
    formdata.value = clipboard.cinemaData
})
const goBack = () => {
    router.back()
}
// 清空数据
const removeAllData = () => {
    formdata.value = {}
}
// 提交新增
const formRef = ref()
const handleSubmit = () => {
    // 数据校验
    formRef.value.validate().then(res => {
        // 发送请求
        addCinemaService(formdata.value).then(res => {
            ElMessage.success('添加成功')
        })
    }).catch(err => {
        ElMessage.error('请完善信息')
    })
}
const markerPosition = ref({
    // lat: 39.915185, lng: 116.405901，为默认标点位置
    lat: 39.915185,
    lng: 116.405901
})
// 根据经纬度获取地理位置文字描述
const getAddress = async (lat, lng) => {
    
}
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
                        <div style="margin-left: 1200px; width: 200px; display: flex; justify-content: space-between;">
                            <el-button type="primary" @click="handleSubmit">提交数据</el-button>
                            <el-button type="danger" @click="removeAllData">清空内容</el-button>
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
                                style="width: 600px; height: 40px; font-size: 16px;" clearable></el-input>
                        </el-form-item>
                        <el-form-item>
                            <div>
                                <el-form-item label="经度">
                                    <el-input v-model="formdata.latitude"
                                        style="width: 280px; height: 40px; margin-right: 40px; font-size: 16px;" clearable></el-input>
                                </el-form-item>
                            </div>
                            <div>
                                <el-form-item label="纬度">
                                    <el-input v-model="formdata.longitude"
                                        style="width: 280px; height: 40px; font-size: 16px;" clearable></el-input>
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
                    <div>
                        <div>
                            <el-alert title="点击地图自动拾取经纬度【注意】点击右下角的定位按钮可能需要一段时间系统才会做出响应，请耐心等待。为了&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 确保信息的准确性，城市信息不会自动填充，请手动输入" type="success"
                                effect="dark" />
                        </div>
                    </div>
                    <!-- 展示地图 -->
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
    height: 840px;
    /* background-color: rgba(223, 185, 115, .3); */
    border-radius: 8px;
    margin-top: 25px;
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