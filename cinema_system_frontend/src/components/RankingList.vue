<script setup>
import { ref } from 'vue'
import avatarUrl from '@/img/miao01.jpg'
import { defineProps } from 'vue'
const props = defineProps({
    data: {
        type: Object
    }
}) 
</script>

<template>
    <div class="componentFather">
        <div class="ranking-container">
            <!-- <h2 class="ranking-title">用户下单排行</h2> -->
            <ul class="ranking-list">
                <!-- 排行榜列表项，每一个li代表一条数据 -->
                <li v-for="item in data" :key="item.rank">
                    <span class="ranking-position top-three" v-if="item.rank <= 3">{{ item.rank }}</span>
                    <span class="ranking-position" v-else>{{ item.rank }}</span>
                    <div class="avatar"><img :src="item.avatar" alt="avatar" /></div>
                   <div style="width: 170px; height: 100%;">
                    <span class="ranking-name">{{ item.nickname }}</span>
                   </div>
                    <span class="ranking-value">{{ item.number }}</span>
                </li>
            </ul>
        </div>
    </div>
</template>

<style scoped>
.componentFather {
    font-family: Arial, sans-serif;
    /* background-color: #f4f4f4; */
    background-color: #fff;
    margin: 0;
    padding: 20px;
}

.ranking-container {
    background-color: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    max-width: 400px;
    margin: auto;
}

.ranking-title {
    text-align: center;
    font-size: 24px;
    color: #333;
}

.ranking-list {
    list-style: none;
    padding: 0;
}

.ranking-list li {
    border-bottom: 1px solid #eee;
    padding: 10px 0;
    display: flex;
    justify-content: space-between;
    align-items: center;
    /* animation: liEnter 1s ease-in 0; */
}

.ranking-list li:last-child {
    border-bottom: none;
}

.ranking-position {
    color: #666;
    font-size: 22px;
    font-weight: bold;
}

.ranking-name {
    font-size: 18px;
    color: #333;
}

.ranking-value {
    font-size: 16px;
    color: #555;
}

/**前三名样式增强 */
.avatar {
    width: 50px;
    height: 50px;
    border-radius: 50%;
    overflow: hidden;
    margin-right: 10px;
}
.avatar img {
    width: 100%;
    height: 100%;
    border-radius: inherit;
}

.top-three {
    color: #ff6700;
    /* 鲜艳的颜色 */
}
/**给li的进入做一个动画,这个动画失败了 */
@keyframes liEnter {
    0% {
        transform: translateX(-200px);
    }
    100% {
        transform: translateX(0);
    }
}
</style>