<script setup>
import { ref, onMounted, inject, watch, onActivated } from 'vue'
import posterUrl from '@/img/让子弹飞.jpg'
import { useRouter, useRoute } from 'vue-router'
import { 
    getMovieListLimitService, 
    getMovieListDataBySearchWordService, 
    getAllMovieTypeService, 
    getAllMovieRegionService,
    getAllActorService 
} from '@/api/movieService.js'
const searchWord = inject('globalMovieSearchWord')  // 查询关键词
const router = useRouter()
const filterParams = ref({
    ordered: 1,
    type: '',
    region: '',
    year: '',
    actor: '',
    startIndex: 0,
    pageSize: 50
})

const isEnd = ref(false)   // 标识是否全部加载完成
const queryParams = ref({  // 一开始查询50条数据，且没有条件，该数据已经被弃用，改为了filterParams
    startIndex: 0,
    pageSize: 50
})
const movieList = ref([])
const getMovieListData = async () => {
    const res = await getMovieListLimitService(filterParams.value)
    if (res.code === 0) {
        movieList.value = res.data
    }
}
// 使用关键词进行搜索
const getMovieListDataBySearchWord = async(word) => {
    const res = await getMovieListDataBySearchWordService(word)
    if(res.code === 0){
        movieList.value = res.data
    }
}
// 监听关键词（这里后续可以使用elasticSearch进行改进，并添加防抖）
watch(searchWord, (n, o) => {
       if(n == '' || n == null ) {
        console.log('关键词不符');
        getMovieListData()  // 使用分页查询
       }else {
        getMovieListDataBySearchWord(n)  // 使用关键词模糊匹配
       }
})
// 处理一开始默认的排序就是最热,即1
onMounted(() => {
    filterParams.value.ordered = 1
    getMovieListData()
})

onActivated(() => {
  // 组件被激活时，不重新请求数据，因为已经被缓存
});

