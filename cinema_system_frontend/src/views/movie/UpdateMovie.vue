<script setup>
import { ArrowLeft, CopyDocument, WarnTriangleFilled, Lock } from '@element-plus/icons-vue'
import { genFileId } from 'element-plus'
import { ref, onMounted, nextTick } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import DPlayer from 'dplayer'
import { uploadPosterService, updateMovieService, selectMovieDetail } from '@/api/movieService'
import { useCopyMovieInfoStore } from '@/stores'
const cmis = useCopyMovieInfoStore()
import TypeSelector from './components/TypeSelector.vue'
import RegionSelector from './components/RegionSelector.vue'
import PartnerSelector from './components/PartnerSelector.vue'
const router = useRouter()
const route = useRoute()
const imageUrl = ref('')
const limitFlag = ref(false) // 是否可以强制修改
// 表单数据
const formData = ref({
    id: '',
    name: '',
    typeId: '',
    director: '',
    actor: '',
    regionId: '',
    releaseTime: '',
    pic: '',
    description: '',
    partnerId: '',
    score: '',
    preview: ''
})
// 必须在挂载之后加载配置，创建播放器实例
var dp;
let options;
onMounted(async () => {
    formData.value.id = route.query.movieId
    // console.log(formData.value);
    // 拉取电影详细信息
    const detail = await selectMovieDetail(formData.value.id)
    if(detail.code === 0){
        formData.value = detail.data
        // 时间绑定的格式需要进行转化
        let time = formData.value.releaseTime

        // 图片也要能够预览
        imageUrl.value = formData.value.pic
    }
    // 获取到数据后，再挂载dpalyer，否则预告片的url为空
    // dplayer播放器
    options = {
        container: document.getElementById('dplayer'),
        video: {
            url: formData.value.preview,
            pic: 'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/mylogo.png',
            // thumbnails: 'https://joyau-test01-bigevent.oss-cn-beijing.aliyuncs.com/emoji_02.png' // 缩略图，就是鼠标放在进度条上，产生的这一时刻的小图像，设置成一张图片，就不会显示真实的缩略图
        },
        theme: 'orange',
        volume: 0.5, // 默认音量 
        // logo: 'https://joyau-test01-bigevent.oss-cn-beijing.aliyuncs.com/emoji_02.png',
        playbackSpeed: [0.5, 1, 1.5, 2, 3],
        contextmenu: [
            {
                text: '点赞',
                link: 'https://github.com/DIYgod/DPlayer',
            },
            {
                text: '收藏',
                link: 'https://github.com/DIYgod/DPlayer',
            },
            {
                text: '下载视频',
                link: 'https://github.com/DIYgod/DPlayer',
            },
            {
                text: '复制链接',
                link: 'https://github.com/DIYgod/DPlayer',
            },
        ],  // 自定义右键菜单
    }
    dp = new DPlayer(options) 
}) 
// 获取这条电影的信息

// 复制当前表单上的电影信息（因为有的信息不可修改，要想修改只能先删除后添加，所有为了快捷迁移，提供了这个功能）
const handleCopyMovieInfo = () => {
    cmis.copyMovieInfo(formData.value)
    ElMessage.success('复制成功')
}
// 表单校验规则,电影名称和供片商必填
const rules = ref({
    name: [
        { required: true, message: '不能为空', trigger: 'blur' },
    ],
    typeId: [
        { required: true, message: '必须选择', trigger: 'change' }
    ],
    regionId: [
        { required: true, message: '必须选择', trigger: 'change' }
    ],
    partnerId: [
        { required: true, message: '不能为空', trigger: 'change' },
    ]
})
// 文件上传限制
import { Plus } from '@element-plus/icons-vue'
// 接收文件上传组件
const posterUploadRef = ref(null)
// 限制一个文件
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
    // console.log('data', data);
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 发送请求
    const res = await uploadPosterService(filedata)
    if (res.code === 0) {
        // 预览的图片路径换成真实的路径，而不是临时路径，也可不换
        // imageUrl.value = res.data
        // 但是表单的数据必须进行关联才能添加到数据库
        formData.value.pic = res.data
    }
}
// 文件改变时触发
const handleUploadFile = async (uploadFile) => {
    // 图片预览
    let url = URL.createObjectURL(uploadFile.raw)
    imageUrl.value = url
}
const tips = ref('请选择一张合适的电影海报')
const handlePosterSuccess = () => {
    tips.value = '已选择'
}
// 页头跳转
const goBack = () => {
    router.back()
}
// 评分组件
const num = ref(4)
// 表单组件
const movieForm = ref(null)
// 提交表单
const onSubmit = async () => {
    movieForm.value.validate().then(() => {
        // 校验成功,先给出提示信息
        ElMessageBox.confirm(
            '你确认要修改吗',
            '提示消息',
            {
                confirmButtonText: '确认',
                cancelButtonText: '取消',
                type: 'warning',
            }
        ).then(async () => {
            // 执行修改逻辑
            const res = await updateMovieService(formData.value)
            if (res.code === 0) {
                ElMessage({
                    type: 'success',
                    message: '修改成功',
                })
            }
        })
    }).catch(() => ElMessage.error('请完善信息'))
}

