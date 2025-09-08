<script setup>
import MyLogo from '@/components/MyLogo.vue';
import { ref, onMounted, watch, onUnmounted, provide } from 'vue'
import { connectToSse, disconnectFromSse } from '@/service/sseService.js';  // SSE通知
import { BMap, BLocation, BCityList } from 'vue3-baidu-map-gl'  // vue3百度地图
import { getMessageService } from '@/api/message.js'
import { sendEmailService } from '@/api/email';
import { getAddressByLatLng } from '@/api/commonService.js'
import avatar from '@/img/miao01.jpg'
import { Search, Bell } from '@element-plus/icons-vue'
import { RouterView, RouterLink, useRouter, useRoute } from 'vue-router';
// import { useTokenStore, useUserStore } from '@/stores';
import { useGlobalFlag, useShoppingcartStore, useTokenStore, useUserMessageStore, useUserStore } from '@/stores';
const messageStore = useUserMessageStore()
const globalFlag = useGlobalFlag()
const userStore = useUserStore()
const shoppingcartStore = useShoppingcartStore()
const tokenStore = useTokenStore()
import avatarUrl from '@/img/miao01.jpg'
import defaultAvatar from '@/img/vueAvatar.png'
import defaultPoster from '@/img/empty.png'  // 默认海报
const router = useRouter()
const route = useRoute()
const dialogVisible = ref(false)  // 弹窗
const dialogTitle = ref('')   // 弹窗的标题
const dialogLink = ref('')  // 弹窗内容控制
// 百度地图配置
const mapRef = ref(null)  // 地图实例
const type = ref('BMAP_NORMAL_MAP')
const mapSetting = ref({
    enableDragging: true,  // 拖拽
    enableInertialDragging: true,  // 惯性拖拽
    enableScrollWheelZoom: true,  // 鼠标缩放
    enableContinuousZoom: true,
    enableResizeOnCenter: true,
    enableDoubleClickZoom: false,
    enableKeyboard: true,    // 键盘操作
    enablePinchToZoom: true,
    enableAutoResize: true,
    enableTraffic: false   // 显示交通路况
})
const searchWord = ref('') // 绑定顶栏搜索的关键词
provide('globalMovieSearchWord', searchWord)   // 透传数据，provide只能定义在setup中
// 获取位置信息
import { useGeolocation } from '@vueuse/core'
const { coords, locatedAt, error, resume, pause } = useGeolocation()
onMounted(async () => {
    console.log('route', route.path);
    let lng = coords.value.longitude
    let lat = coords.value.latitude
    // 发送请求，地理逆编码，获取位置信息
    // 浏览器获取可能会失败，那么这里会弹出一个服务异常，这里不需要管
    // const res = await getAddressByLatLng(lng, lat)   
    let address
    // if (res.code === 0) {
    //     address = res.data
    // }
    // 将经度和纬度设置到全局变量
    globalFlag.setMyLocalation({
        longitude: lng,
        latitude: lat,
        address: address
    })
    // 刷新一次消息盒子的数据
})

// 封装进行系统级通知的函数
import notificationIcon from '@/img/logo/notificationLogo001.png'
const systemNotification = (title, body) => {
    Notification.requestPermission().then(prem => {
        if(prem === 'granted') {
            new Notification(title, {
                body: body,
                icon: notificationIcon
            })
        }
    })
}

