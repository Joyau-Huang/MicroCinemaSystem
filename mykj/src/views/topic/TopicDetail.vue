<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { Back } from '@element-plus/icons-vue'
import { useRouter, useRoute } from 'vue-router'
import MyInput from './components/MyInput.vue'
import ThemeSwitcher from './components/ThemeSwitcher.vue'
import emptyImage from '@/img/empty01.png'
import {
    getTopicDataByIdService,
    incrementTopicViewService,
    toggleLikeStatusService,
    toggleBookmarkStatusService,
    addTopicCommentService,
    getCommentByIdService,
    deleteTopicService,
    deleteCommentService
} from '@/api/topic.js'
import { getUserInfoByIdService } from '@/api/userService.js'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
const router = useRouter()
const route = useRoute()
const drawer = ref(false)  // 回复的抽屉
const themeOptions = ref([
    'default',
    'github',
    'vuepress',
    'mk-cute',
    'smart-blue',
    'cyanosis',
])
const currentTheme = ref('default')
// 侧边栏的样式动画
// 初始化点赞、收藏状态和动画显示状态
const isLiked = ref(false);
const isBookmarked = ref(false);
const showLikeOverlay = ref(false);
const showBookmarkOverlay = ref(false);
// 获取文章详情数据
const topic = ref({})
const getTopicData = async () => {
    const res = await getTopicDataByIdService(route.query.topicId)
    if (res.code === 0) {
        topic.value = res.data
        // 根据获取到的响应来判断点赞和收藏的状态
        isLiked.value = topic.value.hasBeenLiked
        isBookmarked.value = topic.value.hasBeenCollect
    }
}

// 获取评论数据
const comments = ref([])
const getCommentList = async () => {
    const res = await getCommentByIdService(route.query.topicId)
    if (res.code === 0) {
        comments.value = res.data
    }
}
// markdown编辑器的预览配置
import { MdPreview, MdCatalog } from 'md-editor-v3';
// 切换点赞状态
const toggleLike = async () => {
    if (!isLiked.value) {
        // 未点赞时，点赞并显示动画
        isLiked.value = true;
        showLikeOverlay.value = true;
        // 向数据库中插入数据，使得点赞数据持久化
        const res = await toggleLikeStatusService({
            flag: true,
            topicId: route.query.topicId
        })
        if (res.code === 0) {
            // 点赞成功就刷新一下数据
            getTopicData()
        }
    } else {
        // 已点赞时，取消点赞，不显示动画
        isLiked.value = false;
        // 删除数据库中的某条数据，使得取消点赞的状态被持久化
        const res = await toggleLikeStatusService({
            flag: false,
            topicId: route.query.topicId
        })
        if (res.code === 0) {
            // 取消点赞成功也要刷新数据
            getTopicData()
        }
    }
};

// 切换收藏状态
const toggleBookmark = async () => {
    if (!isBookmarked.value) {
        isBookmarked.value = true;
        showBookmarkOverlay.value = true;
        // 收藏
        const res = await toggleBookmarkStatusService({
            flag: true,
            topicId: route.query.topicId
        })
        if (res.code === 0) {
            getTopicData()
        }
    } else {
        isBookmarked.value = false;
        // 取消收藏
        const res = await toggleBookmarkStatusService({
            flag: false,
            topicId: route.query.topicId
        })
        if (res.code === 0) {
            getTopicData()
        }
    }
};

// 隐藏点赞动画
const hideLikeOverlay = () => {
    showLikeOverlay.value = false;
};

// 隐藏收藏动画
const hideBookmarkOverlay = () => {
    showBookmarkOverlay.value = false;
};

// 预留举报逻辑
const handleReport = () => {
    // 这里添加举报的具体逻辑
};
// preview.css相比style.css少了编辑器那部分样式
import 'md-editor-v3/lib/preview.css';
const id = 'preview-only';
const scrollElement = document.getElementById('mdPreview');



// 自增浏览量
const incrementView = async () => {
    await incrementTopicViewService(route.query.topicId)
    // 刷新一次
    getTopicData()
}

onMounted(() => {
    // 自增完成之后会自动获取新的话题数据
    incrementView()
    // 获取评论列表
    getCommentList()
})


