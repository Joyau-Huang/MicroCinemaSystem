<script setup>
import { ref, onMounted } from 'vue'
import { getMovieHallDataService } from '@/api/movieHallService'
import { Select } from '@element-plus/icons-vue'
import { useGlobalFlag } from '@/stores'
const globalFlag = useGlobalFlag()
import empty from '@/img/empty.png'
import { useRouter } from 'vue-router'
const router = useRouter()
// 数据
const mhList = ref([])
const getMhList = async (city) => {
    const res = await getMovieHallDataService(city)
    if (res.code === 0) {
        mhList.value = res.data
    }
}
onMounted(() => {
    getMhList('')
})
// 模拟数据
const list = ref([
    { id: 1, city: '南昌市', address: '江西省赣州市兴国县鼎龙乡鼎龙村勒坑组43号', status: '1', pic: '' },
])
// 点击了一个盒子
const handleClickBox = (item) => {
    // 跳转
    router.push({
        path: '/movieHallDetail',
        query: {
            mhId: item.id,
            address: item.address
        }
    })
}
// 推荐与我最匹配的影厅
// 截取地址中的市、自治州数据，如果是盟，下面这个方法还没有实现, 来自deepseek
const extractCityOrAutonomousPrefecture = (address) => {
    // 正则表达式匹配“xx市”或“xx自治州”
    const regex = /([\u4e00-\u9fa5]+(?:市|自治州))/g;
    const matches = address.match(regex);
    // 如果匹配成功，返回最后一个匹配项（通常是正确的“xx市”或“xx自治州”）
    if (matches && matches.length > 0) {
        return matches[matches.length - 1];
    }
    // 如果没有匹配到，返回null或适当的提示
    return null;
}