// 加载更多
const loadMore = async () => {
    if(isEnd.value) {
        // 已经全部加载完
        return;
    }
    filterParams.value.startIndex += filterParams.value.pageSize
    filterParams.value.pageSize = 20  // 每次加载20条数据
    // 追加数据，而不是刷新数据
    const res = await getMovieListLimitService(filterParams.value)
    let movieTempList
    if (res.code === 0) {
        movieTempList = res.data
        console.log('movieTemplist', movieTempList);
        for (let i = 0; i < movieTempList.length; i++) {
            movieList.value.push(movieTempList[i])
        }        
        if (movieTempList.length < filterParams.value.pageSize) {  // 没有查到对应的条数，即到底了
            isEnd.value = true
        }
    }
}
// 后续参数要根据e.targte.innerText拿到，而不是直接传参
const handleFilterOrder = (e, way) => {
    let firstBtnGroup = document.querySelectorAll('.orderByBtn span')
    // 先移除el-button上的默认排序方式的样式，即第一个button, 因为只有这个button样式一开始是加在button身上的，其他都是加在psan身上
    let defaultOrderByBtn = document.querySelector('.defaultOrderByWay')
    defaultOrderByBtn.classList.remove('btnActiveColor')
    for (let i = 0; i < firstBtnGroup.length; i++) {
        firstBtnGroup[i].classList.remove('btnActiveColor')
    }
    // 需要注意，这个target一定是el-button下的是span
    e.target.classList.add('btnActiveColor')
    filterParams.value.ordered = way
     // 重置分页参数
     filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    // 刷新数据
    getMovieListData()
    isEnd.value = false   // 改变了查询条件，则要重置加载状态，否则会导致在前一个页面加载完之后，更换查询条件时，直接显示已经到底了
}
const handleFilterByType = (e, type) => {
    // 拿到类型的所有按钮里面的span
    let typeBtns = document.querySelectorAll('.typeBtn span')
    console.log(typeBtns);

    for (let i = 0; i < typeBtns.length; i++) {
        typeBtns[i].classList.remove('btnActiveColor')
    }
    e.target.classList.add('btnActiveColor')
    filterParams.value.type = type
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
    isEnd.value = false // 更改加载状态
}
// 处理地区选择
const handleFilterByRegion = (e, region) => {
    let regionBtns = document.querySelectorAll('.regionBtn span')
    for (let i = 0; i < regionBtns.length; i++) {
        regionBtns[i].classList.remove('btnActiveColor')
    }
    e.target.classList.add('btnActiveColor')
    filterParams.value.region = region
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
    isEnd.value = false
}
// 处理年份选择
const handleFilterByYear = (e, year) => {
    let yearBtns = document.querySelectorAll('.yearBtn span')
    for (let i = 0; i < yearBtns.length; i++) {
        yearBtns[i].classList.remove('btnActiveColor')
    }
    e.target.classList.add('btnActiveColor')
    filterParams.value.year = year
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
    isEnd.value = false
}
// 处理演员选择
const handleFilterByActor = (e, actor) => {
    let actorBtns = document.querySelectorAll('.actorBtn span')
    for (let i = 0; i < actorBtns.length; i++) {
        actorBtns[i].classList.remove('btnActiveColor')
    }
    e.target.classList.add('btnActiveColor')
    filterParams.value.actor = actor
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
    isEnd.value = false
}
// 查看电影详情
const showDetailPage = (item) => {
    router.push({
        path: '/movieDetail',
        query: {
            movieId: item.id
        }
    })
}
// 点击类型头部
const handleClickTypeHeader = () => {
    filterParams.value.type = ''
    let typeBtns = document.querySelectorAll('.typeBtn span')
    for (let i = 0; i < typeBtns.length; i++) {
        typeBtns[i].classList.remove('btnActiveColor')
    }
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
}
// 点击地区头部
const handleClickRegionHeader = () => {
    filterParams.value.region = ''
    // 清除地区按钮的样式
    let regionBtns = document.querySelectorAll('.regionBtn span')
    for (let i = 0; i < regionBtns.length; i++) {
        regionBtns[i].classList.remove('btnActiveColor')
    }
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
}
// 点击年份头部按钮
const handleClickYearHeader = () => {
    filterParams.value.year = ''
    let yearBtns = document.querySelectorAll('.yearBtn span')
    for (let i = 0; i < yearBtns.length; i++) {
        yearBtns[i].classList.remove('btnActiveColor')
    }
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
}
// 点击影人头部按钮
const handleClickActorHeader = () => {
    filterParams.value.actor = ''
    let actorBtns = document.querySelectorAll('.actorBtn span')
    for (let i = 0; i < actorBtns.length; i++) {
        actorBtns[i].classList.remove('btnActiveColor')
    }
    // 重置分页参数
    filterParams.value.startIndex = 0
    filterParams.value.pageSize = 50
    getMovieListData() // 刷新数据
}

// 电影类型数据默认值，即使后台查询失败，也有这几个值
const typeList  = ref([
    { id: 1, type: '动作' },
    { id: 2, type: '喜剧' },
    { id: 3, type: '爱情' },
    { id: 4, type: '科幻' },
    { id: 5, type: '军事' },
    { id: 6, type: '历史' }
])

// 查询全部电影类型
const getAllMovieType = async() => {
    const res = await getAllMovieTypeService()
    if(res.code === 0) {
        typeList.value = res.data
    }
}

// 电影地区默认数据,注意，数据库中查询出来的数据也必须保证第一条数据是内地，因为这里要展示为中国大陆，内容不一致，所以写死了
const regionList = ref([
    { id: 1, region: '中国大陆' },
    { id: 2, region: '中国香港' },
    { id: 3, region: '中国台湾' },
    { id: 4, region: '美国' }
])
// 查询全部电影地区数据
const getAllMovieRegion = async() => {
    const res = await getAllMovieRegionService()
    if(res.code === 0) {
        regionList.value = res.data
    }
}
// 查询后台的影人推荐
const actorList = ref([
    { id: 1, actor: '邓超' },
    { id: 2, actor: '段奕宏' },
    { id: 3, actor: '张译' },
    { id: 4, actor: '张丰毅' },
    { id: 5, actor: '王宝强' },
    { id: 5, actor: '葛优' },
    { id: 5, actor: '姜文' },
])