// 定义方法，处理监听到sse发送通知之后处理的操作
const handleSseMessage = (event) => {
    let message = event.detail   // 注意使用detail进行接收，而不是data
    if(message == null || message == undefined) {
        console.log('SSE,消息为空,不进行通知'); 
        return;
    }
    // 判断是通过还是拒接，拒接的消息中，含有‘拒接’这两个字，而通过的没有
    if (message.includes('拒接')) {
        // 是拒接,网页通知
        ElNotification({
            title: '通知消息',
            message: `${message}`,
            type: 'error',
            position: 'top-left',
            duration: 0
        })
        // 系统级通知
        systemNotification('fantasy Space', message)
    } else {
        // 是通过
        ElNotification({
            title: '通知消息',
            message: `${message}`,
            type: 'success',
            position: 'top-left',
            duration: 0
        })
        // 系统级别通知
        systemNotification('fantasy Space', message)
    }
}
// 只有登录了才能进入到layout,所以在layout中对sse进行订阅操作
onMounted(() => {
    // 页面加载，直接建立连接
    connectToSse(userStore.userInfo.id)
    // 连接建立后，监听自定义事件，并做出对应的处理
    window.addEventListener('sse-message-received', handleSseMessage)
})

// layout页面被销毁时，断开sse连接
onUnmounted(() => {
    disconnectFromSse()
})
// 点击获取位置按钮
const handleClickLocation = () => {
    dialogVisible.value = true
    dialogLink.value = 'location'
    dialogTitle.value = '我的位置'
}

// 点击地图
const handleClickMap = async (e) => {
    let lng = e.latlng.lng
    let lat = e.latlng.lat
    let address
    // 获取地理位置
    const res = await getAddressByLatLng(lng, lat)
    if (res.code === 0) {
        address = res.data
    }
    globalFlag.setMyLocalation({
        longitude: lng,
        latitude: lat,
        address: address
    })
}
// 点击显示片单
const handleClickMyMovie = () => {
    dialogVisible.value = true
    dialogLink.value = 'myMovie'
    dialogTitle.value = '我的片单'
}
// 消息短轮询,每30s更新一次消息
const myMessages = ref([])
const getMyMessage = async () => {
    const res = await getMessageService(userStore.userInfo.id)
    if (res.code === 0) {
        myMessages.value = res.data
        messageStore.setMessageList(myMessages.value)  // 通过pinia进行传递
        messageStore.updateCount()
    }
}
// 短轮询定时器
var messageInterval
onMounted(() => {
    messageInterval = setInterval(function () {
        getMyMessage()
        // console.log('获取消息 -> 轮询一次');
    }, 30000)
})
// 页面销毁后，将轮询定时器也进行销毁
onUnmounted(() => {
    clearInterval(messageInterval)
})
// 光标聚焦到搜索框，跳转到电影页面
const pushToMoviePage = () => {
    router.push('/movie')
}
// 搜索电影资源
const handleSearch = () => {
    // 将参数传递到电影资源页面(直接传递响应式的数据，而无需解包)，逻辑在那边处理
    console.log('搜索框按下回车');
}

// 退出登录
const logout = () => {
    // 清除token,删除pinia数据，跳转到登录页
    shoppingcartStore.setShoppingcart([])  // 清空购物车
    tokenStore.removeToken()
    globalFlag.resetOCTFM() // 重置新手导引
    globalFlag.setMyLocalation({    // 重置默认地址
        longitude: '116.404',
        latitude: ' 39.915',
        // address: '北京市东城区锡拉胡同6号'
        address: ''
    })
    globalFlag.removeMyMovieSelection()  // 清空我的片单
    messageStore.setMessageList([])  // 清空消息列表
    messageStore.updateCount()
    userStore.removeAll()  // 清除所有用户信息
    // 为了防止前面的数据没有清理干净，手动删除LocalStorage中的数据,由于pinia会自动装配，所以，清楚之后，localStorage中实际该键还是存在的，只是值没有了
    localStorage.removeItem('globalFlag')
    localStorage.removeItem('user-shoppingcart')
    localStorage.removeItem('user-token')
    localStorage.removeItem('user-messageBox')
    localStorage.removeItem('user-userStore')
    localStorage.removeItem('fantasy-topic')
    // 跳转到登录页
    router.push('/login')
}

// 侧边栏样式控制
// 用于跟踪当前鼠标悬停的导航项索引
const hoverIndex = ref(-1);