const getMyCityMovieHall = () => {
    let address = globalFlag.myLocalation.address
    if (!address) {
        // 没有位置数据，提示用户定位
        ElMessage.info('您的位置信息未完善，请点击侧边栏的定位按钮更新位置信息')
        return;
    }
    // 包含位置信息，截取地址信息，只传递市数据
    let provinceAndCity = extractCityOrAutonomousPrefecture(address)  // xx市
    let city
    if(provinceAndCity.includes('省')) {
        city = provinceAndCity.substring(provinceAndCity.indexOf('省') + 1)
    }else {
        city =  provinceAndCity.substring(provinceAndCity.indexOf('区') + 1)
    }
    console.log('获取到城市信息 -> ', city);
    getMhList(city)
}
// 手动搜索
const queryCity = ref('')
const queryMovieHallByCity = () => {
    // 输入框为空，那么传递空串,这样后台就不会模糊查询，而是获取全部数据，而不传递null
    if (queryCity == null) {
        queryCity.value = ''
    }
    getMhList(queryCity.value)
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header class="header" style="display: flex; justify-content: space-between; position: relative;">
            <div style="width: 300px; display: flex; justify-content: space-between;">
                <el-input v-model="queryCity" size="large" placeholder="南昌"></el-input>
                <el-button type="primary" style="margin-left: 30px;" size="large"
                    @click="queryMovieHallByCity">查询</el-button>
            </div>
            <div style="margin-right: 30px;">
                <el-tooltip content="根据我的位置信息推荐最匹配的影厅" placement="left">
                    <el-button type="primary" size="large" :icon="Select" circle
                        @click="getMyCityMovieHall"></el-button>
                </el-tooltip>
            </div>
        </header>
        <el-scrollbar>
            <main style="width: 100%; overflow: hidden;">
                <div class="boxContainer">
                    <ul style="width: 100%;overflow: hidden; padding-left: 30px; padding-right: 30px; padding-top: 20px;"
                        v-if="mhList.length > 0">
                        <li class="box" v-for="item in mhList" @click="handleClickBox(item)">
                            <div class="firstRow">
                                <div class="address">
                                    <el-tag type="primary" size="large">{{ item.city }}</el-tag>
                                </div>
                                <div class="status">
                                    <!-- 红色 -->
                                    <div class="circle0" v-if="item.status === 0">
                                        <div class="buttom"></div>
                                        <div class="redian1"></div>
                                        <div class="redian2"></div>
                                        <div class="redian3"></div>
                                    </div>
                                    <!-- 绿色 -->
                                    <div class="circle1" v-else>
                                        <div class="buttom"></div>
                                        <div class="redian1"></div>
                                        <div class="redian2"></div>
                                        <div class="redian3"></div>
                                    </div>
                                </div>
                            </div>
                            <div class="secondRow">
                                <div class="picBox">
                                    <img :src="item.pic || empty" alt="pic">
                                </div>
                            </div>
                            <div class="threeRow">
                                <span style="font-size: 16px;">地址：</span>
                                <span style="font-size: 16px; color: yellowgreen; overflow: hidden;">{{ item.address
                                    }}</span>
                            </div>
                            <!-- <div class="fourRow" style="display: flex; justify-content: space-between;">
                                <div style="flex: 1; margin-right: 30px;">
                                    <span style="font-size: 16px;">包厢数量：</span>
                                    <span style="font-size: 16px;">{{ item.boxNumber }}</span>
                                </div>
                            </div> -->
                        </li>
                    </ul>

                    <el-empty :image-size="200" description="糟糕，出错了，暂无数据" v-else />
                </div>
            </main>
        </el-scrollbar>
    </div>
</template>

<style scoped>
.firstRow {
    width: 100%;
    height: 50px;
    /* background-color: pink; */
    border-radius: inherit;
    padding-top: 10px;
    padding-left: 15px;
    padding-right: 30px;
    display: flex;
    justify-content: space-between;
}

.firstRow .status {
    position: relative;
    width: 13px;
    height: 13px;
    /* border: 1px solid red; */
    margin-top: 7px;
}

.boxContainer {
    padding-left: 20px;
    padding-top: 20px;
    padding-bottom: 30px;
    overflow: hidden;
}

.box {
    float: left;
    width: 480px;
    height: 340px;
    background-color: #fff;
    border-radius: 5px;
    box-shadow: rgba(0, 0, 0, 0.24) 0px 3px 8px;
    transition: all .5s;
    margin-right: 65px;
    margin-bottom: 60px;
    /* border: 1px solid #ccc; */
    overflow: hidden;
}

.box:nth-of-type(3n) {
    margin-right: 0;
}

.box:hover {
    cursor: pointer;
    /* transform: scale(1.1); */
    box-shadow: rgba(0, 0, 0, 0.35) 0px 5px 15px;
}

.secondRow {
    margin-top: 3px;
    padding-left: 15px;
    width: 100%;
    height: 200px;
    /* background-color: pink; */
    border-radius: inherit;
    overflow: hidden;
}

.picBox {
    width: 90%;
    height: 100%;
    /* background-color: gray; */
    border-radius: 5px;
}

.picBox img {
    width: 100%;
    border-radius: inherit;
}

.threeRow,
.fourRow {
    width: 100%;
    margin-top: 20px;
    padding-left: 15px;
    padding-right: 15px;
    height: 50px;
    line-height: 50px;
    /* background-color: pink; */
}

.threeRow {
    margin-top: 15px;
    /* border-top: 1px solid #ccc;
    border-bottom: 1px solid #ccc; */
}

/** status动画 */
.circle0,
.circle1 {
    position: absolute;
    top: 5px;
    left: 5px;
}

.circle0 .buttom {
    width: 10px;
    height: 10px;
    border-radius: 50%;
    background-color: rgb(219, 143, 143);
}

.circle1 .buttom {
    width: 10px;
    height: 10px;
    border-radius: 50%;
    background-color: rgb(130, 234, 92);
}

.circle0 div[class^="redian"] {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    /* width: 20px;
    height: 20px; */
    width: 13px;
    height: 13px;
    /* box-shadow: 0 0 15px red; */
    box-shadow: 0 0 2px rgb(219, 143, 143);
    border-radius: 50%;
    animation: redian 3s linear infinite;
    transition: all 0.3s;
}

.circle1 div[class^="redian"] {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    /* width: 20px;
    height: 20px; */
    width: 13px;
    height: 13px;
    /* box-shadow: 0 0 15px red; */
    box-shadow: 0 0 2px greenyellow;
    border-radius: 50%;
    animation: redian 3s linear infinite;
    transition: all 0.3s;
}

@keyframes redian {
    0% {}

    20% {
        opacity: 0.5;
    }

    35% {
        width: 14px;
        height: 14px;
        opacity: 1;
    }

    70% {
        /* width: 60px;
        height: 60px; */
        width: 15px;
        height: 15px;
        opacity: 0.5;
    }

    100% {
        /* width: 90px;
        height: 90px; */
        width: 16px;
        height: 16px;
        opacity: 0;
    }
}

.circle div.redian2 {
    animation-delay: 0.4s;
}

.circle div.redian3 {
    animation-delay: 0.8s;
}


li {
    list-style: none;
}



:deep(.tagBox .el-tag) {
    font-size: 22px;
}

.mapBox {
    width: 100%;
    height: 600px;
    background-color: #fff;
    border-radius: 5px;
}

.header {
    margin-top: 10px;
    margin-bottom: 10px;
    height: 80px;
    display: flex;
    justify-content: center;
    align-items: center;
    padding-left: 30px;
    padding-bottom: 20px;
    border-bottom: 1px solid #ccc;
    /* background-color: #0c1c38; */
}

.searchBox {
    width: 300px;
    /* margin-left: 50%;
  transform: translateX(-50%); */
}

/**搜索框 */
.container {
    width: 50px;
    height: 50px;
    border-radius: 25px;
    background-color: #409eff;
    display: flex;
    align-items: center;
    justify-content: flex-end;
    transition: 1s;
}

.container input {
    display: none;
    width: 0px;
    padding: 0;
    font-size: 17px;
    outline: none;
    border: none;
    background: transparent;
    transition: 1s;
}

.container button {
    border: none;
    padding: 10px;
    margin: 5px;
    border-radius: 50%;
    background-color: #409eff;
}

.container button i {
    font: 900 20px '';
    color: #fff;
}

.container:hover {
    width: 290px;
    border: 2px solid #409eff;
    background-color: #fff;
}

.container:hover input {
    display: inline-block;
    width: 220px;
}
</style>