// 清空数据
const hadleClearData = () => {
    ElMessageBox.confirm(
        '您确定要将数据全部清楚吗',
        '提示消息',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(() => {
        // 确认
        // 先把图片路径进行清除
        imageUrl.value = ''
        // 清除表单数据
        formData.value = {}
    }).catch(() => {
        // 啥也不干
    })
}

</script>
<template>
    <el-scrollbar height="840">
        <div class="pageHeaderContainer"
            style="height: 45px; padding-left: 10px; padding-top: 15px; margin-bottom: 10px;">
            <el-page-header @back="goBack">
                <template #content>
                    <div style="display: flex; justify-content: space-between;">
                        <span style="display: block; width: 150px; line-height: 40px;"> 电影详情 </span>
                        <div style="padding-left: 1200px;display: flex;">
                           <el-tooltip content="暂存本页当前数据" placement="top-end">
                            <el-button :icon="CopyDocument" circle color="#626aef" @click="handleCopyMovieInfo"></el-button>
                           </el-tooltip>
                           <div v-if="limitFlag === false">
                            <el-tooltip content="解除修改限制" placement="top-start">
                            <el-button @click="limitFlag = true" type="danger" circle :icon="WarnTriangleFilled" style="margin-left: 40px;"></el-button>
                           </el-tooltip>
                           </div>
                           <div v-else>
                            <el-tooltip content="恢复修改限制" placement="top-start">
                            <el-button @click="limitFlag = false" type="primary" circle :icon="Lock" style="margin-left: 40px;"></el-button>
                           </el-tooltip>
                           </div>
                        </div>
                    </div>
                </template>
            </el-page-header>
        </div>
        <div
            style="width: 100%; height: 100%;background-color: #fff; padding-left: 15px; padding-right: 15px;">
            <div class="formContainer">
                <el-form :model="formData" label-position="left" label-width="auto" style="min-width: 600px"
                    class="demo-form-inline" :rules="rules" ref="movieForm">
                    <el-row>
                        <el-col :span="10" :offset="2">
                            <el-form-item label="电影名称" prop="name">
                                <el-input v-model="formData.name" />
                            </el-form-item>
                        </el-col>
                        <el-col :span="10">
                            <el-form-item label="电影类型" prop="typeId">
                                <TypeSelector v-model="formData.typeId" :isDisabled="!limitFlag"></TypeSelector>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <!-- 第二行 -->
                    <el-row>
                        <el-col :span="10" :offset="2">
                            <el-form-item label="导演">
                                <el-input v-model="formData.director"></el-input>
                            </el-form-item>
                        </el-col>
                        <el-col :span="7">
                            <el-form-item label="主演">
                                <el-input v-model="formData.actor"></el-input>
                            </el-form-item>
                        </el-col>
                        <el-col :span="5">
                            <div style="margin-top: 10px; color: #ccc; font-size: 16px;">主演可添加多个</div>
                        </el-col>
                    </el-row>
                    <!-- 第三行 -->
                    <el-row>
                        <el-col :span="10" :offset="2">
                            <el-form-item label="所属地区" prop="regionId">
                                <RegionSelector v-model="formData.regionId" :isDisabled="!limitFlag"></RegionSelector>
                            </el-form-item>
                        </el-col>
                        <!-- 更新数据是，由于会先查询数据，而后端返回的时间是Integer类型的，无法直接与前端的日期时间类型进行绑定，故这里换成普通文本框 -->
                        <el-col :span="12">
                            <el-form-item label="发行时间">
                                <!-- <div class="demo-date-picker">
                                    <div class="container">
                                        <div class="block">
                                            <el-date-picker v-model="formData.releaseTime" type="year" format="YYYY"
                                                value-format="YYYY" placeholder="" />
                                        </div>
                                    </div>
                                </div> -->
                                <el-input type="text" v-model="formData.releaseTime"></el-input>
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <!-- 第四行 -->
                    <el-row>
                        <el-col :span="5" :offset="2">
                            <el-form-item label="海报">
                                <!-- 文件上传, 这里不与表单数据相绑定 -->
                                <el-upload class="avatar-uploader" ref="posterUploadRef" :limit="1"
                                    :on-exceed="handleExceed" :auto-upload="true" :show-file-list="true"
                                    :on-success="handlePosterSuccess" :before-upload="beforeUpload"
                                    :http-request="handleHttpRequest" :on-change="handleUploadFile">
                                    <img v-if="imageUrl" :src="imageUrl" class="avatar" />
                                    <el-icon v-else class="avatar-uploader-icon">
                                        <Plus />
                                    </el-icon>
                                </el-upload>
                            </el-form-item>
                        </el-col>
                        <el-col :span="3" style="display: flex; flex-direction: column;justify-content: flex-end;">
                            <div style="margin-bottom: 60px; color: #ccc;">
                                <span v-if="tips === '已选择'" style="color: green;">
                                    <el-icon color="green">
                                        <Check />
                                    </el-icon>
                                    {{ tips }}
                                </span>
                                <span v-else style="color: #ccc;">{{ tips }}</span>
                            </div>
                        </el-col>
                        <el-col :span="10" :offset="2">
                            <el-form-item label="电影描述">
                                <el-input v-model="formData.description" type="textarea" :rows="10" />
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <!-- 第五行 -->
                    <el-row>
                        <el-col :span="10" :offset="2">
                            <el-form-item label="供片商" prop="partnerId">
                                <PartnerSelector v-model="formData.partnerId" :isDisabled="!limitFlag"></PartnerSelector>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="官方评分">
                                <el-input-number v-model="formData.score" :precision="1" :step="0.1" :max="10"
                                    :min="0" />
                            </el-form-item>
                        </el-col>
                    </el-row>
                    <div style="display: flex; justify-content: center; margin-top: 100px; margin-right: 180px;">
                        <el-form-item>
                            <el-button type="primary" @click="onSubmit" size="large">提交修改</el-button>
                        </el-form-item>
                    </div>
                </el-form>
                <!-- 预告片 -->
                <el-row>
                    <el-col :span="12" style="transform: translate(-50px, 30px);">
                        <!-- 挂载dPlayer -->
                        <div id="dplayer"></div>
                    </el-col>
                </el-row>
            </div>
        </div>
    </el-scrollbar>
</template>

<style scoped>
#dplayer {
    /* transform: translate(0px, 35px); */
    width: 580px;
    height: 360px;
}
.formContainer {
    width: 100%;
    /* border: 1px solid red; */
    border: 1px dashed #ccc;
    border-radius: 5px;
    padding-left: 50px;
    padding-right: 50px;
    padding-top: 40px;
    height: 760px;
    margin-bottom: 30px;
}

