<script setup>
import { ref, onMounted } from 'vue'
import testImg from '@/img/loginImg/img2.png'
import testPosterImg from '@/img/让子弹飞.jpg'
import psdImg from '@/img/横屏海报.png'
import request from '@/utils/request.js'
import Announcement from './components/Announcement.vue'
const lbtList = ref([])
const getLbt = async() => {
    const res = await request.get('/user/home/lbt')
    if(res.code === 0) {
        lbtList.value = res.data
    }
}
// 获取所有系统公告
const notices = ref([])
const getNotices = async() => {
    const res = await request.get('/user/home/notices')
    if(res.code === 0) {
        notices.value = res.data
    }
}
const intro = `
    <p>1、电影选择</p><p>如图所示：</p><p><img src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/80f5afff-dfe0-40b4-8158-7a0d31af8bd0.png" alt="" data-href="" style=""/></p><p>在电影资源页面选择一部您想要观看的影片，进入详情页面，点击我要观看，该电影将被自动添加到片单，下次预定包厢时，该电影会自动加入到订单信息中，如下图：</p><p><img src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/f986041c-329c-4288-b8be-0a40b4e2dc0b.png" alt="" data-href="" style=""/></p><p>2、包厢选择</p><p>包厢选择是该网站的核心业务，您可以在搜索框中按条件检索，你想要预定的影厅的位置，当然，我们提供了定位功能，您可以点击侧边栏的location按钮，之后会弹出地图选项，你可以随意选择中国境内的位置，选择完成后，点击影厅选择页面中右上角的按钮，如图所示：</p><p><img src="https://joyau-bysj-csb.oss-cn-beijing.aliyuncs.com/emailPic/61a130a6-8253-43bb-bfd2-ab23fd1b6d58.png" alt="" data-href="" style=""/></p><p>系统会为您自动推荐距离您较近的影厅，当然，目前梦影空间正逐步进行扩张，某些地区暂未开设影厅，敬请谅解</p><p>3、会员购买</p><p>本站会员可以用于福利减免等，具体规则键会员页面</p><p>4、支付下单</p><p>本店共提供了三种可购买的物品，为了防止用户在多个页面间频繁跳转，下单后，系统不会自动跳转到结账页面，当用户选择好所有需要购买的物品后，可前往我的订单页面，进行结账，您的所有支付记录会保存于此，需要注意的是，本店为了防止用户频繁下单而不进行结账，导致出现大量无效订单，系统设置了下单后15min后自动删除订单的功能，当然，对于需要审核的包厢订单，会在审核通过后开始计时</p><p>5、申诉</p><p>若您对于本店服务有任何的不满意，可进行申诉，我们将尽快为您解决问题</p><p>6、联系方式</p><p>3543523306@qq.com</p><p>您在本店遇到困难，无法解决，欢迎致电，对此造成的不便，敬请谅解</p>
`
onMounted(() =>{
    getLbt()
    getNotices()
})
</script>
<template>
    <div style="width: 100%; height: 100%; background-color: #fff;">
        <el-scrollbar height="800">
            <el-card style="width: 100%;">
                <!-- 轮播图组件 -->
                <section class="carouselContainer">
                    <el-carousel indicator-position="outside" height="550px">
                        <el-carousel-item v-for="item in lbtList" :key="item.id" style="height: 550px;">
                            <!-- <h3 text="2xl" justify="center">{{ item }}</h3> -->
                             <img :src="item.url" alt="testImg" style="width: 100%; height: 100%;">
                        </el-carousel-item>
                    </el-carousel>
                </section>
            </el-card>
           <!-- 公告 -->
                <Announcement :announcements="notices"></Announcement>
            <!-- 使用教程 -->
             <div style="margin-top: 30px; width: 100%;">
                <p style="font-size: 17px; color: #555; padding-left: 20px;">使用教程</p>
                <div v-html="intro" style="padding: 20px 20px; font-size: 17px; line-height: 40px;"></div>
             </div>
        </el-scrollbar>
    </div>
</template>
<style scoped>
* {
    user-select: none;
}
/**轮播图官方样式 */
.el-carousel__item h3 {
  display: flex;
  /* color: #475669; */
  color: transparent;
  opacity: 0.75;
  line-height: 300px;
  margin: 0;
}

.el-carousel__item:nth-child(2n) {
  /* background-color: #99a9bf; */
  background-color: transparent;
}

.el-carousel__item:nth-child(2n + 1) {
  /* background-color: #d3dce6; */
  background-color: transparent;
}
/**轮播图自定义样式 */
.carouselContainer {
    width: 85%; 
    height: 600px; 
    margin-left: 50%; 
    transform: translateX(-50%); 
    margin-top: 10px; 
    margin-bottom: 30px; 
    /* border: 1px solid red; */
}
</style>