// 鼠标移入时触发
const hoverItem = (index) => {
    hoverIndex.value = index;
};

// 鼠标移出时重置
const resetHover = () => {
    hoverIndex.value = -1;
};
</script>

<template>
    <div class="box">
        <!-- 导航栏三个点加相册里的图片 -->
        <div class="navigation">
            <div class="logoBox">
                <div class="logo">
                    <div class="logoCircle"></div>
                </div>
                <p class="logoContent">Fantasy space</p>
            </div>

            <!-- 新的导航栏 from deepseek -->
            <div class="asideNavContainer">
                <!-- 父元素，假设宽高由外部给定 -->
                <div class="parent-container">
                    <!-- 侧边导航栏 -->
                    <div class="sidebar">
                        <!-- 影片信息 -->
                        <div class="nav-item" @mouseenter="hoverItem(0)" @mouseleave="resetHover"
                            @click="handleClickMyMovie">
                            <i class="fas fa-film" :class="{ 'hovered': hoverIndex === 0 }"></i>
                        </div>
                        <!-- 地理位置 -->
                        <div class="nav-item" @mouseenter="hoverItem(1)" @mouseleave="resetHover"
                            @click="handleClickLocation">
                            <i class="fas fa-map-marker-alt" :class="{ 'hovered': hoverIndex === 1 }"></i>
                        </div>
                        <!-- 退出登录 -->
                        <div class="nav-item" @mouseenter="hoverItem(2)" @mouseleave="resetHover" @click="logout">
                            <i class="fas fa-sign-out-alt" :class="{ 'hovered': hoverIndex === 2 }"></i>
                        </div>
                    </div>
                </div>
            </div>

        </div>
        <main class="mainContainer">
            <header class="header">
                <div class="headerNav">
                    <!-- 选择器 -->
                    <!-- <el-segmented v-model="orderOptionsSelect" :options="orderOptions" size="large"
                        @click="selectPath" /> -->
                    <div style="height: 40px; line-height: 40px;" class="headerNavBox">
                        <ul style="height: 100%;">
                            <li>
                                <RouterLink to="/recommend">首页</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/movie">电影资源</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/box">包厢预定</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/snack">零食选购</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/membership">会员中心</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/orders">我的订单</RouterLink>
                            </li>
                            <li>
                                <RouterLink to="/topic">话题社区</RouterLink>
                            </li>
                        </ul>
                    </div>
                </div>
                <div class="componentBox">
                    <div class="SearchBox">
                        <input type="text" placeholder="你想看的 &nbsp;&nbsp;都在这里" v-model="searchWord" class="search"
                            @keyup.prevent.enter="handleSearch" @focus="pushToMoviePage">
                        <div class="searchIcon"><svg t="1736140733135" class="icon" viewBox="0 0 1024 1024"
                                version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8748" width="20" height="20">
                                <path
                                    d="M501.6 24.3C262.1-3.8 45.3 167.6 17.3 407s143.3 456.3 382.8 484.3S856.3 748 884.4 508.6 741 52.3 501.6 24.3z m-95.4 814.2C196 813.9 45.5 623.5 70.1 413.2s215-360.7 425.3-336.1 360.7 215 336.1 425.3-215 360.7-425.3 336.1zM1005.2 912l-220-181.9c-10.6-8.8-26.4-7.3-35.2 3.3l-2.1 2.5c-8.8 10.6-7.3 26.4 3.3 35.2l220 181.9c10.6 8.8 26.4 7.3 35.2-3.3l2.1-2.5c8.9-10.6 7.4-26.4-3.3-35.2z"
                                    p-id="8749" fill="#dbdbdb"></path>
                            </svg></div>
                    </div>
                    <!-- 消息通知 -->
                    <el-badge :value="messageStore.count">
                        <div class="messageBox">
                            <RouterLink to="/messageBox" style="display: block; width: 100%;height: 100%;">
                                <svg t="1736147536730" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                    xmlns="http://www.w3.org/2000/svg" p-id="11165" width="32" height="32">
                                    <path
                                        d="M512.036571 923.428571A100.608 100.608 0 0 1 411.428571 822.857143v-9.142857h201.142858v9.142857a100.571429 100.571429 0 0 1-100.534858 100.571428z m0-18.285714a82.304 82.304 0 0 0 81.737143-73.142857h-163.547428a82.340571 82.340571 0 0 0 81.810285 73.142857z m306.249143-173.604571c-0.109714 27.574857-21.449143 50.285714-48.091428 50.176H251.922286c-26.642286-1.042286-47.104-24.557714-46.153143-52.077715 0.530286-15.670857 5.924571-26.697143 15.232-34.797714 1.444571-1.261714 2.870857-2.377143 4.571428-3.602286l3.419429-2.413714c18.230857-12.525714 29.568-34.121143 29.568-57.965714v-162.614857c0-120.210286 78.628571-223.670857 189.110857-253.805715 2.450286-35.382857 30.518857-63.579429 65.115429-63.579428 34.614857 0 62.610286 28.214857 64.987428 63.634286 110.409143 30.098286 189.110857 133.613714 189.110857 253.750857v162.578285c-0.073143 23.478857 11.008 45.202286 29.257143 57.764572 13.586286 8.594286 22.235429 21.467429 22.162286 42.971428z m-36.973714-19.858286l-0.475429-0.310857c-25.947429-17.737143-41.508571-48.091429-41.398857-80.585143v-162.541714c0-111.177143-74.934857-206.262857-178.267428-229.613715l-10.678857-2.413714v-16.822857c0-22.912-17.078857-41.106286-37.723429-41.106286-20.699429 0-37.851429 18.267429-37.851429 41.179429v16.658286l-10.678857 2.432c-103.405714 23.424-178.285714 118.436571-178.285714 229.686857V630.857143c0 32.859429-15.762286 62.939429-41.069714 80.310857-0.731429 0.548571-3.163429 2.249143-3.328 2.377143-1.060571 0.749714-1.846857 1.353143-2.56 1.974857-3.657143 3.181714-5.558857 7.094857-5.851429 15.049143-0.420571 12.836571 8.685714 23.296 19.291429 23.716571h517.851428c11.062857 0.054857 20.516571-10.020571 20.571429-22.857143 0.036571-11.026286-3.2-15.780571-9.545143-19.748571zM472.448 315.849143a9.142857 9.142857 0 1 1 8.265143 16.310857c-32.384 16.420571-52.443429 36.022857-60.708572 58.587429-8.795429 24.100571-13.147429 43.264-13.147428 57.252571a9.142857 9.142857 0 1 1-18.285714 0c0-16.493714 4.790857-37.595429 14.262857-63.524571 10.038857-27.428571 33.408-50.285714 69.613714-68.626286z"
                                        fill="#2c2c2c" p-id="11166"></path>
                                </svg>
                            </RouterLink>
                        </div>
                    </el-badge>
                    <!-- 我要申诉 -->
                    <div class="messageBox">
                        <RouterLink to="/appeal" style="display: block; width: 100%;height: 100%;">
                            <svg t="1741757738701" class="icon" viewBox="0 0 1024 1024" version="1.1"
                                xmlns="http://www.w3.org/2000/svg" p-id="5174" width="32" height="32">
                                <path
                                    d="M320 469.333333h128a21.333333 21.333333 0 1 1 0 42.666667h-128a21.333333 21.333333 0 1 1 0-42.666667zM320 426.666667h128a21.333333 21.333333 0 1 0 0-42.666667h-128a21.333333 21.333333 0 0 0 0 42.666667zM448 298.666667h-128a21.333333 21.333333 0 0 0 0 42.666666h128a21.333333 21.333333 0 1 0 0-42.666666z"
                                    fill="#8a8a8a" p-id="5175"></path>
                                <path
                                    d="M260.266667 810.666667c-21.333333 0-46.933333-21.333333-46.933334-42.666667V213.333333c0-25.6 25.6-42.666667 46.933334-42.666666h307.2c12.8 0 21.333333 4.266667 29.866666 12.8l157.866667 145.066666c8.533333 4.266667 12.8 17.066667 12.8 29.866667V426.666667a21.333333 21.333333 0 1 1-42.666667 0V384h-149.333333c-12.8 0-21.333333-8.533333-21.333333-21.333333V213.333333H256v554.666667h170.666667a21.333333 21.333333 0 1 1 0 42.666667H260.266667zM597.333333 243.2V341.333333h110.933334L597.333333 243.2z"
                                    fill="#8a8a8a" p-id="5176"></path>
                                <path
                                    d="M640 469.333333a170.666667 170.666667 0 1 0 0 341.333334 170.666667 170.666667 0 0 0 0-341.333334z m0 42.666667a128 128 0 1 1 0 256 128 128 0 0 1 0-256z"
                                    fill="#8a8a8a" p-id="5177"></path>
                                <path
                                    d="M618.666667 554.666667h42.666666v106.666666h-42.666666zM618.666667 682.666667h42.666666v42.666666h-42.666666z"
                                    fill="#8a8a8a" p-id="5178"></path>
                            </svg>
                        </RouterLink>
                    </div>
                    <!-- 头像 -->
                    <div class="avatarContainer" @click="router.push('/userInfo')">
                        <div class="avatar" style="border: 1px solid #ccc;">
                            <img :src="userStore.display_userInfo.avatar || defaultAvatar" alt="avatar">
                        </div>
                        <div class="info">
                            <p>{{ userStore.display_userInfo.nickname }}</p>
                            <p>{{ userStore.display_userInfo.email }}</p>
                        </div>
                    </div>
                </div>

                <!-- 弹窗组件 -->
                <el-dialog v-model="dialogVisible" :title="dialogTitle" width="1400" draggable>
                    <!-- 位置的信息展示 -->
                    <div style="width: 100%; padding: 10px 15px; position: relative;" v-if="dialogLink === 'location'">
                        <p style="height: 35px; line-height: 35px; font-size: 16px;">当前经度： <span>{{
                            globalFlag.myLocalation.longitude }}</span></p>
                        <p style="height: 35px; line-height: 35px; font-size: 16px;">当前纬度： <span>{{
                            globalFlag.myLocalation.latitude }}</span></p>
                        <p style="height: 35px; line-height: 35px; font-size: 16px;">位置信息： <span>{{
                            globalFlag.myLocalation.address }}</span></p>
                        <div id="mapContainer">
                            <BMap ak="NJfcKXv6gzQu1s1aOtzHU995MnpDpoxP" ref="mapRef" @click="handleClickMap"
                                :heading="64.5" :tilt="73" :center="{
                                    lng: 116.28019,
                                    lat: 40.049191
                                }" :zoom="15" :mapType="type" :enableDragging="mapSetting.enableDragging"
                                :enableInertialDragging="mapSetting.enableInertialDragging"
                                :enableScrollWheelZoom="mapSetting.enableScrollWheelZoom"
                                :enableContinuousZoom="mapSetting.enableContinuousZoom"
                                :enableDoubleClickZoom="mapSetting.enableDoubleClickZoom"
                                :enableKeyboard="mapSetting.enableKeyboard"
                                :enablePinchToZoom="mapSetting.enablePinchToZoom"
                                :enableTraffic="mapSetting.enableTraffic">
                                <BLocation></BLocation>
                                <BCityList></BCityList>
                            </BMap>
                        </div>
                        <!-- 绝对定位的盒子 -->
                        <div style="width: 400px; height: 100px; position: absolute; top: 0; right: 20px; font-size: 15px; color: #ccc;"
                            class="tips">
                            <span
                                style="text-indent: 2em; display: block; height: 20px; line-height: 20px;">点击地图自动拾取坐标，并匹配大致位置，选择之后，直接关闭，您的位置信息会自动保存</span>
                            <br>
                            <span
                                style="text-indent: 2em; display: block; height: 20px; line-height: 20px;margin-top: 5px;">点击地图上的定位按钮可能需要等待一段时间才能够获取到位置</span>
                        </div>
                    </div>
                    <!-- 片单的信息展示 -->
                    <div v-else
                        style="width: 100%; height: 300px;padding: 15px 20px; display: flex; justify-content: space-between;">
                        <div style="width: 180px; height: 220px; margin-top: 30px; overflow: hidden;">
                            <img :src="globalFlag.myMovieSelection.moviePic || defaultPoster" alt="pic"
                                style="width: 100%;">
                        </div>
                        <div
                            style="width: 1100px; border: 1px solid #ccc; border-radius: 5px; overflow: hidden; padding-left: 20px; padding-right: 20px;">
                            <p style="padding-top: 50px; height: 40px; font-size: 16px;">{{
                                globalFlag.myMovieSelection.movieName || '无数据' }}</p>
                            <p
                                style="margin-top: 50px; text-indent: 2em; line-height: 27px;font-size: 16px; color: rgba(1,1,1, .5);">
                                {{ globalFlag.myMovieSelection.movieDescription }}</p>
                        </div>
                    </div>
                    <template #footer>
                        <div class="dialog-footer">
                            <el-button @click="dialogVisible = false">确定</el-button>
                        </div>
                    </template>
                </el-dialog>

            </header>
            <!-- 二级路由 -->
            <section class="displaySection">
                <!-- <RouterView></RouterView> -->
                <router-view v-slot="{ Component }">
                    <!-- 组件缓存，只缓存组件名字为include配置项的组件,且这个组件内部需要自行实现激活方法，注意，当前组件缓存的是二级组件，keep-alive是不会跨路由层级进行缓存的 from douBao -->
                    <keep-alive :include="['MovieResources', 'TopicList']">
                        <component :is="Component" />
                    </keep-alive>
                </router-view>
            </section>
        </main>
    </div>

    <!-- <div class="container">
        <div class="header">
            <div class="search">
                <el-input type="text" v-model="searchWord" :prefix-icon="Search" placeholder="搜索"></el-input>
            </div>
            <el-badge :value="12">
                <el-button type="success" :icon="Bell" circle style="margin-left: 1000px;"></el-button>
            </el-badge>
        </div>
        <div class="main">
            <RouterView></RouterView>
        </div>
    </div> -->