/**修改el默认样式 */
:deep(.el-page-header__title) {
    width: 40px;
}
:deep(.el-row) {
    margin-bottom: 20px;
}

:deep(.el-form-item__label) {
    font-size: 16px;
    color: black;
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

/**elementPlus的输入框样式 */
.demo-form-inline .el-input {
    --el-input-width: 300px;
    /* --el-input-height: 40px; */
    --el-input-height: 40px;
    font-size: 16px;
}

.demo-form-inline .el-select {
    --el-select-width: 300px;
    --el-select-height: 40px;
    font-size: 16px;
}

:deep(.el-select__wrapper) {
    height: 40px;
}

:deep(.el-input__wrapper) {
    height: 40px;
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

/**年份选择器 */
.demo-date-picker {
    display: flex;
    width: 100%;
    padding: 0;
    flex-wrap: wrap;
}

.demo-date-picker .block {
    padding: 0 0;
    /* padding-left: 15px; */
    text-align: left;
    /* border-right: solid 1px var(--el-border-color); */
    flex: 1;
}

.demo-date-picker .block:last-child {
    border-right: none;
}

.demo-date-picker .container {
    flex: 1;
    border-right: solid 1px var(--el-border-color);
}

.demo-date-picker .container .block {
    border-right: none;
}


.demo-date-picker .demonstration {
    display: block;
    color: var(--el-text-color-secondary);
    font-size: 14px;
    margin-bottom: 20px;
}

:deep(.el-date-editor) {
    width: 300px;
}
</style>