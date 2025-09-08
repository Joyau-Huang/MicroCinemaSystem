<script setup>
import { ref, computed } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { isExistService } from '@/api/topic.js'
const router = useRouter()
// const width = ref(100)
// const height = ref(100)
// const offsetX = ref(100)
// const offsetY = ref(30)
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
// 点击图片盒子查看详情
const showDetail = async () => {
  // 需要先判断一下该帖子当前存不存在
  let topicId = props.info.id
  const res = await isExistService(topicId)
  if (res.code === 0) {
    let number = res.data
    if (number == 0) {
      ElMessage.warning('该帖子已被作者删除，请刷新后重试')
      return;
    } else {
      router.push({
        path: '/topic/detail',
        query: {
          topicId: topicId
        }
      })
    }
  }
}
</script>

<template>
  <div class="custom-component" @mouseenter="handleMouseEnter" @mouseleave="handleMouseLeave">
    <!-- 图片区域 -->
    <div class="image-area" @click="showDetail">
      <!-- <img :src="info.pic" alt="展示图片" :style="{ width: width + 'px', height: height + 'px', transform: `translate(${offsetX}px, ${offsetY}px)` }"> -->
      <!--由于动态样式属性太多，不好单独控制，这里直接绑定一个计算后的动态样式-->
      <img :src="info.pic" alt="展示图片" :style="computedStyle">
    </div>
    <!-- 标题区域 -->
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
</template>



<style scoped>
.custom-component {
  position: relative;
  /* width: 800px; */
  width: 740px;
  height: 400px;
  background-color: white;
  border-radius: 10px;
  padding: 20px;
  box-sizing: border-box;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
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