const getAllActor = async() => {
    const res = await getAllActorService()
    if(res.code === 0) {
        actorList.value = res.data
    }
}
const typeListNo1 = ref({})  // 记录类型的第一个数据
const no1Actor = ref({})  // 记录演员推荐的第一个数据
onMounted(async() => {
    await getAllMovieType()
    typeListNo1.value = typeList.value[0]
    let no1Type = typeListNo1.value.type
    typeList.value = typeList.value.filter(item => item.type !== no1Type)
    // 地区数据，由于第一条已经定死为中国大陆，所以直接从第二条开始截取
    await getAllMovieRegion()
    regionList.value = regionList.value.filter(item => item.region !== '内地')
    // 演员推荐
    await getAllActor()
    no1Actor.value = actorList.value[0]
    let no1Name = no1Actor.value.actor
    actorList.value = actorList.value.filter(item => item.actor !== no1Name)
})

</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff;">
        <el-scrollbar height="830">
            <el-card style="width: 100%;">
                <section class="Selection">
                    <div>
                        <p class="orderByRow" ref="orderByContent" id="orderByContent">
                            <el-button plain text @click.prevent="handleFilterOrder($event, 1)" style="font-size: 16px;"
                                class="orderByBtn defaultOrderByWay btnActiveColor">最热</el-button>
                            <el-button plain text @click.prevent="handleFilterOrder($event, 2)" style="font-size: 16px;"
                                class="orderByBtn">最新</el-button>
                            <el-button plain text @click.prevent="handleFilterOrder($event, 3)" style="font-size: 16px;"
                                class="orderByBtn">高分好评</el-button>
                        </p>
                    </div>
                    <!-- 类型展示区域 -->
                    <div class="typeBox">
                        <div class="type">
                            <div class="title" style="cursor: pointer;" @click="handleClickTypeHeader">
                                类型
                            </div>
                        </div>
                        <!-- type数据的内容区域 -->
                        <p class="typeContentBox">
                            <el-button plain text @click="handleFilterByType($event, typeListNo1.type)" class="firstType typeBtn"
                                style="font-size: 16px;">{{ typeListNo1.type }}</el-button>
                            <el-button v-for="item in typeList" :key="item.id" plain text style="font-size: 16px;" @click="handleFilterByType($event, item.type)"
                                class="typeBtn">{{ item.type }}</el-button>
                            <!-- <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '爱情')"
                                class="typeBtn">爱情</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '科幻')"
                                class="typeBtn">科幻</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '犯罪')"
                                class="typeBtn">犯罪</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '冒险')"
                                class="typeBtn">冒险</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '恐怖')"
                                class="typeBtn">恐怖</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '动画')"
                                class="typeBtn">动画</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '战争')"
                                class="typeBtn">战争</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '悬疑')"
                                class="typeBtn">悬疑</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '灾难')"
                                class="typeBtn">灾难</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '青春')"
                                class="typeBtn">青春</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '文艺')"
                                class="typeBtn">文艺</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '历史')"
                                class="typeBtn">历史</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByType($event, '剧情')"
                                class="typeBtn">剧情</el-button> -->
                        </p>
                    </div>
                    <!-- 地区展示区域 -->
                    <div class="regionBox">
                        <div class="region">
                            <div class="title" style="cursor: pointer;" @click="handleClickRegionHeader">
                                地区
                            </div>
                        </div>
                        <!-- 地区数据的内容区域 -->
                        <p class="regionContentBox">
                            <el-button plain text @click="handleFilterByRegion($event, '内地')"
                                class="firstRegion regionBtn" style="font-size: 16px;">中国大陆</el-button>
                            <el-button v-for="item in regionList" :key="item.id" plain text style="font-size: 16px;" @click="handleFilterByRegion($event, item.region)"
                                class="regionBtn">{{ item.region }}</el-button>
                            <!-- <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '中国台湾')"
                                class="regionBtn">中国台湾</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '美国')"
                                class="regionBtn">美国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '日本')"
                                class="regionBtn">日本</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '韩国')"
                                class="regionBtn">韩国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '泰国')"
                                class="regionBtn">泰国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '印度')"
                                class="regionBtn">印度</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '英国')"
                                class="regionBtn">英国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '法国')"
                                class="regionBtn">法国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '德国')"
                                class="regionBtn">德国</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '加拿大')"
                                class="regionBtn">加拿大</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '西班牙')"
                                class="regionBtn">西班牙</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '意大利')"
                                class="regionBtn">意大利</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '澳大利亚')"
                                class="regionBtn">澳大利亚</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByRegion($event, '其它')"
                                class="regionBtn">其它</el-button> -->
                        </p>
                    </div>
                    <!-- 年份展示区域 -->
                    <div class="yearBox">
                        <div class="year">
                            <div class="title" style="cursor: pointer;" @click="handleClickYearHeader">
                                年份
                            </div>
                        </div>
                        <!-- 年份数据的内容区域 -->
                        <p class="yearContentBox">
                            <el-button plain text @click="handleFilterByYear($event, '2025')" class="firstYear yearBtn"
                                style="font-size: 16px;">2025</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2024')"
                                class="yearBtn">2024</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2023')"
                                class="yearBtn">2023</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2022')"
                                class="yearBtn">2022</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2021')"
                                class="yearBtn">2021</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2020')"
                                class="yearBtn">2020</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2019')"
                                class="yearBtn">2019</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2018')"
                                class="yearBtn">2018</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2017')"
                                class="yearBtn">2017</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2016')"
                                class="yearBtn">2016</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2015')"
                                class="yearBtn">2015</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2014')"
                                class="yearBtn">2014</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2013')"
                                class="yearBtn">2013</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2012')"
                                class="yearBtn">2012</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2011')"
                                class="yearBtn">2011</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByYear($event, '2010')"
                                class="yearBtn">2010</el-button>
                        </p>
                    </div>
                    <!-- 演员展示区域 -->
                    <div class="actorBox">
                        <div class="actor">
                            <div class="title" style="cursor: pointer;" @click="handleClickActorHeader">
                                影人
                            </div>
                        </div>
                        <!-- 演员数据的内容区域 -->
                        <p class="actorContentBox">
                            <el-button plain text @click="handleFilterByActor($event, no1Actor.actor)" class="firstActor actorBtn"
                                style="font-size: 16px;">{{ no1Actor.actor }}</el-button>
                            <el-button v-for="item in actorList" :key="item.id" plain text style="font-size: 16px;" @click="handleFilterByActor($event, item.actor)"
                                class="actorBtn">{{ item.actor }}</el-button>
                            <!-- <el-button plain text style="font-size: 16px;" @click="handleFilterByActor($event, '张译')"
                                class="actorBtn">张译</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByActor($event, '张丰毅')"
                                class="actorBtn">张丰毅</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByActor($event, '王宝强')"
                                class="actorBtn">王宝强</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByActor($event, '葛优')"
                                class="actorBtn">葛优</el-button>
                            <el-button plain text style="font-size: 16px;" @click="handleFilterByActor($event, '姜文')"
                                class="actorBtn">姜文</el-button> -->
                        </p>
                    </div>
                </section>
                <!-- 组件缓存，还需要处理onActive钩子，使其激活时使用缓存数据，而不重新请求数据,include属性值为路由的name -->

                    <div>
                        <section class="movieContainer" v-if="movieList.length > 0">
                            <ul>
                                <li class="movie" v-for="(item, index) in movieList" :key="item.id"
                                    @click="showDetailPage(item)">
                                    <img :src="item.pic || posterUrl" alt="" class="poster">
                                    <div class="description">
                                        <p class="movieName">
                                            {{ item.name }}
                                            <span class="rate">{{ item.score }}</span>
                                        </p>
                                        <p class="director">{{ item.director }}</p>
                                        <p class="actor">{{ item.actor }}</p>
                                    </div>
                                </li>
                            </ul>
                        </section>
                        <el-empty description="暂无电影数据..." v-else></el-empty>
                    </div>

                <div style="cursor: pointer;" @click="loadMore" v-if="movieList.length > 0">{{ isEnd ? '我是有底线的...' : '展示更多 >' }}</div>
            </el-card>
        </el-scrollbar>
    </div>
