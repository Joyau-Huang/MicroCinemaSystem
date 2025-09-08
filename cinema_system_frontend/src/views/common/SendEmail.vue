<script setup>
import { onBeforeUnmount, ref, shallowRef, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Right, Delete, Link, Promotion, Switch, Eleme } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
import { sendOfficalEmail } from '@/api/common'
// wangEditor
import '@wangeditor/editor/dist/css/style.css' // 引入 css
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import ikun from '@/img/ikun.jpg'
const router = useRouter()
const route = useRoute()
const goBack = () => {
    router.back()
}
// 发件邮箱只支持qq邮箱，收件邮箱支持任意邮箱
// 接收路由跳转时传递来的参数
const routeParams = ref({})
// 接收邮件信息
const emailData = ref({
    from: '3543520679@qq.com',
    receiveId: '',
    role: '',
    to: '',
    title: '',
    content: '<p>Hello World!</p>',
    toId: '',
    toRole: '',
    file: null
})
onMounted(() => {
    routeParams.value = {
        nickname: route.query.nickname,
        avatar: route.query.avatar,
        email: route.query.email,
        role: route.query.toRole,
        toId: route.query.toId
    }
    // console.log('页面加载后拿到的路径参数：', routeParams.value);
    // 信息拷贝
    emailData.value.to = route.query.email
    emailData.value.toRole = route.query.toRole
    emailData.value.toId = route.query.toId
})
// 富文本编辑器
// 编辑器实例，必须用 shallowRef
const editorRef = shallowRef()
const mode = ref('default')
// 内容 HTML
// const valueHtml = ref('<p>hello</p>')

const toolbarConfig = {}
const editorConfig = {
    placeholder: '请输入邮件内容...',
    MENU_CONF: {
        uploadImage: {
            fieldName: 'file',  // 与后端接收的参数名称一致，且表示传递的类型是一个文件，详情可以到网络中抓取这个请求
            server: '/api/common/uploadToEmailPic', // 后端接口地址,这里需要加上/api,否则不会代理，导致跨域或404
            customInsert(res, insertFn) {
                // res 即服务端的返回结果
                console.log('图片上传，服务端返回的结果： ', res);
                let url = res.data
                // 从 res 中找到 url alt href ，然后插入图片
                // insertFn(url, alt, href)
                insertFn(url)
            }
        },
        // 视频配置
        uploadVideo: {
            fieldName: 'file',
            server: '/api/common/uploadToEmailPic',
            // 单个文件的最大体积限制，默认为 10M
            maxFileSize: 150 * 1024 * 1024, // 190M,后端真实限制最大大小为200MB， 这里设置为150MB，这样，可以保证除了这个视频还可以传递其它的一些数据
            customInsert(res, insertFn) {
                let url = res.data
                insertFn(url)
            }
        }
    }
}
// 组件销毁时，也及时销毁编辑器
onBeforeUnmount(() => {
    const editor = editorRef.value
    if (editor == null) return
    editor.destroy()
})
const handleCreated = (editor) => {
    editorRef.value = editor // 记录 editor 实例，重要！
}


// 清空内容
const clearContent = () => {
    ElMessageBox.confirm(
        '你确定要清空邮件内容吗',
        '警告',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning',
        }
    ).then(() => {
        emailData.value.content = ''
        emailData.value.title = ''
        emailData.value.file = null  // 清空邮件内容
        ElMessage({
            type: 'success',
            message: '清除成功',
        })
    })
}
// 表单校验规则
// 先定义一个方法自定义邮箱校验
const emailVerifiction = (rule, value, callback) => {
    if (value === '') {
        callback(new Error('邮箱不能为空'))
    }
    let reg = RegExp(/@/)
    if (value.match(reg)) {
        // 正则校验通过
        callback()
    } else {
        callback(new Error('请输入正确的邮箱格式'))
    }
}
const rules = ref({
    from: [
        { validator: emailVerifiction, trigger: 'blur' }
    ],
    to: [
        { validator: emailVerifiction, trigger: 'blur' },
    ],
    title: [
        { required: true, message: '请输入标题', trigger: 'blur' },
    ]
})
// 获取表单
const form = ref()
// 邮箱变更事件，已经弃用
const handleChangeEmail = () => {
    if (userStore.userInfo.email) {
        emailData.value.from = userStore.userInfo.email
    } else {
        ElNotification({
            title: '操作失败',
            message: '您好像还没有绑定邮箱哦😜',
            type: 'error'
        })
    }

}
// 限制1个文件
const attachement = ref(null)
const handleExceed = (files) => {
    attachement.value.clearFiles()
    nextTick(() => {
        attachement.value.handleStart(files[0])
    })
}
const beforeUpload = async (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 10) {
        ElMessage.error('海报大小不能超过10MB!')
        return false
    }
    return true
}
// 自定义文件上传(附件)
const emailFile = ref(null)  // 暂存附件数据
const handleHttpRequest = async (data) => {
    let file = data.file
    emailFile.value = file
    // return file 
    // console.log(file);
    
    // let filedata = new FormData()
    // filedata.append('file', file)
    // 这里的附件并不是真实上传到服务器，而是将它作为参数向后端传递
    // emailData.value.file = filedata
}

