<script setup>
import { ArrowLeft, Paperclip, Back } from '@element-plus/icons-vue'
import { genFileId } from 'element-plus'
import { ref, onMounted, nextTick, watch } from 'vue'
import { useRouter } from 'vue-router'
import { uploadPosterService, addSingleMovieService, uploadPreviewService } from '@/api/movieService'
import DPlayer from 'dplayer'
import { useCopyMovieInfoStore } from '@/stores'
const cmis = useCopyMovieInfoStore()
import TypeSelector from './components/TypeSelector.vue'
import RegionSelector from './components/RegionSelector.vue'
import PartnerSelector from './components/PartnerSelector.vue'
const router = useRouter()
// 弹窗状态
const dialogVisible = ref(false)
const imageUrl = ref('')
const submitBtnDisabledFlag = ref(false)  // 提交按钮的禁用状态
// 表单数据
const formData = ref({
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
// 点击粘贴按钮
const handleClickPaste = () => {
    // 就直接展示一下当前数据
    dialogVisible.value = true
}
// 粘贴数据
const handlePasteMovieInfo = () => {
    formData.value = cmis.movieInfo
    // 预览图片
    imageUrl.value = formData.value.pic
    ElMessage.success('已粘贴')
    dialogVisible.value = false
}

// 文件上传限制
import { Plus } from '@element-plus/icons-vue'
// 接收文件上传组件
const posterUploadRef = ref(null)
const previewUploadRef = ref(null)
// 限制一个文件,海报
const handleExceed = (files) => {
    posterUploadRef.value.clearFiles()
    nextTick(() => {
        posterUploadRef.value.handleStart(files[0])
    })
}
// 限制一个文件,预告片
const handleExceedPreview = (files) => {
    previewUploadRef.value.clearFiles()
    nextTick(() => {
        previewUploadRef.value.handleStart(files[0])
    })
}

// 文件上传之前的判断,海报
const beforeUpload = async (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 2) {
        ElMessage.error('海报大小不能超过2MB!')
        return false
    }
    return true
}
// 预告片
const beforeUploadPreview = async (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 180) {
        ElMessage.error('视频大小不能超过180MB!')
        return false
    }
    return true
}

// 自定义文件上传(海报)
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
// 上传进度百分比
const percentCompleted = ref(0)
const intervalId = ref(null)    // 定时器 ID
// 模拟服务器进度
// 启动模拟进度（从80%开始）
const startSimulatedProgress = () => {
    intervalId.value = setInterval(() => {
        if (percentCompleted.value < 90) {
            // 阶段2：每秒+1%直到90%
            percentCompleted.value = Math.min(percentCompleted.value + 1, 90)
        } else if (percentCompleted.value < 99) {
            // 阶段3：每秒+1%直到99%
            percentCompleted.value = Math.min(percentCompleted.value + 0.5, 99)
        } else {
            // 到达99%后停止自动增加
            clearInterval(intervalId.value)
        }
    }, 1000)
}
// 自定义文件上传(预告片)
import request from '@/utils/request.js'
const handleHttpRequestPreview = (data) => {
    // 开始上传文件，先将提交按钮禁用
    submitBtnDisabledFlag.value = true
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 确保进度为0，定时器被清空
    // 重置进度和定时器
    percentCompleted.value = 0
    if (intervalId.value) {
        clearInterval(intervalId.value)
    }
    // 发送请求,为了监控进度，直接在这发送请求
    request.post('/admin/movie/uploadPoster', filedata, {
        timeout: 60000,
        onUploadProgress: (progressEvent) => {
            // 计算上传进度百分比,由于这里是上传进度，不包括服务器处理的事件，固假设上传最多耗时总进度的80%
            percentCompleted.value = Math.round((progressEvent.loaded * 80) / progressEvent.total)
            // 当上传完成（到达80%）时，启动模拟进度
            if (progressEvent.loaded === progressEvent.total && !intervalId.value) {
                startSimulatedProgress()
            }
        }
    }
    ).then((res) => {
        formData.value.preview = res.data
        // 服务器处理完成，将进度置为100%，需要先清除定时器
        if (intervalId.value) {
            clearInterval(intervalId.value)
        }
        percentCompleted.value = 100
        // 上传完成，将提交按钮的禁用状态放开
        submitBtnDisabledFlag.value = false
        ElNotification({
            title: '操作成功', // 通知标题
            message: '预告片已经成功上传，请检查', // 通知内容
            type: 'success', // 通知类型（success、warning、info、error）
            duration: 3000, // 自动关闭的延迟时间（毫秒），默认 4500
        })
        // 上传成功3秒之后，进度条自动置0并消失
        setTimeout(function () {
            percentCompleted.value = 0
        }, 3000)
    }).catch(() => {
        // 出现错误也需要清除定时器
        if (intervalId.value) {
            clearInterval(intervalId.value)
        }
        // 出现错误也要将按钮禁用解除
        submitBtnDisabledFlag.value = false
    })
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
            '提交后，电影类型、电影所属地区等信息将 默认 不能再修改，预告片无法进行更换，请确保您的信息填写正确',
            '提示消息',
            {
                confirmButtonText: '继续提交',
                cancelButtonText: '返回确认',
                type: 'warning',
            }
        ).then(async () => {
            // 执行新增逻辑
            const res = await addSingleMovieService(formData.value)
            if (res.code === 0) {
                ElMessage({
                    type: 'success',
                    message: '新增成功',
                })
            }
        })
    }).catch(() => ElMessage.error('请完善信息'))
}