// 富文本输入框数据
const content = ref('')   // 暂存输入框数据
const replyParams = ref(null)  // 记录回复的参数
// 按下x键打开评论区，需要判断光标当前不在可输入的元素上
const imgUploadDisabled = ref(false)
const openCommentInput = () => {
    if (document.activeElement.tagName !== 'INPUT' &&
        document.activeElement.tagName !== 'TEXTAREA' &&
        !document.activeElement.isContentEditable) {
        // 打开评论区逻辑
        // 使用x键打开，默认为自己发表，而不是回复,可以上传图片
        imgUploadDisabled.value = false
        // 如果之前点击了回复，那么会保存回复的参数，需要去除
        replyParams.value = null
        // 子组件标记弹层可打开，因为请求在子组件中发送，发送成功之后，子组件需要控制抽屉的开关
        open.value = true
        drawer.value = !drawer.value
    }
}
const commentEditorRef = ref(null) // 获取组件实例
// 从侧边栏打开评论区
const focusEditor = () => {   // 经过测试，输入框发在抽屉里无法被聚焦，所以点击它直接打开弹层即可
    imgUploadDisabled.value = false
    replyParams.value = null
    drawer.value = true
}

// 点击回复按钮
const handleClickReply = (userId, nickname, parent) => {
    // 点击回复之前，先清空输入框中的所有内容
    content.value = ''
    // 回复需要禁用上传图片
    imgUploadDisabled.value = true
    drawer.value = true
    // 组装回复的参数，回复人id + 回复人的姓名 + 父级评论id
    replyParams.value = {
        targetId: userId,
        targetName: nickname,
        pid: parent
    }
}

// 子组件点击提交评论按钮
const onCommentSubmit = async () => {
    // 组装参数
    let obj
    if (replyParams.value) {
        // 有回复参数
        obj = {
            comment: content.value,
            topicId: route.query.topicId,
            targetId: replyParams.value.targetId,
            pid: replyParams.value.pid
        }
    } else {
        // 直接发表
        obj = {
            comment: content.value,
            topicId: route.query.topicId,
            targetId: null,
            pid: null
        }
    }
    // 发送请求
    const res = await addTopicCommentService(obj)
    if (res.code === 0) {
        // 发送成功之后，关闭弹层，并拉取最新的评论数据
        drawer.value = false
        getCommentList()
    }
}

// 删除一篇文章，仅发布人自己可删除
const deleteTopic = () => {
    ElMessageBox.confirm(
        '你确定要删除该帖子吗',
        '提示',
        {
            confirmButtontext: '确认',
            cancelButtonText: '取消',
            type: 'info'
        }
    ).then(async () => {
        const res = await deleteTopicService(route.query.topicId)
        if (res.code === 0) {
            ElNotification({
                title: '操作成功',
                message: '您删除了一篇帖子, 系统将于3秒后自动返回',
                type: 'success',
            })
            setTimeout(() => {
                router.back()
            }, 3000)
        }
    }).catch(() => { })
}

// 删除自己发表的评论
const handleClickComment = async (commentId) => {
    const res = await deleteCommentService(commentId)
    if (res.code === 0) {
        ElMessage.success('删除成功')
        getCommentList()  // 重新拉取评论列表即可
    }
}
onMounted(() => {
    window.addEventListener('keydown', openCommentInput)
})

// 组件卸载时，清除监听事件
onUnmounted(() => {
    window.removeEventListener('keydown', openCommentInput)
})
</script>


