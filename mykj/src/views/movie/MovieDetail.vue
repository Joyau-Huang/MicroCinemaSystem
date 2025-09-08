<script setup>
import { ref, onMounted, onBeforeUnmount, onUnmounted } from 'vue'
import { Back, Select, Pointer, Promotion } from '@element-plus/icons-vue'
import { useRouter, useRoute } from 'vue-router'
import { 
    getMovieInfoById, 
    publishCommentService, 
    getAllMovieCommentService, 
    getAllSensitiveWordService,
    checkUserLookThisService,
    getUserRateService,
    addRateToMovieService
} from '@/api/movieService.js'
import { useGlobalFlag, useUserStore } from '@/stores'
import defaultAvatar from '@/img/vueAvatar.png'
const userStore = useUserStore()
const globalFlag = useGlobalFlag()
import DPlayer from 'dplayer'
// 必须在挂载之后加载配置，创建播放器实例
var dp;
const router = useRouter()
const route = useRoute()
const colors = ref(['#99A9BF', '#F7BA2A', '#FF9900'])  // 评分组件的颜色
const movieId = ref()
const movieInfo = ref({})
const drawer = ref(false)   // 抽屉
const tourBtnRef = ref(null)  // 漫游式导航
const rateRef = ref(null)   // 漫游式导航
const dpalyerRef = ref(null)  // 漫游式导航
const open = ref(false)  // 漫游式导航开关
const sensitiveWords = ref([])  // 违禁词列表
const commentData = ref({   // 发表评论的输入框
    comment: '',   // 评论的内容
    userId: userStore.userInfo.id,   // 发表评论的人的id
    userName: userStore.userInfo.nickname,   // 发表评论的人的名字
    userAvatar: userStore.userInfo.avatar,     // 发表评论的人的头像
    foreignId: route.query.movieId,  // 关联影片
    target: '',   // 回复用户的id
    targetName: '',    // 回复用户的名字
    targetAvatar: '',   // 回复用户的头像
    pid: '',            // 该评论的父级评论的id,只有回复的评论才会给pid
    createTime: ''   // 评论时间,后端给值
})
// 用户对电影的评分
const userRate = ref()
// 获取全部违禁词
const getAllSensitiveWords = async () => {
    const res = await getAllSensitiveWordService()
    if(res.code === 0) {
        // 违禁词数组是一个字符串数组，后端返沪的是一个数组包对象，这里需要剥掉一层
        let originList = res.data
        if(originList != null && originList.length > 0) {
            for(let i = 0;i < originList.length;i++){
                sensitiveWords.value.push(originList[i].words)   // 只添加词语，不需要id
            }
        }
    }
}
// 评论区数据
const commentList = ref([])
const getCommentList = async () => {
    const res = await getAllMovieCommentService(route.query.movieId)
    if (res.code === 0) {
        commentList.value = res.data
    }
}
// 查询当前用户是否观看过此电影
const isSeen = ref(false)
const checkIsSeen = async() => {
    const res = await checkUserLookThisService(userStore.userInfo.id, route.query.movieId)
    if(res.code === 0) {
        isSeen.value = res.data > 0
    }
}
// 查询该用户是否对该电影进行过评分，如果是，改变评分数据
const getUserRate = async () => {
    const res = await getUserRateService(userStore.userInfo.id, route.query.movieId)
    if(res.code === 0) {
        userRate.value = res.data
    }
}
// 添加用户评分
const addUserRate = async() => {
    // ElMessage.success(`${userRate.value}`)
    const res = await addRateToMovieService(userStore.userInfo.id, route.query.movieId, userRate.value)
    if(res.code === 0) {
        ElMessage.success(`评分成功: ${userRate.value}`)
    }
}
// 页面加载就直接拉取评论
onMounted(() => {
    getCommentList()
    checkIsSeen()
    getUserRate()
})
// 按下x
const handleKeyUpX = (e) => {
    if (e.altKey && e.key === 'x') {    // 组合键
        drawer.value = !drawer.value
        // 获取违禁词
        getAllSensitiveWords()
    }
}
onMounted(async () => {
    // 打开漫游式导航
    if (!globalFlag.openCommentTourForMoviePage) {
        // 没有打开过
        open.value = true
        // 设置全局状态，已经打开过新手指引
        globalFlag.setOCTFM(true)
    }
    movieId.value = route.query.movieId
    const res = await getMovieInfoById(movieId.value)
    if (res.code === 0) {
        movieInfo.value = res.data
    }
    // 全局监听x键打开评论区
    window.addEventListener('keydown', handleKeyUpX)
    // dplayer播放器
    const options = {
        container: document.getElementById('dplayer'),
        video: {
            url: movieInfo.value.preview,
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
// 点击我要观看
const handleClickSelection = () => {
    let obj = {
        movieId: movieInfo.value.id,
        movieName: movieInfo.value.name,
        moviePic: movieInfo.value.pic,
        movieDescription: movieInfo.value.description
    }
    globalFlag.setmyMovieSelection(obj)
    ElNotification({
        title: '选择成功',
        message: '下一个电影订单将自动为您选择该影片',
        type: 'success',
    })
}

// 销毁键盘事件
onUnmounted(() => {
    window.removeEventListener('keydown', handleKeyUpX)
})
// 过滤敏感词的方法，敏感词替换成*号,参数1，原文，参数2，要替换成的字符，参数3，敏感词数组
const filterWords = (str, rep, blackList) => {
    let reg = new RegExp(blackList.join('|'), 'g')  // g表示全局匹配
    return str.replace(reg, function(match) {      // 字符串替换，第二个参数原本是要替换为的串，但是这里需要吧整个敏感词都替换成*,*的数量不确定，所以使用函数处理
        return rep.repeat(match.length)           // repeat表示重复次数
    })
}
// 点击回复评论,注意参数传递还没修改
const reply = (pid, target, targetName, targetAvatar) => {  // 接收对应参数item.userId, sub.id, sub.username, sub.avatar
    // 组装参数
    commentData.value.target = target
    commentData.value.targetName = targetName
    commentData.value.targetAvatar = targetAvatar
    commentData.value.pid = pid
    // 发送请求就是点击发表进行发送，这里只需要组装参数
}
// 发表评论（和回复是一样的）
const publishComment = async () => {
    // 判断是否含有违禁词
    let content = commentData.value.comment
    let realComment = filterWords(content, '*', sensitiveWords.value)
    if(commentData.value.comment !== realComment) {   // 原文与*处理后的不一致，以后者为准
        commentData.value.comment = realComment
    }
    const res = await publishCommentService(commentData.value)
    if (res.code === 0) {
        // 刷新列表
        getCommentList()
        // 清除输入框,和回复的人
        commentData.value.comment = ''
        commentData.value.target = ''
        commentData.value.targetName = ''
        commentData.value.targetAvatar = ''
        commentData.value.pid = ''
    }
}
// 取消回复
const handleClickCancelReply = () => {
    // 清除回复人的数据
    commentData.value.target = ''
    commentData.value.targetName = ''
    commentData.value.targetAvatar = ''
    commentData.value.pid = ''
}
</script>

<template>
    <div style="width: 100%; height: 100%; overflow: hidden; background-color: #fff; padding: 10px 15px;">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
            <div class="hiddenButton" ref="tourBtnRef"></div>
        </header>
        <el-divider></el-divider>
        <main class="main">
            <div class="firstRow">
                <div class="picBox">
                    <img :src="movieInfo.pic" alt="pic">
                </div>
                <div class="descriptionBox">
                    <div class="name"> <span style="font-size: 22px; font-weight: 500;">{{ movieInfo.name }}</span>
                    </div>
                    <div class="director">导演： <span style="font-size: 18px; font-weight: 400;">{{ movieInfo.director
                            }}</span></div>
                    <div class="actor">主演： <span style="font-size: 18px; font-weight: 400;">{{ movieInfo.actor }}</span>
                    </div>
                    <div class="type">类型： <span style="font-size: 17px; font-weight: 400;">{{ movieInfo.type }}</span>
                    </div>
                    <div class="releaseTime">上映时间： <span style="font-size: 18px; font-weight: 400;">{{
                        movieInfo.releaseTime }}</span></div>
                    <div class="region">所属地区： <span style="font-size: 18px; font-weight: 400;">{{ movieInfo.region
                            }}</span></div>
                    <div class="score">官方评分： <span style="font-size: 18px; font-weight: 400;">{{ movieInfo.score
                            }}</span></div>
                    <div class="star">观众评分： <span style="font-size: 18px; font-weight: 400;">{{ movieInfo.star || 0
                            }}</span></div>
                </div>
                <div>
                    <!-- 挂载dPlayer -->
                    <div id="dplayer" ref="dpalyerRef"></div>
                </div>
            </div>
            <div class="secondRow">
                <div class="secondRowLeft">
                    <p>电影简介:</p>
                    <span class="movieDescription">
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;{{ movieInfo.description }}
                    </span>
                </div>
                <div class="secondRowRight">
                    <div style="width: 300px; min-height: 30px;margin: 50px auto; transform: translate(100px, 20px);">
                        <p style="margin-left: 100px; padding-top: 10px;">
                            <el-button type="primary" :icon="Pointer" size="large"
                                @click="handleClickSelection">我要观看</el-button>
                        </p>
                        <p style="margin-top: 20px;">
                            <el-rate  ref="rateRef" v-model="userRate" @click="addUserRate" :disabled="!isSeen" allow-half show-score text-color="#ff9900" :max="10" size="large"
                                :colors="colors" score-template="{value} 分" />
                        </p>
                    </div>
                </div>
            </div>
        </main>

        <!-- 抽屉组件，放置评论数据 -->
        <el-drawer v-model="drawer" title="" :with-header="false" size="35%">
            <div style="height: 100%; border-radius: 7px;">
                <div class="commentBox">
                    <el-scrollbar height="100%">
                        <div style="padding-top: 5px; padding-left: 15px;" v-if="commentList.length > 0">
                            <!-- 评论区 -->
                            <!--渲染评论列表-->
                            <div class="commentsBox">
                                <!-- <div class="title">评论列表</div> -->
                                <ul>
                                    <li class="comment" v-for="item in commentList" :key="item.id">
                                        <!--这个main区域其实就放了一个根评论的内容，加上这个main是为了可以给main加上flex,而无需给上面的li加上flex,这样才可以让子评论区域至于根评论的下方-->
                                        <!--否则，给上面的li加上flex布局，又由于子评论需要使用li中的item数据，所以必须嵌套，这样父级li中的flex就会使得子评论只会包含在li中，而不会至于这个li的下方-->
                                        <main class="pattern">
                                            <div class="changeBig"
                                                style="width: 45px; height: 45px; background-color: #fff; border-radius: 50%; overflow: hidden;cursor: pointer;">
                                                <img :src="item.userAvatar || defaultAvatar"
                                                    @click="reply(item.id, item.userId, item.userName, item.userAvatar)"
                                                    alt="avatar" style="width: 100%;border-radius: inherit;">
                                            </div>
                                            <div class="rightPart">
                                                <div style="display: flex; justify-content: space-between;">
                                                    <div class="username">{{ item.userName }}</div>
                                                    <div
                                                        style="font-size: 13px; padding-right: 25px; color: rgba(1,1,1, .5);">
                                                        {{ item.createTime }}</div>
                                                </div>
                                                <div class="content">{{ item.comment }}</div>
                                            </div>
                                        </main>
                                        <!--子评论区域-->
                                        <section v-if="item.children.length > 0" class="subComment">
                                            <ul>
                                                <li v-for="subItem in item.children" :key="subItem.id"
                                                    style="padding-left: 30px; margin-top: 10px;">
                                                    <!-- <el-avatar class="avatar" :size="40"></el-avatar> -->
                                                    <div class="changeBig"
                                                        style="width: 45px; height: 45px; background-color: #fff; overflow: hidden; border-radius: 50%; cursor: pointer;">
                                                        <img :src="subItem.userAvatar || defaultAvatar"
                                                            @click="reply(item.id, subItem.userId, subItem.userName, subItem.userAvatar)"
                                                            alt="avatar" style="width: 100%; border-radius: inherit;">
                                                    </div>
                                                    <div class="rightPartSunComment" style="width: 100%;">
                                                        <div style="width: 100%;">
                                                            <!--这里特别注意，pid还是根评论的id,为target是子评论的username-->
                                                            <span
                                                                style="font-weight: 400; font-size: 14px; color: #518f7b;">{{ subItem.userName
                                                                }}</span> <span
                                                                style="font-size: 14px; color: rgba(1,1,1,.8);">
                                                                &nbsp;回复</span> <i
                                                                style="color: #518f7b; font-weight: 400;">&nbsp;@&nbsp;</i>
                                                            <span
                                                                style="font-weight: 400; font-size: 14px; color: #518f7b; font-style: italic;">{{ subItem.targetName
                                                                }}</span>
                                                            <span
                                                                style="float: right; color: rgba(1,1,1,.5);font-size: 13px;">{{ subItem.createTime
                                                                }}</span>
                                                        </div>
                                                        <div
                                                            style="padding-left: 10px; padding-top: 3px;font-size: 16px; color: rgb(33, 62, 62);">
                                                            {{ subItem.comment }}</div>
                                                    </div>
                                                </li>
                                            </ul>
                                        </section>
                                    </li>
                                </ul>
                            </div>
                        </div>
                        <el-empty description="来抢沙发吧" v-else></el-empty>
                    </el-scrollbar>
                </div>
                <div class="publish">
                    <p v-if="commentData.target !== ''" style="padding-left: 15px; color: #626aef; padding-top: 10px;">@&nbsp; <span>{{
                            commentData.targetName }}</span> <span
                            @click="handleClickCancelReply"
                            style="cursor: pointer; font-size: 14px; color: #626aef; float: right; padding-right: 20px; ">取消回复</span>
                    </p>
                    <p style="width: 600px; margin-left: 15px; padding-top: 5px; margin-top: 10px;">
                        <el-input v-model="commentData.comment" type="textarea" style="width: 100%;" :row="3"
                            placeholder="善语结善缘， 恶言伤人心..."></el-input>
                    </p>
                    <p style="width: 100%; padding-top: 20px; display: flex; justify-content: flex-end;">
                        <el-button type="primary" :icon="Promotion" style="margin-right: 30px;"
                            @click="publishComment">发表</el-button>
                    </p>
                </div>
            </div>
        </el-drawer>

        <!-- 漫游式导航 -->
        <el-tour v-model="open">
            <el-tour-step :target="tourBtnRef?.$el" title="操作向导">
                <img style="width: 240px" src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/mylogo02.png"
                    alt="tour.png" />
                <div>在本页面按下alt + x键可打开评论</div>
            </el-tour-step>
            <el-tour-step :target="rateRef?.$el" title="操作向导">
                <img style="width: 240px" src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/mylogo02.png"
                    alt="tour.png" />
                <div>在本平台观看过此电影后，可参与电影评分</div>
            </el-tour-step>
            <el-tour-step :target="dpalyerRef?.$el" title="操作向导">
                <img style="width: 240px" src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/logo/mylogo02.png"
                    alt="tour.png" />
                <div>这里可以观看电影的预告片，部分片源由于官方并未提供预告片，故无法加载</div>
            </el-tour-step>
        </el-tour>
    </div>
</template>

<style scoped>
/**评论区样式 */
/* 放大效果 */
.changeBig {
    transition: all .5s;
}

.changeBig:hover {
    transform: scale(1.1);
}

.subComment .rightPartSunComment {
    padding-left: 10px;
    padding-right: 20px;
    /* border: 1px solid black; */
}

.subComment li {
    list-style: none;
    display: flex;
    margin-top: 8px;
}

.subComment {
    border-radius: 0 0 8px 8px;
    font-weight: 400;
    font-size: 12px;
}


.comment .rightPart .content {
    padding-top: 3px;
    padding-right: 20px;
    padding-left: 10px;
    font-size: 16px;
    line-height: 20px;
    color: rgb(33, 62, 62);
}

.comment .rightPart .username {
    font-size: 14px;
    color: #518f7b;
}

.comment .rightPart {
    position: relative;
    padding-left: 15px;
    flex: 1;
    /* border: 1px solid red; */
}


.commentsBox .comment .pattern {
    /* border: 1px solid purple; */
    display: flex;
}

.commentsBox .comment {
    list-style: none;
    /* display: flex; */
    width: 100%;
    /* height: 70px; */
    background-color: rgba(171, 183, 241, .3);
    border-radius: 8px;
    margin-top: 10px;
    padding-left: 5px;
    padding-top: 5px;
    padding-bottom: 5px;
}

.commentsBox .title {
    font-size: 20px;
    font-weight: 700;
    text-align: left;
    border-bottom: 1px solid black;
}

.commentBox {
    height: 80%;
}

.publish {
    margin-top: 20px;
    height: 20%;
    border-top: 1px solid #ccc;
}

.hiddenButton {
    width: 50px;
    height: 30px;
    background-color: #2b2a2a;
    border-radius: 5px;
    margin: 2px auto;
    display: none;
}

.movieDescription {
    text-indent: 2em;
    font-size: 17px;
    color: #2b2a2a;
}

.secondRowRight {
    width: 50%;
}

.secondRowLeft {
    width: 50%;
    padding: 10px 30px;
    min-height: 30px;
    font-size: 18px;
    line-height: 30px;
}

.secondRow {
    width: 100%;
    min-height: 30px;
    display: flex;
    justify-content: space-between;
}

.star,
.score,
.region,
.releaseTime,
.type,
.actor,
.director {
    width: 100%;
    height: 50px;
    line-height: 50px;
    font-size: 18px;
    font-weight: 500;
    color: #313030;
    white-space: no-wrap;
    overflow: hidden;
}

.name {
    width: 100%;
    height: 80px;
    padding-top: 30px;
    font-size: 18px;
    font-weight: 500;
    color: #313030;
    line-height: 40px;
}

.descriptionBox {
    width: 700px;
    height: 100%;
}

.picBox {
    width: 350px;
    height: 100%;
    overflow: hidden;
}

.picBox img {
    width: 100%;
    height: 100%;
}

.firstRow {
    width: 100%;
    height: 480px;
    padding: 20px 30px;
    display: flex;
    justify-content: space-between;
}

#dplayer {
    transform: translate(0px, 35px);
    width: 580px;
    height: 360px;
}

:deep(.dplayer-logo) {
    pointer-events: none;
    position: absolute;
    left: 434px;
    top: 11px;
    max-width: 50px;
    max-height: 50px;
}

.main {
    width: 100%;
    height: 100%;
}

* {
    user-select: none;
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
</style>