</template>

<style scoped>
/**最新侧边导航栏from deepseek */
.asideNavContainer {
    /* border: 1px solid red; */
    position: absolute;
    bottom: 70px;
    left: 30px;
}

/* 父元素样式 */
.parent-container {
    width: 100%;
    /* 假设宽度由外部给定 */
    height: 100%;
    /* 假设高度由外部给定 */
    display: flex;
    justify-content: flex-start;
    align-items: flex-start;
}

/* 侧边栏样式 */
.sidebar {
    width: 100%;
    /* 适配父元素宽度 */
    height: 100%;
    /* 适配父元素高度 */
    background-color: transparent;
    /* 背景透明 */
    display: flex;
    flex-direction: column;
    /* 竖向排列 */
    align-items: center;
    padding-top: 20px;
    /* 顶部留白 */
}

/* 导航项样式 */
.nav-item {
    width: 100%;
    padding: 15px 0;
    /* 上下间距 */
    text-align: center;
    cursor: pointer;
    position: relative;
    /* 为 tooltip 定位 */
}

/* 图标样式 */
.nav-item i {
    font-size: 24px;
    /* 图标大小 */
    color: #bdc3c7;
    /* 默认图标颜色 */
    transition: color 0.3s ease;
}

/* 鼠标悬停时图标变色 */
.nav-item .hovered {
    color: rgb(134, 76, 240);
    /* 悬停时图标颜色 */
}

