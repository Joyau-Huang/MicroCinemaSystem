<script setup>
import { Back, Delete } from '@element-plus/icons-vue'
import { ref, onMounted } from 'vue'
import { useUserStore, useUserMessageStore } from '@/stores';
import { getMessageService, getMessageByMsgIdService, loginDeleteEmailByIdService } from '@/api/message.js'
import { useRouter } from 'vue-router'
const messageStore = useUserMessageStore()
const router = useRouter()
const dialogVisible = ref(false) // 弹窗控制
const userStore = useUserStore()
const isManage = ref(false)  // 记录当前是否处于管理状态
const refreshLoading = ref(false) // 刷新按钮
// 点击管理或退出管理按钮
const handleClickManage = () => {
    isManage.value = !isManage.value
}

const getMyMessage = async () => {
    const res = await getMessageService(userStore.userInfo.id)
    if (res.code === 0) {
        myMessages.value = res.data
        // 将数据同步到pinia
        messageStore.setMessageList(res.data)
        setTimeout(function() {
            messageStore.updateCount()  // 1s后在刷新长度，确保新消息被更新到pinia后再计算
        }, 1000)
    }
}

const myMessages = ref([])
onMounted(() => {
    myMessages.value = messageStore.messageList
})

// 点击某一条消息
const currentMessage = ref({})
const handleClickMessage = async (messageId) => {
    dialogVisible.value = true
    const res = await getMessageByMsgIdService(messageId)
    if(res.code === 0) {
        currentMessage.value = res.data
    }
}
// 点击删除按钮
const handleClickDelete = async(msgId) => {
    const res = await loginDeleteEmailByIdService(msgId)
    if(res.code === 0) {
        ElMessage.success('删除成功')
        // 刷新列表
        getMyMessage()
    }
}
// 点击刷新
const handleClickRefresh = () => {
    refreshLoading.value = true
    setTimeout(function() {
        getMyMessage()
        refreshLoading.value = false
        ElMessage.success('消息同步成功')
    }, 2000)
}
</script>

<template>
    <div style="width: 100%;height: 100%; background-color: #fff;">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
               <div style="float: right;">
                <el-button type="success" size="large" style="margin-right: 20px;" :loading="refreshLoading" @click="handleClickRefresh">刷新</el-button>
            <el-button v-if="!isManage" type="danger" size="large"
                @click="handleClickManage">管理</el-button>
            <el-button v-else type="primary" size="large"
                @click="handleClickManage">退出管理</el-button>
               </div>
        </header>
        <el-divider></el-divider>
        <main>
            <div class="container">
                <el-empty description="暂无消息..." v-if="messageStore.count === 0"></el-empty>
                <section style="width: 100%; height: 100%;" v-else>
                    <div v-for="item in messageStore.messageList" :key="item.id" class="row">
                        <div class="messageBox" @click="handleClickMessage(item.id)">
                            <p style="padding-left: 15px; padding-top: 5px;">{{ item.createTime }}</p>
                            <p style="padding-left: 15px; padding-top: 20px; font-size: 18px;">{{ item.title }}</p>
                        </div>
                        <div class="deleteContainer" v-if="isManage">
                            <div class="delete">
                                <el-button type="danger" size="large" circle :icon="Delete" @click="handleClickDelete(item.id)"></el-button>
                            </div>
                        </div>
                    </div>
                </section>
            </div>

            <!--消息弹窗-->
            <el-dialog v-model="dialogVisible" title="" width="1500" draggable>
                <div style="width: 100%; margin-bottom: 30px;">
                    <p style="font-size: 16px; text-align: right; padding-right: 50px; font-style: italic;">{{ currentMessage.createTime }}</p>
                    <p style="font-size: 18px; color: black; margin-bottom: 20px;">{{ currentMessage.title }}</p>
                    <div class="emailContentBox">
                        <p v-html="currentMessage.content"></p>
                    </div>
                </div>
            </el-dialog>
        </main>
    </div>
</template>

<style scoped>
.emailContentBox {
    width: 100%;
    border-radius: 5px; 
    padding: 15px 30px;
    background-color: rgba(181, 226, 247, 0.3);
}

.delete {
    width: 100%;
    height: 100%;
    transform: translateY(30px);
}

.row {
    display: flex;
    justify-content: flex-start;
    margin-bottom: 20px;
}

.messageBox {
    width: 70%;
    min-height: 100px;
    border-radius: 5px;
    background-color: rgb(146, 198, 194, .5);
    margin-right: 50px;
    transition: all .5s;
}

.messageBox:hover {
    cursor: pointer;
    box-shadow: rgba(100, 100, 111, 0.2) 0px 7px 29px 0px;
}

.container {
    width: 100%;
    padding-left: 30px;
    padding-right: 30px;
    padding-bottom: 30px;
    /* background-color: rgba(193, 246, 248, 0.1); */
}

.header {
    padding: 15px 15px;
    padding-bottom: 0px;
    padding-right: 50px;
    height: 50px;
}
</style>