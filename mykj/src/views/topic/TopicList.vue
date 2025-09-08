<script setup>
import { ref, onMounted, nextTick, watch, onActivated } from 'vue'
import { Promotion, Plus, Upload } from '@element-plus/icons-vue'
import refreshAudio from '@/assets/audio/微博提示音.mp3'
import DisplayContainer from './components/DisplayContainer.vue'
import { useAudioStore, useTopicStore, useUserStore } from '@/stores'
import { markdownUploadImgService, addTopicService, getTopicListByConditionService } from '@/api/topic.js'
const audioStore = useAudioStore()
const isLoading = ref(false)  // 加载状态
const loading = ref(false)  // 视频上传的loading
const drawer = ref(false)
const topicStore = useTopicStore()
const userStore = useUserStore()
import emptyImage from '@/img/empty01.png'
// 封面预览图
const imageUrl = ref('')
// 编辑器相关配置
import { MdEditor } from 'md-editor-v3';
import 'md-editor-v3/lib/style.css';
// 图片位置的配置对象
const positionConfig = ref({
    width: 0,
    height: 0,
    offsetX: 0,
    offsetY: 0
})
// 封装数据的表单
const topic = ref({
    title: '',
    content: '',
    pic: '',
    authId: userStore.userInfo.id,
    // topic中的数据需要传入数据库，所有不写成响应式对象，而只传递value
    position: positionConfig.value
})

const previewInfo = ref({
    pic: '',
    title: '请输入标题',
    avatar: userStore.userInfo.avatar,
    nickname: userStore.userInfo.nickname,
    publishTime: 'xxxx年xx月xx日 xx:xx:xx',
    // 这个属性是与子组件绑定的，如果想要动态更新，必须绑定响应式对象，不能只绑定value
    position: positionConfig
})

