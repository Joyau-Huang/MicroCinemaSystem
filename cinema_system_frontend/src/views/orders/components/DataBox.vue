<script setup>
import { ref, watch, onMounted } from 'vue'
// vueUse
import { useTransition } from '@vueuse/core'
// 由于之前发生了错误，这里更换一种传值方式，不再使用父子间传递,而是直接使用pinia进行数据中转
// 接收父组件传递来的数据
const props = defineProps({
    myConfig: Object
})
// const props = defineProps(['myConfig'])

// 数值动画
// const countStartNumber = ref(0)
// duration: 动画时间3秒
// const countTempValue = useTransition(countStartNumber, { duration: 3000 })
// countStartNumber.value = props.myConfig.count


// 监听数据变化
// onMounted(() => {
//     watch(props.myConfig , () => {
//         countTempValue = useTransition(countStartNumber, { duration: 3000 })
//         countStartNumber.value = props.myConfig.count
//     })
// })
// 增长率动画
// const rateStartNumber = ref(-99.9)
// const rateTempValue = useTransition(rateStartNumber, { duration: 1500 })
// rateStartNumber.value = props.myConfig.incrementRate
</script>

<template>
    <div class="father">
        <header>
            <div class="headerIcon">
                <div class="iconBox">
                    <slot name="header_icon"></slot>
                </div>
            </div>
            <div class="headerTitle">{{ myConfig.headerTitle }}</div>
        </header>
        <section>
            <!-- 直接放一个统计组件 -->
            <div class="statistic-card">
                <el-statistic :value="myConfig.count">
                </el-statistic>
                <!-- <div class="statistic-footer">
                    <div class="footer-item">
                        <span>{{ myConfig.description }}</span>
                        <span class="green" v-if="myConfig.incrementRate > 0">
                            {{ myConfig.incrementRate }}%
                            <el-icon> <CaretTop /> </el-icon>
                        </span>
                        <span class="red" v-else>
                            {{ myConfig.incrementRate }}%
                            <el-icon><CaretBottom /></el-icon>
                        </span>
                    </div>
                </div> -->
            </div>
        </section>
    </div>
</template>

<style scoped>
/**修改统计组件默认样式 */
/**统计组件样式 */
/**两种颜色 */
.green {
  color: var(--el-color-success);
}
.red {
  color: var(--el-color-error);
}

.el-statistic {
  --el-statistic-content-font-size: 36px;
}

.statistic-card {
  height: 100%;
  padding: 20px;
  border-radius: 4px;
  background-color: var(--el-bg-color-overlay);
}

:deep(.statistic-card .el-statistic .el-statistic__content) {
    /* text-align: center; */
    padding-left: 20px;
}

.statistic-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  font-size: 16px;
  color: var(--el-text-color-regular);
  margin-top: 26px;
  padding-left: 20px;
}

.statistic-footer .footer-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.statistic-footer .footer-item span:last-child {
  display: inline-flex;
  align-items: center;
  margin-left: 14px;
}

.father {
    width: 100%;
    height: 100%;
    /* border-radius: inherit; */
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    border: 1px solid #adacac;
    /* box-shadow: rgba(149, 157, 165, 0.2) 0px 8px 24px; */
    cursor: pointer;
    transition: all .5s;
}
.father:hover {
    box-shadow: rgba(0, 0, 0, 0.07) 0px 1px 1px, rgba(0, 0, 0, 0.07) 0px 2px 2px, rgba(0, 0, 0, 0.07) 0px 4px 4px, rgba(0, 0, 0, 0.07) 0px 8px 8px, rgba(0, 0, 0, 0.07) 0px 16px 16px;
}

.father header,
.father section {
    border-radius: inherit;
    /* border: 1px solid skyblue; */
}

.father header {
    flex: 1;
    display: flex;
    justify-content: flex-start;
    background-color: #fff;
}
.father section {
    flex: 2;
}

.father header .headerIcon {
    flex: 3;
    /* background-color: red; */
    position: relative;
}

.father header .headerIcon .iconBox {
    width: 47px;
    height: 47px;
    /* background-color: #8989be; */
    border-radius: 50%;
    position: absolute;
    top: 16px;
    right: 13px;
    overflow: hidden;
}


.father header .headerTitle {
    flex: 4;
    /* background-color: peru; */
    text-align: left;
    line-height: 80px;
    padding-left: 5px;
    color: #323131;
    font-size: 16px;
}
</style>