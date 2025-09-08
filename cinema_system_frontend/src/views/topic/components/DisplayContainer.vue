<script setup>
import { ref, computed, onMounted, defineEmits } from 'vue';
import { deleteTopicService } from '@/api/topic.js'
import { Delete } from '@element-plus/icons-vue'
const emit = defineEmits(['refresh'])
const props = defineProps({
    info: {
        type: Object,
        default: () => ({
            id: '',
            pic: '',
            title: '',
            avatar: '',
            nickname: '',
            publishTime: '',
            love: 0,
            pageView: 0,
            heat: 0,
            position: {
                width: 0,
                height: 0,
                offsetX: 0,
                offsetY: 0
            }
        })
    }
});

// 绑定的动态样式
const computedStyle = computed(() => {
    // console.log('触发修改');

    // 检查 info 和 info.position 是否存在,不存在需要给定默认值，否则会报错
    if (!props.info || !props.info.position) {
        return {
            width: '100%',
            height: '100%',
            transform: 'translate(0px, 0px)'
        };
    }
    // console.log('position配置存在');  
    let widthValue = props.info.position.width;
    let heightValue = props.info.position.height;
    let offsetXValue = props.info.position.offsetX;
    let offsetYValue = props.info.position.offsetY;
    if (widthValue === 0) {
        widthValue = '100%';
    }
    if (heightValue === 0) {
        heightValue = '100%';
    }
    offsetXValue = `${offsetXValue}px`
    offsetYValue = `${offsetYValue}px`
    return {
        width: typeof widthValue === 'number' ? `${widthValue}px` : widthValue,
        height: typeof heightValue === 'number' ? `${heightValue}px` : heightValue,
        transform: `translate(${offsetXValue}, ${offsetYValue})`
    }
})

const underlineWidth = ref(0);

const handleMouseEnter = () => {
    underlineWidth.value = 100;
};

const handleMouseLeave = () => {
    underlineWidth.value = 0;
};
// 删除
const handleDelete = () => {
    ElMessageBox.confirm(
        '你确定要删除这个话题吗?',
        '提示',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(async() => {
        // 子组件，id值由父组件传入
        // ElMessage.success(`文章id, ${props.info.id}`)
        if(props.info.id) {
            const res = await deleteTopicService(props.info.id)
            if(res.code === 0) {
                ElMessage.success('删除成功')
                // 通知父组件刷新一次数据
                emit('refresh')
            }
        }
    }).catch(() => {})
}

</script>

<template>
    <div class="custom-component" @mouseenter="handleMouseEnter" @mouseleave="handleMouseLeave">
       <div>
         <!-- 图片区域 -->
         <div class="image-area" @click="showDetail">
            <img :src="info.pic" alt="展示图片" :style="computedStyle">
        </div>
        <div class="title-area">
            <span class="title">
                {{ info.title }}
                <span class="underline" :style="{ width: underlineWidth + '%' }"></span>
            </span>
        </div>
        <!-- 信息展示区域 -->
        <div class="info-area">
            <div class="left-info">
                <img class="avatar" :src="info.avatar" alt="头像">
                <span class="nickname">{{ info.nickname }}</span>
            </div>
            <div class="interaction-info">
                <span class="interaction-item">
                    <i class="icon icon-like fa-solid fa-thumbs-up"></i> {{ info.love || 0 }}
                </span>
                <span class="interaction-item">
                    <i class="icon icon-view fa-solid fa-eye"></i> {{ info.pageView || 0 }}
                </span>
                <span class="interaction-item">
                    <i class="icon icon-comment fa-solid fa-fire"></i> {{ info.heat || 0 }}
                </span>
            </div>
            <span v-if="info.publishTime" class="time">{{ info.publishTime }}</span>
        </div>
       </div>
        <!-- 遮罩层 -->
        <div class="mask">
            <div class="iconBox" >
                <el-icon id="deleteIcon" color="white" size="30" @click="handleDelete"><Delete /></el-icon>
            </div>
        </div>
    </div>
</template>



<style scoped>
.iconColor {
    color: orange;
}
.custom-component {
    position: relative;
    width: 740px;
    height: 400px;
    background-color: white;
    border-radius: 10px;
    padding: 20px;
    box-sizing: border-box;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.mask {
    display: none;
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    border-radius: inherit;
    background-color: rgba(14, 14, 14, 0.8);
    cursor: pointer;
}
 
.mask .iconBox {
    /* background-color: #fff; */
    width: 50px;
    height: 50px;
    margin: 0 auto;
    margin-top: 175px;
    border-radius: 30px;
}
.custom-component:hover .mask {
    display: block;
}

.image-area {
    height: 220px;
    overflow: hidden;
    border-radius: 8px;
    margin-bottom: 20px;
    cursor: pointer;
}

.image-area img {
    width: 100%;
    height: 100%;
    object-fit: cover;
}

.title-area {
    height: 60px;
    margin-bottom: 20px;
}

.title {
    display: -webkit-box;
    -webkit-box-orient: vertical;
    /* -webkit-line-clamp: 2; */
    overflow: hidden;
    text-overflow: ellipsis;
    font-size: 20px;
    font-weight: normal;
    font-family: 'Comic Sans MS', cursive, sans-serif;
    position: relative;
    display: inline-block;
    line-height: 1.3;
}

.underline {
    position: absolute;
    bottom: 0;
    left: 0;
    height: 2px;
    background-color: #007bff;
    transition: width 0.3s ease;
    width: 0;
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
    width: 40px;
    height: 40px;
    border-radius: 50%;
    margin-right: 10px;
}

.interaction-info {
    display: flex;
    gap: 30px;
    /* 加大数据之间的间隔 */
}

.interaction-item {
    display: flex;
    align-items: center;
    color: #333;
}

.icon {
    display: inline-block;
    width: 16px;
    height: 16px;
    margin-right: 5px;
    background-size: cover;
    color: gray;
    /* 设置图标颜色为灰色 */
    background-image: none;
    /* 移除原有的背景图片 */
}

.icon-like {
    color: pink;
    /* 设置点赞图标颜色为粉色 */
}

.icon-comment {
    color: orange;
    /* 设置评论图标颜色为橙色 */
}
</style>