// 由于topic绑定的图片坐标不是响应式对象，坐标不会响应式更新，所以这里进行监听
watch(positionConfig, (n, o) => {
    topic.value.position = n
})
// 监听标题文字的变化，实时更新预览图中的标题文字
watch(() => topic.value.title, (n, o) => {
    if (n && n.trim() != '') {
        previewInfo.value.title = n
    } else {
        previewInfo.value.title = '请输入标题'
    }
})
// 编辑器的工具栏配置
const toolbar = [
    'bold',
    'underline',
    'italic',
    '-',
    'title',
    'strikeThrough',
    'sub',
    'sup',
    'quote',
    'unorderedList',
    'orderedList',
    'task',
    '-',
    'codeRow',
    'code',
    'link',
    'image',
    'table',
    'mermaid',
    'katex',
    '-',
    'revoke',
    'next',
    'save',
    '=',
    'pageFullscreen',
    'fullscreen',
    'preview',
    'previewOnly',
    'htmlPreview',
    'catalog',
    'github',
];
// 视频上传限制文件个数
const videoRef = ref(null)
const handleExceed = (files) => {
    videoRef.value.clearFiles()
    nextTick(() => {
        videoRef.value.handleStart(files[0])
    })
}
// 限制封面的文件个数
const fenmianRef = ref(null)
const onExceedFenmian = (files) => {
    fenmianRef.value.clearFiles()
    nextTick(() => {
        fenmianRef.value.handleStart(files[0])
    })
}
// 自定义封面图片的上传
const customUploadFenmian = async (options) => {
    let file = options.file
    let fd = new FormData()
    fd.append('file', file)
    const res = await markdownUploadImgService(fd)  // 上传的位置与markdown中插入的图片位置一致
    if (res.code === 0) {
        imageUrl.value = res.data
        topic.value.pic = res.data
        previewInfo.value.pic = res.data
        // 上传封面之后，一定要修改Pinia中的封面数据，否则刷新之后会失效，给出默认值
        topicStore.setPic(res.data)
    }
    // 清除
    fenmianRef.value.clearFiles()
    // 每次上传完封面之后都先将图片偏移量置为0
    positionConfig.value = {
        width: 0,
        height: 0,
        offsetX: 0,
        offsetY: 0
    }
}
// 默认使用pinia中的数据作为内容
onMounted(() => {
    topic.value.content = topicStore.content
    topic.value.title = topicStore.title
    imageUrl.value = topicStore.pic
    topic.value.pic = topicStore.pic
    previewInfo.value.pic = topicStore.pic
    // 覆写图片偏移量
    positionConfig.value = topicStore.position
})
// 编辑器上传图片,默认支持多文件上传，第一个参数表示文件列表，上传之后的url必须通过callback函数进行返回
const onMarkDownUploadImg = async (files, callback) => {
    let list = []
    // 前端挨个上传
    for (let i = 0; i < files.length; i++) {
        let file = files[i]
        let formdata = new FormData()
        formdata.append('file', file)
        const res = await markdownUploadImgService(formdata)
        if (res.code === 0) {
            ElMessage.success('成功上传一个图片')
            list.push(res.data)
        } else {
            // 上传失败
            throw new Error('文件上传失败')
        }
    }
    // 全部上传成功，将url返回
    callback(list)
}
// 自定义视频上传
const httpRequest = async (options) => {
    loading.value = true
    // console.log(options.file);
    let formdata = new FormData()
    formdata.append('file', options.file)
    const res = await markdownUploadImgService(formdata)
    if (res.code === 0) {
        // 将内容添加到末尾
        let str = `<video src="${res.data}" controls />`
        topic.value.content += str
        // 通知,不需要使用notification，因为drawer的size为100%
        ElMessage.success('上传成功')
    }
    // 上传完成后清空文件列表
    videoRef.value.clearFiles();
    // 改变loading状态
    loading.value = false
}
// 复制img模板到剪贴板
const copyImgTemplateToClipboard = async () => {
    try {
        let template = '<img src="" />'
        await navigator.clipboard.writeText(template)
    } catch (err) {
        console.log('获取模板失败');
    }
    ElMessage.success('复制成功')
}
// markdown的保存按钮，点击保存或使用快捷键ctrl + s均会触发
const onMarkdownSave = () => {
    topicStore.setContent(topic.value.content)  // 保存正文内容
    topicStore.setTitle(topic.value.title)
    // 如果上传了图片才保存图片到Pinia,同时还要保存图片的偏移量数据
    if (topic.value.pic && topic.value.pic != '') {
        topicStore.setPic(topic.value.pic)
        topicStore.setPosition(positionConfig.value)
    }
    ElMessage.success('保存成功')
}
// 点击我要发表按钮
const handleClickAdd = () => {
    drawer.value = true
}
// 清空编辑器的内容
const clearContent = () => {
    ElMessageBox.confirm(
        '你确定要清空内容吗？之前保存的数据将被同步清除哦',
        '提示',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(() => {
        topic.value.content = ''
        topic.value.title = ''
        topic.value.pic = ''
        previewInfo.value.title = '请输入标题'
        previewInfo.value.pic = 'https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/logo3.png'
        // 将清空同步到pinia
        topicStore.setContent('')
        topicStore.setTitle('')
        topicStore.setPic(previewInfo.value.pic)
        // 清除预览图
        imageUrl.value = ''
    }).catch(() => { })
}
// 点击发表按钮
const handleClickPublish = () => {
    if (!topic.value.title || topic.value.title.trim() == '') {
        ElMessage.warning('请添加标题后再发布')
        return;
    }
    if (!topic.value.content || topic.value.content.trim() == '') {
        ElMessage.warning('请编写内容')
        return;
    }
    ElMessageBox.confirm(
        '话题准备就绪，你确定要发布吗，它将被所有人看见哦🎉',
        'tips',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'success'
        }
    ).then(async () => {
        const res = await addTopicService(topic.value)
        if (res.code === 0) {
            ElMessage.success('已发布')
        } else {
            ElMessage.info('服务器好像开小差了哦，请稍后重试')
        }
    }).catch(() => {
        onMarkdownSave()
    })
}