/**导航栏 */
.headerNavBox ul li {
    /* padding: 0px 10px; */
    border-radius: 7px;
    float: left;
    list-style: none;
    transition: all .3s;
    color: antiquewhite;
    margin-right: 15px;
}

.headerNavBox ul li a {
    padding: 0px 10px;
    border-radius: inherit;
    display: block;
    width: 100%;
    height: 100%;
    color: #1f1f1f;
}

.headerNavBox ul li a.router-link-active {
    /* color: #864cf0; */
    background-color: #864cf0;
    color: white;
}

.headerNavBox ul li:hover {
    background-color: rgba(105, 33, 238, .3);
}

/**隐藏动画 */
.tips {
    font-family: Arial, Helvetica, sans-serif;
    transform: translate(0px, 0px);
    animation: tipsAni 5s forwards, shake 0.5s;
}

@keyframes tipsAni {
    0% {
        display: block;
    }

    100% {
        display: none;
    }
}

@keyframes tipsMove {
    20% {
        transform: translate(20px, 5px);
    }

    40% {
        transform: translate(7px, 0px);
    }

    60% {
        transform: translate(-15px, 5px);
    }

    80% {
        transform: translate(-7px 3px);
    }

    100% {
        transform: translate(0px, 0px);
    }
}

/* 震动动画 */
@keyframes shake {
    0% {
        transform: translateX(0);
    }

    25% {
        transform: translateX(-5px);
    }

    50% {
        transform: translateX(5px);
    }

    75% {
        transform: translateX(-5px);
    }

    100% {
        transform: translateX(0);
    }
}