<template>
    <div style="width: 100%; height: 100%; background-color: #fff;">
        <header style="height: 50px; padding: 10px 10px;">
            <el-button text size="large" :icon="Back" @click="router.back()">返回</el-button>
        </header>
        <main style="padding: 15px 30px; padding-right: 100px; position: relative;">
            <el-scrollbar height="750">
                <!-- 添加包裹容器控制居中 -->
                <div class="title-wrapper">
                    <p class="title">{{ topic.title }}</p>
                </div>
                <!-- 信息展示区域 -->
                <div class="info-container">
                    <div class="info-area">
                        <div class="interaction-info">
                            <span class="interaction-item">
                                <i class="icon icon-like fa-solid fa-thumbs-up"></i>
                                <span class="item-text">点赞数</span>
                                <span>{{ topic.love || 0 }}</span>
                            </span>
                            <span class="interaction-item">
                                <i class="icon icon-view fa-solid fa-eye"></i>
                                <span class="item-text">浏览量</span>
                                <span>{{ topic.pageView || 0 }}</span>
                            </span>
                            <span class="interaction-item">
                                <i class="icon icon-comment fa-solid fa-fire"></i>
                                <span class="item-text">热度</span>
                                <span>{{ topic.heat || 0 }}</span>
                            </span>
                        </div>
                        <div class="left-info">
                            <img class="avatar" :src="topic.avatar" alt="头像">
                            <span class="nickname">{{ topic.nickname }}</span>
                        </div>
                        <span v-if="topic.publishTime" class="time">{{ topic.publishTime }}</span>
                    </div>
                </div>

                <section id="mdPreview">
                    <MdPreview :id="id" :modelValue="topic.content" :previewTheme="currentTheme" />
                    <MdCatalog :editorId="id" />
                </section>
                <!-- 评论区 -->
                <section class="commentArea">
                    <p class="commentHeader">-- 用户评论</p>
                    <div class="commentMain">
                        <!-- <div style="margin-bottom: 40px;">
                            <MyInput ref="commentEditorRef" v-model="content"></MyInput>
                        </div> -->
                        <!--一个根评论-->
                        <div class="comment-item" v-if="comments.length > 0" v-for="item in comments" :key="item.id">
                            <div class="root-item">
                                <div class="root-item-left">
                                    <div class="avatarBox">
                                        <img :src="item.publisherAvatar" alt="avatar"
                                            style="width: 100%; height: 100%; border-radius: inherit;">
                                    </div>
                                </div>
                                <div class="root-item-right">
                                    <div class="root-item-nickname">{{ item.publisherNickname }}
                                        <div v-if="item.publisher == topic.authId" class="authFlag">
                                            <div class="auth_inner">作者</div>
                                        </div>
                                    </div>
                                    <!-- 根评论可以展示富文本内容，需要使用v-html,子级评论不需要 -->
                                    <div class="root-item-content" v-html="item.comment"></div>
                                    <div class="root-item-footer">
                                        <span>{{ item.createTime }}</span>
                                        <span class="reply"
                                            @click="handleClickReply(item.publisher, item.publisherNickname, item.id)">回复</span>
                                        <span class="deleteComment" v-if="item.publisher == userStore.userInfo.id"
                                            @click="handleClickComment(item.id)">删除</span>
                                    </div>
                                </div>
                            </div>
                            <!--子评论-->
                            <div class="sub-comment-item" v-for="subItem in item.childrenComments" :key="subItem.id">
                                <div class="sub-comment-item-avatarBox">
                                    <img :src="subItem.publisherAvatar" alt="avatar"
                                        style="width: 100%; height: 100%; border-radius: inherit;">
                                </div>
                                <div class="sub-comment-item-main">
                                    <div class="upper">
                                        <span>{{ subItem.publisherNickname }} 回复 </span>
                                        <span style="color: rgb(0, 174, 236);"> @{{ subItem.targetNickname }}</span>
                                        <span style="font-size: 17px; margin-left: 30px; color: rgb(33, 34, 37);">
                                            {{ subItem.comment }}
                                        </span>
                                    </div>
                                    <div class="footer">
                                        <span>{{ subItem.createTime }}</span>
                                        <span class="reply"
                                            @click="handleClickReply(subItem.publisher, subItem.publisherNickname, item.id)">回复</span>
                                        <span class="deleteComment" v-if="subItem.publisher == userStore.userInfo.id"
                                            @click="handleClickComment(subItem.id)">删除</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div v-else>
                            <el-empty :image="emptyImage" :image-size="200" description="抢沙发"></el-empty>
                        </div>
                    </div>
                </section>
            </el-scrollbar>
            <!-- 主题切换组件 -->
             <div class="themeToggle">
                <ThemeSwitcher v-model="currentTheme" :options="themeOptions"></ThemeSwitcher>
             </div>
            <!-- 侧边栏 -->
            <section class="aside">
                <i class="aside-icon fa-solid fa-thumbs-up" :style="{ color: isLiked ? 'pink' : '#666' }"
                    @click="toggleLike"></i>
                <i class="aside-icon fa-solid fa-star" :style="{ color: isBookmarked ? 'gold' : '#666' }"
                    @click="toggleBookmark"></i>
                <i class="aside-icon fa-solid fa-comment" style="color: #666;" @click="focusEditor"></i>
                <i v-if="userStore.userInfo.id === topic.authId" @click="deleteTopic"
                    class="aside-icon fa-solid fa-trash-alt" style="color: #666;"></i> <!-- 新增的删除图标 -->
            </section>
            <!-- 动画弹层 -->
            <div class="overlay" :class="{ show: showLikeOverlay }" @animationend="hideLikeOverlay">
                <i class="thumb-icon fa-solid fa-thumbs-up"></i>
            </div>
            <div class="overlay" :class="{ show: showBookmarkOverlay }" @animationend="hideBookmarkOverlay">
                <i class="star-icon fa-solid fa-star"></i>
            </div>
        </main>
        <!-- 抽屉，用于回复 -->
        <el-drawer v-model="drawer" direction="btt" size="40%" title="回复" :with-header="false">
            <div style="margin: 10px 0px;">
                <div v-if="replyParams">
                    <span style="color: rgba(1,1,1,.6);">回复 </span>
                    <span style=" color: rgb(0, 174, 236);"> @{{ replyParams.targetName }}</span>
                </div>
            </div>
            <div>
                <!-- <div contenteditable="true" class="input-field" :innerHTML="content" ref="rootPublishIpt"></div> -->
                <div>
                    <MyInput ref="commentEditorRef" @submit="onCommentSubmit" v-model="content"
                        :imgUploadDisabled="imgUploadDisabled" placeholder="发个友好的评论见证当下"></MyInput>
                </div>
            </div>
        </el-drawer>
    </div>