/**主页面逻辑 */
// 分段控制器内容
const currentOption = ref('最热')
const options = ['最新', '最热', '最多好评', '我发表的', '我的收藏']
const searchParams = ref('')
const topicList = ref([])
const getTopicList = async () => {
    // 默认按照评论数量降序排列，参数只需要传递排序方式和搜索条件，用户id等根据token获取
    const res = await getTopicListByConditionService({
        orderWay: currentOption.value,
        condition: searchParams.value
    })
    if(res.code === 0) {
        topicList.value = res.data
    }
}
// 点击查询按钮
const onSearch = () => {
    getTopicList()
}
// 加载数据
onMounted(() => {
    getTopicList()
})
// 组件被激活后使用缓存数据，而不再重新发送请求获取数据
onActivated(() => {
    // 啥也不干
})
// 监听分段控制器的变化
watch(currentOption, (n, o) => {
    getTopicList()
})
// 刷新所有文章列表，这里刷新之后，文章
const handleRefresh = () => {
    // 模拟请求发送
    isLoading.value = true
    getTopicList()
    setTimeout(function () {
        isLoading.value = false
        audioStore.play(refreshAudio)
        ElMessage.success('刷新成功')
    }, 1000)
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden; padding: 15px 20px;">
        <header
            style="width: 100%; height: 50px;  border-bottom: 1px solid #ccc; display: flex; justify-content: space-between;">
            <!-- 分段控制器 -->
            <div>
                <div class="custom-style">
                    <el-segmented v-model="currentOption" :options="options" size="large" />
                </div>
            </div>
            <div style="float: right; margin-right: 30px;">
                <el-button color="#626aef" size="large" plain :icon="Promotion" @click="handleClickAdd">我要发表</el-button>
                <el-button color="#626aef" size="large" @click="handleRefresh" style="margin-left: 10px;"
                    :loading="isLoading">刷新</el-button>
            </div>
        </header>
            <main style="padding: 15px 15px;">
                <!-- 搜索框 -->
                <div class="input-container">
                    <input type="text" v-model="searchParams" placeholder="请输入帖子标题或作者昵称进行查询">
                    <button class="searchBtn" @click="onSearch">查询</button>
                </div>
                <!-- 话题展示区域 -->
                <el-scrollbar height="700">
                <section style="height: 1000px; margin-top: 30px;">
                    <!-- 这个组件，需要使用keepAlieve包裹 -->
                    <DisplayContainer class="list-item" v-for="item in topicList" :key="item.id"  :info="item"  v-if="topicList.length > 0"></DisplayContainer>
                    <el-empty :image="emptyImage" :image-size="300" description="未匹配到结果" v-else></el-empty>
                </section>
            </el-scrollbar>
            </main>
        <el-drawer v-model="drawer" size="100%" title="发表话题" direction="ltr" :with-header="true">
            <!-- 内容区域 -->
            <div style="position: relative; display: flex; justify-content: flex-start; margin-bottom: 30px;">
                <div style="margin-left: 100px; transform: translateY(100px);">
                    <el-upload class="avatar-uploader" ref="fenmianRef" :limit="1" :auto-upload="true"
                        :show-file-list="false" :on-exceed="onExceedFenmian" :http-request="customUploadFenmian">
                        <img v-if="imageUrl" :src="imageUrl" class="avatar" />
                        <el-icon v-else class="avatar-uploader-icon">
                            <Plus />
                        </el-icon>
                    </el-upload>
                </div>
                <div style="margin-left: 100px; transform: translateY(100px);">
                    <el-input v-model="topic.title" type="textarea" placeholder="请输入标题" :rows="8"
                        style="margin-bottom: 50px;"></el-input>
                </div>
                <!-- 预览区域 -->
                <div style="margin-left: 250px; display: flex; justify-content: space-between;">
                    <!-- 图片位移控制区 -->
                    <div style="width: 200px; min-height: 300px; display: flex; flex-direction: column; justify-content: space-between;">
                        <div class="ctl-item">
                            <p class="ctl-label">图片宽度</p>
                            <div>
                                <el-input-number v-model="positionConfig.width" :step="10" :min="0"></el-input-number>
                            </div>
                        </div>
                        <div class="ctl-item">
                            <p class="ctl-label">图片高度</p>
                            <div>
                                <el-input-number v-model="positionConfig.height" :step="10" :min="0"></el-input-number>
                            </div>
                        </div>
                        <div class="ctl-item">
                            <p class="ctl-label">横向偏移量</p>
                            <div>
                                <el-input-number v-model="positionConfig.offsetX" :step="5"></el-input-number>
                            </div>
                        </div>
                        <div class="ctl-item">
                            <p class="ctl-label">纵向偏移量</p>
                            <div>
                                <el-input-number v-model="positionConfig.offsetY" :step="5"></el-input-number>
                            </div>
                        </div>
                    </div>
                    <!-- 展示区 -->
                    <div>
                        <DisplayContainer :info="previewInfo"></DisplayContainer>
                    </div>
                </div>
            </div>

            <div style="width: 100%; border-radius: 5px; margin-bottom: 30px;">
                <MdEditor style="min-height: 760px;" v-model="topic.content" :toolbars="toolbar"
                    @onUploadImg="onMarkDownUploadImg" @onSave="onMarkdownSave" previewTheme="github" />
            </div>
            <div>
                <div>
                    <el-upload style="display: block;" :auto-upload="true" :show-file-list="false"
                        :http-request="httpRequest" ref="videoRef" accept=".mp4" :limit="1" :on-exceed="handleExceed">
                        <el-button size="large" type="success" :icon="Upload" :loading="loading">上传视频</el-button>
                    </el-upload>
                </div>
            </div>
            <div class="footer">
                <el-button type="success" size="large" @click="copyImgTemplateToClipboard">img模板</el-button>
                <el-button type="danger" size="large" @click="clearContent">清空内容</el-button>
                <el-button type="primary" size="large" @click="handleClickPublish">发表</el-button>
            </div>
        </el-drawer>
    </div>
</template>

<style scoped>
/**位移控制器 */
.ctl-item {
    flex: 1;
    padding: 10px 8px;
}
.ctl-item .ctl-label {
    font-size: 16px;
    font-weight: 400;
    color: #8c939d;
    margin-bottom: 15px;
}
/**话题项 */
.list-item {
    float: left;
    margin-right: 70px;
    margin-left: 55px;
    margin-top: 10px;
    margin-bottom: 45px;
}
/**搜索框 */
.input-container {
    height: 45px;
    margin: 0 auto;
    /* margin-top: 10px; */
    width: 800px;
    display: flex;
    align-items: center;
}

input[type="text"] {
    border: 1px solid #a9dfbf;
    border-radius: 4px;
    padding: 10px;
    font-size: 16px;
    font-family: 'Comic Sans MS', cursive, sans-serif;
    outline: none;
    transition: all 0.3s ease;
    flex: 1;
}

input[type="text"]:focus {
    border-color: #2ecc71;
    box-shadow: 0 0 5px rgba(46, 204, 113, 0.5);
}

.searchBtn {
    border: 1px solid #2ecc71;
    border-radius: 4px;
    padding: 10px 15px;
    font-size: 16px;
    font-family: 'Comic Sans MS', cursive, sans-serif;
    background-color: #2ecc71;
    color: white;
    cursor: pointer;
    outline: none;
    transition: all 0.3s ease;
    margin-left: 10px;
    /* 设置输入框和按钮之间的间距 */
}

.searchBtn:active {
    background-color: #27ae60;
    border-color: #27ae60;
    transform: scale(0.98);
    /* 点击时稍微缩小按钮 */
}

.avatar-uploader .avatar {
    width: 178px;
    height: 178px;
    display: block;
}

:deep(.avatar-uploader .el-upload) {
    border: 1px dashed var(--el-border-color);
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

/**编辑器 */
/* 调整所有工具栏图标大小 */
:deep(.md-editor-toolbar-item) {
    padding: 8px;
    /* 增大按钮内边距 */
}

:deep(.md-editor-toolbar-item svg) {
    width: 24px;
    /* 设置SVG宽度 */
    height: 24px;
    /* 设置SVG高度 */
}

/**编辑器默认字体大小 */
:deep(.md-editor .cm-editor) {
    font-size: 16px;
}

/**分段控制器 */
.custom-style .el-segmented {
    --el-segmented-item-selected-color: var(--el-text-color-primary);
    --el-segmented-item-selected-bg-color: #2ecc71;
    --el-border-radius-base: 16px;
}

.footer {
    position: fixed;
    bottom: 5px;
    right: 35px;
}

.form-item-font {
    font-size: 16px;
    color: rgb(46, 45, 45, .5);
    margin-bottom: 5px;
}

/* :deep(.md-editor-toolbar) {
    height: 60px;
    transform: translateY(-10px);
}

:deep(.md-editor-toolbar-left) {
    transform: scale(1.6);
    transform-origin: left top;
}

:deep(.md-editor-toolbar-right) {
    transform: translateX(-120px) scale(1.6);
    transform-origin: left top;
} */
</style>