// 发送邮件
const sendLoading = ref(false)
const handleSendMail = async () => {
    // 表单校验
    await form.value.validate()
    sendLoading.value = true
    // 这里可能有附件，所以整个请求参数先封装成formdata再发送
    let formdata = new FormData()
    formdata.append('content', emailData.value.content)
    formdata.append('title', emailData.value.title)
    formdata.append('from', emailData.value.from)
    formdata.append('to', emailData.value.to)
    formdata.append('toId', emailData.value.toId)
    formdata.append('toRole', emailData.value.toRole)
    formdata.append('file', emailFile.value)
    const res = await sendOfficalEmail(formdata)
    if (res.code === 0) {
        ElNotification({
            title: '操作成功',
            message: '邮件已成功发送',
            type: 'success'
        })
    }
    sendLoading.value = false
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header style="padding-left: 15px; height: 60px; padding-top: 10px; padding-bottom: 15px;">
            <el-page-header @back="goBack">
                <template #content>
                    <span class="text-large font-600 mr-3"> 发送邮件</span>
                </template>
            </el-page-header>
        </header>
        <el-scrollbar height="780">
            <main style="width: 100%;background-color: #fff; padding-left: 20px; padding-right: 20px;">
                <el-card style="width: 100%;">
                    <template #header>
                        <div class="card-header">
                            <span style="font-size: 16px;">发邮件给: &nbsp;&nbsp;&nbsp; {{ routeParams.nickname || ''
                                }}</span>
                        </div>
                        <div class="avatarBox">
                            <div class="avatar">
                                <img :src="routeParams.avatar || ikun" alt="avatar">
                            </div>
                        </div>
                    </template>
                    <!-- 卡片主体，富文本编辑器 -->
                    <div>
                        <el-form :inline="true" label-position="top" :rules="rules" ref="form" :model="emailData">
                            <el-form-item label="发件邮箱：" prop="from" style="margin-right: 500px;">
                                <el-input type="text" disabled v-model="emailData.from"></el-input>
                                <!-- <el-tooltip content="更换成自己的邮箱" placement="top-start">
                                    <el-button type="primary" :icon="Switch" size="large" style="margin-left: 30px;"
                                        @click="handleChangeEmail"></el-button>
                                </el-tooltip> -->
                            </el-form-item>
                            <el-form-item label="收件人邮箱：" prop="to">
                                <el-input type="text" v-model="emailData.to"></el-input>
                            </el-form-item>
                            <el-form-item label="标题：" prop="title">
                                <el-input type="text" v-model="emailData.title"></el-input>
                            </el-form-item>
                        </el-form>
                    </div>
                    <div class="editorContainer" style="border: 1px solid #ccc; font-size: 16px;">
                        <Toolbar style="border-bottom: 1px solid #ccc" :editor="editorRef"
                            :defaultConfig="toolbarConfig" :mode="mode" />
                        <Editor style="height: 500px; overflow-y: hidden;" v-model="emailData.content"
                            :defaultConfig="editorConfig" :mode="mode" @onCreated="handleCreated" />
                    </div>
                    <template #footer>
                        <div style="width: 100%; height: 100px; display: flex; justify-content: space-between;">
                            <div class="left">
                                <el-tooltip content="清空内容" placement="top-start">
                                    <el-button type="danger" :icon="Delete" circle size="large"
                                        style="margin-right: 30px;" @click="clearContent"></el-button>
                                </el-tooltip>
                                <!-- 添加附件 -->
                                <el-upload ref="attachement" class="upload-demo"
                                     :limit="1"
                                     :before-upload="beforeUpload"
                                     :http-request="handleHttpRequest"
                                    :on-exceed="handleExceed" :auto-upload="true">
                                    <template #trigger>
                                        <el-button type="primary">添加附件</el-button>
                                    </template>
                                    <!-- <el-button class="ml-3" type="success" @click="submitUpload">
                                        upload to server
                                    </el-button> -->
                                    <template #tip>
                                        <div class="el-upload__tip text-red">
                                            限制一个附件，重复上传会进行覆盖
                                        </div>
                                    </template>
                                </el-upload>
                            </div>
                            <div class="right">
                                <div style="margin-right: 30px;">
                                    <el-button color="#626aef" size="large" @click="handleSendMail"
                                        :loading-icon="Eleme" :loading="sendLoading">
                                        发送
                                        <el-icon>
                                            <Promotion />
                                        </el-icon>
                                    </el-button>
                                </div>
                            </div>
                        </div>
                    </template>
                </el-card>
            </main>
        </el-scrollbar>
    </div>
</template>

<style scoped>
* {
    user-select: none;
}

:deep(.el-form-item__label) {
    font-size: 17px;
}

:deep(.el-input) {
    width: 400px;
    height: 40px;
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

:deep(.w-e-scroll) {
    font-size: 18px !important;
}

.avatarBox {
    height: 60px;
    margin-top: 5px;
    margin-bottom: 10px;
    position: relative;
}

.avatar {
    position: absolute;
    top: 20px;
    left: 5px;
    width: 50px;
    height: 50px;
    border-radius: 50%;
    background-color: pink;
    overflow: hidden;
}

.avatar img {
    width: 100%;
    height: 100%;
    border-radius: inherit;
}

.left {
    padding-top: 20px;
    flex: 1;
    /* border: 1px solid red; */
    display: flex;
}

.right {
    padding-top: 20px;
    flex: 1;
    /* border: 1px solid purple; */
    display: flex;
    justify-content: flex-end;
}
</style>