</template>


<style scoped>
/**评论区作者标记的样式 */
.authFlag {
    margin-left: 20px;
    padding: 2px 2px;
    font-size: 16px;
    position: relative;
}

.auth_inner {
    padding-left: 7px;
    width: 50px;
    height: 30px;
    line-height: 30px;
    position: absolute;
    top: 17px;
    left: 0;

    /* 新字体配置 */
    font-family: 'Quicksand', 'HarmonyOS Sans', system-ui, sans-serif;
    letter-spacing: 0.5px;

    /* 新色彩方案 */
    color: #fff;
    background: linear-gradient(135deg,
            #FF8877 0%,
            #FF6666 100%);

    /* 边框与细节 */
    border: 1px solid #FF7777;
    border-radius: 4px;
}


.input-field {
    min-height: 100px;
    border: 1px solid #ccc;
    padding: 10px;
    outline: none;
}

.comment-item {
    border-bottom: 1px solid #ccc;
    padding-bottom: 10px;
    margin-bottom: 10px;
}

/**根评论发表区域 */
.root-piblish-area {
    width: 100%;
    height: 100px;
    /* border: 1px solid #ccc; */
    margin: 20px 0px;
    border-radius: 5px;
    margin-bottom: 50px;
}

.root-publish-main {
    width: 100%;
    display: flex;
    justify-content: flex-start;
}

.root-publish-avatarBox {
    margin-top: 10px;
    margin-left: 20px;
    width: 80px;
    height: 80px;
    border-radius: 50%;
    background-color: wheat;
    overflow: hidden;
}

.root-publish-textarea {
    min-height: 100px;
    width: calc(100% - 80px);
    /* border: 1px solid #ccc; */
    margin-left: 20px;
}

.root-item {
    width: 95%;
    /* border: 1px solid #ccc; */
    border-radius: 5px;
    min-height: 160px;
    display: flex;
    justify-content: flex-start;
}

.root-item-left {
    width: 120px;
    height: 100%;
    border: 1px solid balck;
    border-radius: inherit;
    position: relative;
}

.root-item-left .avatarBox {
    width: 80px;
    height: 80px;
    background-color: wheat;
    border-radius: 50%;
    position: absolute;
    top: 10px;
    left: 20px;
    overflow: hidden;
}

.root-item-right {
    width: 100%;
    border-radius: inherit;
}

.root-item-right .root-item-nickname,
.root-item-right .root-item-content,
.root-item-right .root-item-footer {
    padding-left: 10px;
    width: 100%;
    border-radius: inherit;
}

.root-item-right .root-item-nickname {
    height: 50px;
    font-size: 17px;
    line-height: 65px;
    color: rgb(251, 140, 171);
    display: flex;
    justify-content: flex-start;
}

.root-item-right .root-item-content {
    padding-top: 15px;
    font-size: 19px;
    font-family: 'Courier New', Courier, monospace;
    min-height: 70px;
}

.root-item-right .root-item-footer {
    min-height: 40px;
    line-height: 40px;
    font-size: 15px;
    color: rgb(157, 162, 168);
}

.reply {
    margin-left: 50px;
    cursor: pointer;
}

.reply:hover {
    color: rgb(0, 174, 236);
}

.deleteComment {
    margin-left: 20px;
    cursor: pointer;
}

.deleteComment:hover {
    color: #FF7777;
}

.sub-comment-item {
    padding: 10px 0;
    margin-left: 120px;
    width: calc(95% - 120px);
    min-height: 110px;
    /* border: 1px solid black; */
    border-radius: inherit;
    display: flex;
    justify-content: flex-start;
}

.sub-comment-item .sub-comment-item-avatarBox {
    width: 50px;
    height: 50px;
    border-radius: 50%;
    background-color: wheat;
}

.sub-comment-item .sub-comment-item-main {
    width: calc(100% - 50px);
    /* border: 1px solid red; */
}

.sub-comment-item .sub-comment-item-main .upper,
.sub-comment-item .sub-comment-item-main .footer {
    padding-left: 10px;
    /* border: 1px solid black; */
}

.sub-comment-item .sub-comment-item-main .upper {
    min-height: 50px;
    line-height: 50px;
    color: rgb(113, 118, 124);
}

.sub-comment-item .sub-comment-item-main .footer {
    height: 40px;
    font-size: 15px;
    line-height: 40px;
    color: rgb(157, 162, 168);
}

.commentArea {
    width: 100%;
    margin-top: 50px;
    border-radius: 3px;
    margin-bottom: 50px;
}

.commentHeader {
    padding-left: 25px;
    font-size: 22px;
    height: 50px;
    line-height: 50px;
    font-family: 'Courier New', Courier, monospace;
    background-color: rgb(237, 240, 240);
    border-radius: 3px;
    margin-bottom: 20px;
}

.commentMain {
    width: 100%;
    min-height: 120px;
}

/**标题需要下划线效果 */
.title-wrapper {
    text-align: center;
    /**保持整体居中 */
}

.title {
    display: inline-block;
    /* 关键属性：使宽度由内容决定 */
    text-align: center;
    font-size: 22px;
    line-height: 40px;
    font-weight: 600;
    font-family: 'Courier New', Courier, monospace;
    /* font-family: Arial, Helvetica, sans-serif; */
    background: linear-gradient(to right, #c6e4d9 0%, #4caf7d 100%) no-repeat right bottom;
    background-size: 0px 2px;
    transition: background-size .5s;
}

.title:hover {
    background: linear-gradient(to right, #c6e4d9 0%, #4caf7d 100%) no-repeat left bottom;
    background-size: 100% 2px;
}

/**主题切换组件定位 */
.themeToggle {
    position: fixed;
    top: 220px;
    right: 15px;
}
/**侧边栏效果 */
.aside {
    position: fixed;
    top: 330px;
    right: 10px;
    width: 70px;
    height: 290px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: space-around;
    background-color: rgba(207, 207, 207, 0.3);
    backdrop-filter: blur(10px);
    -webkit-backdrop-filter: blur(10px);
    border-radius: 10px;
}

.aside-icon {
    font-size: 32px;
    cursor: pointer;
    transition: color 0.3s ease;
}

.aside-icon:hover {
    color: #333;
}

.aside-icon:active {
    transform: scale(0.9);
}

.overlay {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.5);
    display: none;
    justify-content: center;
    align-items: center;
    z-index: 1000;
}

.overlay.show {
    display: flex;
}

.thumb-icon {
    font-size: 100px;
    color: pink;
    animation: pop 0.5s ease-out;
}

.star-icon {
    font-size: 100px;
    color: gold;
    animation: pop 0.5s ease-out;
}

@keyframes pop {
    0% {
        transform: scale(0);
    }

    80% {
        transform: scale(1.2);
    }

    100% {
        transform: scale(1);
    }
}

.report-icon {
    /* color: orange; */
    color: #666;
}

/* 信息展示区域 */
.info-container {
    margin: 10px auto;
    /* width: 500px; */
    margin-top: 30px;
    margin-bottom: 50px;
}

.info-area {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 14px;
    color: #666;
    margin-top: 10px;
}

.left-info {
    display: flex;
    align-items: center;
}

.avatar {
    width: 45px;
    height: 45px;
    border-radius: 50%;
    margin-right: 10px;
}

.nickname {
    font-size: 16px;
}

.interaction-info {
    display: flex;
    gap: 30px;
    /* 加大数据之间的间隔 */
}

.interaction-item {
    display: flex;
    flex-direction: column;
    align-items: center;
    color: #333;
}

.icon {
    display: inline-block;
    width: 26px;
    height: 26px;
    margin-bottom: 5px;
    background-size: cover;
    color: gray;
    /* 设置图标颜色为灰色 */
    background-image: none;
    /* 移除原有的背景图片 */
    font-size: 26px;
}

.icon-like {
    color: pink;
    /* 设置点赞图标颜色为粉色 */
}

.icon-comment {
    color: orange;
    /* 设置评论图标颜色为橙色 */
}

.item-text {
    font-size: 14px;
    color: #666;
}
</style>