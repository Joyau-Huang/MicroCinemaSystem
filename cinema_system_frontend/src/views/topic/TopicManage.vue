<script setup>
import { ref, onMounted } from 'vue'
import { Back } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router';
import { getTopicListByConditionService } from '@/api/topic.js'
import DisplayContainer from './components/DisplayContainer.vue';
const router = useRouter()
const searchParams = ref('')
const topicList = ref([])
const getTopicList = async () => {
    // 默认按照评论数量降序排列，参数只需要传递排序方式和搜索条件，用户id等根据token获取
    const res = await getTopicListByConditionService({
        condition: searchParams.value
    })
    if(res.code === 0) {
        topicList.value = res.data
    }
}
const onSearch = () => {
    getTopicList()
}
onMounted(() => {
    getTopicList()
})
// 子组件通知刷新整个话题列表
const handleRefresh = () => {
    console.log('收到子组件刷新通知');
    getTopicList()
}
</script>


<template>
<div>
    <header>
    <el-button text :icon="Back" size="large" @click="router.back()" >返回</el-button>
    </header>
    <main style="margin-top: 20px; padding: 0px 30px;">
        <el-scrollbar height="770">
             <!-- 搜索框 -->
             <div class="input-container">
                    <input type="text" v-model="searchParams" placeholder="请输入帖子标题或作者昵称进行查询">
                    <button class="searchBtn" @click="onSearch">查询</button>
                </div>
                <!-- 话题展示区域 -->
                <section style="height: 1000px; margin-top: 30px;">
                    <!-- 这个组件，需要使用keepAlieve包裹 -->
                    <DisplayContainer @refresh="handleRefresh" class="list-item" v-for="item in topicList" :key="item.id"  :info="item"  v-if="topicList.length > 0"></DisplayContainer>
                    <el-empty description="暂无话题" v-else></el-empty>
                </section>
        </el-scrollbar>
    </main>
</div>
</template>


<style scoped>
header {
    height: 50px;
    padding: 5px 15px;
}
/**话题项 */
.list-item {
    float: left;
    margin-right: 50px;
    margin-left: 10px;
    margin-top: 10px;
    margin-bottom: 45px;
}
/**搜索框 */
.input-container {
    height: 45px;
    margin: 0 auto;
    margin-top: 10px;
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
</style>