// 清空数据
const handleClearData = () => {
    ElMessageBox.confirm(
        '您确定要将数据全部清除吗',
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
        // 进度也重置为0
        percentCompleted.value = 0
    }).catch(() => {
        // 啥也不干
    })
}
// 挂载dplayer
// 必须在挂载之后加载配置，创建播放器实例
var dp;
let options;
onMounted(() => {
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
// 监听预告片的修改
watch(() => formData.value.preview, (n, o) => {
    options.video.url = n
    dp = new DPlayer(options)
})
// 上传进度条的颜色
const progressColors = [
    { color: '#f56c6c', percentage: 20 },
    { color: '#e6a23c', percentage: 40 },
    { color: '#5cb87a', percentage: 60 },
    { color: '#1989fa', percentage: 80 },
    { color: '#6f7ad3', percentage: 100 },
]
</script>
<template>
    <el-scrollbar height="840">
        <header style="height: 60px; display: flex; justify-content: space-between; padding: 10px 15px;">
            <div style="width: 200px; height: 100%; display: flex;">
                <el-button size="large" text :icon="Back" @click="router.back()">返回</el-button>
            </div>
            <div>
                <el-tooltip content="粘贴数据到本页" placement="top-end">
                    <el-button :icon="Paperclip" circle size="large" color="#626aef"
                        @click="handleClickPaste"></el-button>
                </el-tooltip>
            </div>
        </header>
        <div
            style="width: 100%; height: 100%;background-color: #fff;overflow: hidden;padding-left: 15px; padding-right: 15px;">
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
                                <TypeSelector v-model="formData.typeId" :isDisabled="false"></TypeSelector>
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
                                <RegionSelector v-model="formData.regionId" :isDisabled="false"></RegionSelector>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="发行时间">
                                <div class="demo-date-picker">
                                    <div class="container">
                                        <div class="block">
                                            <el-date-picker v-model="formData.releaseTime" type="year" format="YYYY"
                                                value-format="YYYY" placeholder="" />
                                        </div>
                                    </div>
                                </div>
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
                                <PartnerSelector v-model="formData.partnerId" :isDisabled="false"></PartnerSelector>
                            </el-form-item>
                        </el-col>
                        <el-col :span="12">
                            <el-form-item label="官方评分">
                                <el-input-number v-model="formData.score" :precision="1" :step="0.1" :max="10"
                                    :min="0" />
                            </el-form-item>
                        </el-col>
                    </el-row>

                </el-form>
                <!-- 第六行，预告片上传，deplayer一定不能放到表单中，否则点击播放会提交表单 -->
                <el-row>
                    <el-col :span="2" style="margin-left: 135px; line-height: 100px;">预告片</el-col>
                    <el-col :span="12" style="transform: translate(-50px, 30px);">
                        <!-- 挂载dPlayer -->
                        <div id="dplayer"></div>
                    </el-col>
                    <el-col :span="2" :offset="1">
                        <el-upload ref="previewUploadRef" class="upload-demo"
                            style="margin-right: 10px; padding-top: 0px; transform: translate(-100px, 160px);"
                            :before-upload="beforeUploadPreview" :limit="1" :show-file-list="true" accept=".mp4"
                            :auto-upload="true" :on-exceed="handleExceedPreview"
                            :http-request="handleHttpRequestPreview">
                            <el-button size="large" type="success">选择文件</el-button>
                            <template #tip>
                            </template>
                        </el-upload>
                    </el-col>
                    <el-col :span="4" v-if="percentCompleted > 0">
                        <el-progress type="dashboard" :percentage="percentCompleted" :color="progressColors"
                            style="transform: translateY(120px);" />
                    </el-col>
                </el-row>
                <!-- 操作 -->
                <div
                    style="display: flex; justify-content: center; margin-top: 100px; margin-right: 180px; margin-bottom: 50px;">
                    <el-form-item>
                        <el-button type="primary" :disabled="submitBtnDisabledFlag" @click="onSubmit"
                            size="large">提交</el-button>
                        <el-button @click="handleClearData" size="large">清空数据</el-button>
                    </el-form-item>
                </div>
            </div>

            <!-- 弹框组件 -->
            <el-dialog v-model="dialogVisible" title="提示" width="500">
                <div style="font-size: 18px; color: pink;">*【注意】 日期类型在粘贴时会出现数据绑定问题，请粘贴后务必重新勾选发行年份</div>
                <div style="font-size: 16px;">当前暂存的数据为： </div>
                <div
                    style="margin-top: 10px; padding-left: 30px;display: flex; flex-direction: column; justify-content: space-between; color: #626aef;">
                    <span style="display: block; font-size: 16px;">电影名称：<el-tag type="success">{{ cmis.movieInfo.name ||
                        '无数据'
                            }}</el-tag> </span>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">电影类型：{{ cmis.movieInfo.type || '无数据'
                        }}</span>
                    <div style="width: 100%; height: 30px; padding-top: 2px; overflow: hidden;">
                        <span style="display: block; margin-top: 7px; font-size: 16px;">导演：{{ cmis.movieInfo.director ||
                            '无数据'
                            }}</span>
                    </div>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">主演：{{ cmis.movieInfo.actor || '无数据'
                        }}</span>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">所属地区：{{ cmis.movieInfo.region ||
                        '无数据'
                        }}</span>
                    <span style="display: block; margin-top: 7px; font-size: 16px; color: red;">发行年份：{{
                        cmis.movieInfo.releaseTime || '无数据' }}</span>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">海报地址：{{ cmis.movieInfo.pic || '无数据'
                        }}</span>
                    <div style="width: 100%; max-height: 200px; padding-top: 2px; overflow: hidden;">
                        <span style="display: block; margin-top: 7px; font-size: 16px;">电影描述：{{
                            cmis.movieInfo.description ||
                            '无数据' }}</span>
                    </div>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">合作方：{{ cmis.movieInfo.pattern ||
                        '无数据'
                        }}</span>
                    <span style="display: block; margin-top: 7px; font-size: 16px;">官方评分：{{ cmis.movieInfo.score ||
                        '无数据'
                        }}</span>
                </div>
                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="dialogVisible = false">取消</el-button>
                        <el-button type="primary" @click="handlePasteMovieInfo">
                            确认粘贴
                        </el-button>
                    </div>
                </template>
            </el-dialog>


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
    /* height: 900px; */
}

/**修改el默认样式 */
:deep(.el-tag__content) {
    font-size: 17px;
}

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