#mapContainer {
    width: 100%;
    height: 550px;
    border: 1px solid skyblue;
    border-radius: 5px;
    overflow: hidden;
}

.headerNav {
    padding-top: 10px;
    margin-left: 60px;
}

.displaySection {
    width: 100%;
    height: calc(100% - 10px - 60px);
    margin-top: 10px;
    /* border: 1px solid red; */
}

/* 头像 */
.avatarContainer:hover {
    transform: scale(1.1);
}

.avatarContainer .info p:nth-child(2) {
    color: #5c5959;
}

.avatarContainer .info p:nth-child(1) {
    font-weight: 700;
}

.avatarContainer .info {
    cursor: pointer;
    margin-left: 10px;
}

.avatar img {
    width: 100%;
    height: 100%;
}

.avatarContainer .avatar {
    cursor: pointer;
    margin-left: 30px;
    width: 55px;
    height: 55px;
    border-radius: 50%;
    overflow: hidden;
    border: 1px solid black;
    border: 1px solid transparent;
}

.avatarContainer {
    margin-left: 10px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    transition: all .5s;
}

.messageBox a {
    /* border: 1px solid skyblue; */
    border-radius: inherit;
}

.mainContainer .header .messageBox:hover {
    /* box-shadow: rgba(0, 0, 0, 0.1) 0px 0px 5px 0px, rgba(0, 0, 0, 0.1) 0px 0px 1px 0px; */
    box-shadow: rgba(60, 64, 67, 0.3) 0px 1px 2px 0px, rgba(60, 64, 67, 0.15) 0px 1px 3px 1px;
}