</template>

<style scoped>
* {
    user-select: none;
}
/**修改el-button样式，让button内的span占满 */
:deep(.el-button) {
    padding: 0;
}

:deep(.el-button span) {
    display: block;
    /* width: 62px; */
    width: 82px;
    height: 32px;
    line-height: 32px;
    padding-left: 10px;
    padding-right: 10px;
    /* color: aquamarine; */
}

/**激活按钮样式 */
/* .btnActiveColor {
    color: red;
} */
:deep(.btnActiveColor) {
    color: red;
}

.description .director,
.description .actor {
    width: 100%;
    padding-left: 10px;
    font-size: 17px;
    overflow: hidden;
    white-space: nowrap;
    text-overflow: ellipsis;  /**溢出显示省略号 */
    height: 36px;
    line-height: 36px;
}

.movieName .rate {
    display: block;
    float: right;
    font-size: 20px;
    margin-right: 10px;
}

.movie .description .movieName {
    float: left;
    width: 100%;
    margin-top: 5px;
    padding-left: 10px;
    font-weight: 500;
    color: rgb(29, 29, 29);
    font-size: 20px;
}

.movie .poster {
    width: 100%;
    height: 405px;
    /* background-color: purple; */
    border-radius: inherit;
    /* border-bottom-right-radius: 0px;
    border-bottom-left-radius: 0px; */
}