.mainContainer .header .messageBox {
    padding-left: 3px;
    padding-top: 2px;
    margin-left: 25px;
    width: 40px;
    height: 40px;
    background-color: rgba(203, 217, 222, .3);
    border-radius: 4px;
}

.mainContainer .header .componentBox .searchIcon {
    position: absolute;
    top: 10px;
    left: 10px;
}

.mainContainer .header .componentBox .search:focus {
    border: 1px solid skyblue;
    /* background-color: #fff; */
}

.mainContainer .header .componentBox .search {
    font-size: 16px;
    padding-left: 40px;
    padding-top: 3px;
    width: 400px;
    height: 40px;
    line-height: 30px;
    border: 1px solid #ccc;
    outline: none;
    border-radius: 5px;
    background-color: #fff;
    color: rgb(62, 65, 63);
    transition: all .3s;
}

.mainContainer .header .componentBox .SearchBox {
    position: relative;
    /* border: 1px solid red; */
}

.mainContainer .header .componentBox {
    display: flex;
    align-items: center;
    width: 830px;
    height: 100%;
    /* border: 1px solid purple; */
    border-radius: 15px;
    overflow: hidden;
}

.mainContainer .header {
    display: flex;
    justify-content: flex-end;
    /* align-items: center; */
    width: 100%;
    height: 60px;
    background-color: #fff;
    border-radius: 15px;
    border-top-left-radius: 4px;
    border-bottom-right-radius: 4px;
    border-bottom-left-radius: 4px;
    display: flex;
    justify-content: space-between;
}