/* .movieContainer .movie:nth-of-type(5n){
    margin: 0;
} */
.movieContainer .movie:hover {
    /* box-shadow: rgba(0, 0, 0, 0.24) 0px 3px 8px; */
    transform: translate(1px, -3px);
    color: orange;
}

.movieContainer .movie:nth-of-type(5n) {
    margin-right: 0px;
}

.movieContainer .movie {
    cursor: pointer;
    float: left;
    margin-right: 22px;
    margin-bottom: 55px;
    list-style: none;
    /* width: 288px; */
    width: 330px;
    height: 520px;
    /* border: 1px solid #ccc; */
    border-radius: 8px;
    /* background-color: rgb(219, 229, 204); */
    transition: all .5s;
    font-family: roboto, microsoft jhenghei, sans-serif;
}

.movieContainer {
    padding-left: 5px;
    width: 100%;
    margin-top: 10px;
    /**清除浮动 */
    overflow: hidden;
}

.Selection {
    width: 100%;
    /* height: 500px; */
    margin-bottom: 50px;
    border-radius: 4px;
    /* background-color: pink; */
    background-color: rgb(255, 255, 255);
}

.Selection .orderByRow {
    font-size: 22px;
    font-weight: 400;
    width: 100%;
    height: 40px;
    /* border: 1px solid black; */
    margin-bottom: 10px;
    /**这一行前面空出一个位置，方便与后面的内容对齐 */
    padding-left: 65px;
}

.typeBox,
.regionBox,
.yearBox,
.actorBox {
    width: 100%;
    /* border: 1px solid red; */
    display: flex;
    justify-content: flex-start;
    overflow: hidden;
    margin-bottom: 20px;
}

.Selection .type,
.Selection .region,
.Selection .year,
.Selection .actor {
    position: relative;
    display: flex;
    min-width: 50px;
    justify-content: flex-start;
    align-items: center;
    /* border: 1px solid red; */
}

.Selection .type .title,
.Selection .region .title,
.Selection .year .title,
.Selection .actor .title {
    position: absolute;
    top: 0;
    left: 0;
    width: 50px;
    height: 32px;
    text-align: center;
    color: skyblue;
    font-size: 16px;
    white-space: nowrap;
    line-height: 30px;
    /* border: 1px solid black; */
}


.typeContentBox .firstType,
.regionContentBox .firstRegion,
.yearContentBox .firstYear,
.actorContentBox .firstActor {
    margin-left: 12px;
}
</style>