.mainContainer {
    flex: 1;
    margin-left: 8px;
    /* background-color: pink; */
    /* border: 1px solid skyblue; */
    background-color: #e3dede;
    border-radius: 15px;
}

/**
导航栏样式 */
/**当前路由高亮显示 */
.navContent li a.router-link-active .icon {
    color: #fbfbfb;
}

.navContent li a.router-link-active {
    background-color: rgba(224, 208, 237, .3);
    color: #fff;
}

.superLink {
    /* display: block; */
    width: 100%;
    height: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
    border-radius: 10px;
}

.navContent li:hover {
    box-shadow: rgba(14, 63, 126, 0.06) 0px 0px 0px 1px, rgba(42, 51, 70, 0.03) 0px 1px 1px -0.5px, rgba(42, 51, 70, 0.04) 0px 2px 2px -1px, rgba(42, 51, 70, 0.04) 0px 3px 3px -1.5px, rgba(42, 51, 70, 0.03) 0px 5px 5px -2.5px, rgba(42, 51, 70, 0.03) 0px 10px 10px -5px, rgba(42, 51, 70, 0.03) 0px 24px 24px -8px;
}

.navContent li {
    cursor: pointer;
    width: 50px;
    height: 46px;
    margin-bottom: 20px;
    background-color: #eaf1f7;
    border-radius: 10px;
    box-shadow: rgba(17, 17, 26, 0.05) 0px 1px 0px, rgba(17, 17, 26, 0.1) 0px 0px 8px;
}

.navigation .navContent {
    margin-top: 80px;
    position: relative;
}

.navigation {
    width: 100px;
    height: 100%;
    background-color: #fbfbfb;
    display: flex;
    flex-direction: column;
    justify-content: flex-start;
    align-items: center;
    border-radius: 8px;
    /* border: 1px solid skyblue; */
}

li {
    list-style: none;
}

a {
    text-decoration: none;
}

/**
logo样式 */
.logoContent {
    /* border: 1px solid red; */
    margin-top: 3px;
    font-weight: 700;
    font-size: 16px;
    background-image: linear-gradient(to right, #864cf0, skyblue);
    background-clip: text;
    color: transparent;
    text-align: center;
}

.logo .logoCircle {
    position: absolute;
    top: -7px;
    right: -13px;
    width: 36px;
    height: 36px;
    border-radius: 50%;
    background-color: skyblue;
}

.logo {
    margin-top: 30px;
    margin-left: 50%;
    transform: translateX(-60%);
    position: relative;
    width: 40px;
    height: 40px;
    border-radius: 4px;
    border-bottom-left-radius: -4px;
    background-color: rgba(105, 33, 238, .8);
}

/**其他样式 */
.box {
    display: flex;
    justify-content: space-between;
    width: 100%;
    height: 100%;
    background-color: #e3dede;
    /* background-color: #abc6f8; */
}
</style>