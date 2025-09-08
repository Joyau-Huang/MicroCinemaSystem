<script setup>
import { ref, onMounted, watch } from 'vue'
import { Upload } from '@element-plus/icons-vue'
import { 
  getBoxTurnoverDataService, 
  getUserIncrDataService, 
  getMovieCountDataService, 
  getOrderNumberDataService,
  provinceHallNumberService
} from '@/api/dataStat.js'
import * as echarts from 'echarts';
// 引入echart的china文件，自己下载的资源，必须在echarts之后引入
import chinaJson from '@/assets/map/json/china.json'
// 导入地图数据
import { useChinaMapConfig } from '@/stores'
const chinaMapConfig = useChinaMapConfig()
chinaMapConfig.setMapData('各地区影厅数量分布图')
// 高度控制
import { useHeightStore } from '@/stores';
const heightStore = useHeightStore()
// 引入echarts主题
// import macarons from '@/theme/macarons.js'
// 选择器
const timeOptions = ref(['昨日', '近七日', '近30日', '本周', '本月'])
const timeOptionSelect = ref('近七日')
const selectTime = ref({
  startTimeStr: '',
  endTimeStr: ''
})

// 更新 selectTime 的方法, deepseek
const updateSelectTime = () => {
  const today = new Date(); // 当前日期
  const startDate = new Date(today); // 开始日期
  const endDate = new Date(today); // 结束日期

  switch (timeOptionSelect.value) {
    case '昨日':
      startDate.setDate(today.getDate() - 1);
      endDate.setDate(today.getDate() - 1);
      break;
    case '近七日':
      startDate.setDate(today.getDate() - 6);
      break;
    case '近30日':
      startDate.setDate(today.getDate() - 29);
      break;
    case '本周':
      // 处理本周逻辑
      if (today.getDay() === 0) {
        // 如果是周日，本周的周一是 6 天前
        startDate.setDate(today.getDate() - 6);
      } else {
        // 否则，本周的周一是 today.getDate() - today.getDay() + 1
        startDate.setDate(today.getDate() - today.getDay() + 1);
      }
      break;
    case '本月':
      startDate.setDate(1); // 本月第一天
      break;
    default:
      break;
  }

  // 格式化日期为 YYYY-MM-DD
  const formatDate = (date) => {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
  };

  // 更新 selectTime
  selectTime.value = {
    startTimeStr: formatDate(startDate),
    endTimeStr: formatDate(endDate),
  };
};
// 获取包厢营业额数据
var boxTurnoverList
var boxDateList
const getBoxTurnoverData = async () => {
  let obj = {
    begin: selectTime.value.startTimeStr,
    end: selectTime.value.endTimeStr
  }
  const res = await getBoxTurnoverDataService(obj)
  if (res.code === 0) {
    boxDateList = res.data.dateList
    boxTurnoverList = res.data.turnoverList
  }
  // 只有在这个方法里面才能拿到数据
  // 初始化echart实例
  let incomeDom = document.getElementById('income')
  let incomeChart = echarts.init(incomeDom)
  // 添加配置
  let options = {
    title: {
      text: '包厢预定销售额统计',
      // subtext: 'Fake Data',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: [
      {
        type: 'category',
        data: boxDateList,
        axisTick: {
          alignWithLabel: true
        }
      }
    ],
    yAxis: [
      {
        type: 'value'
      }
    ],
    series: [
      {
        name: '营业额',
        type: 'bar',
        barWidth: '60%',
        data: boxTurnoverList,
      }
    ]
  }
  incomeChart.setOption(options)
}

// 获取各种订单数量统计，已支付
var boxOrderNumberList
var msOrderList
var snackOrderList
var orderDateList
const getOrderNumberData = async () => {
  let obj = {
    begin: selectTime.value.startTimeStr,
    end: selectTime.value.endTimeStr
  }
  // 发请求，拿数据
  const res = await getOrderNumberDataService(obj)
  if (res.code === 0) {
    orderDateList = res.data.dateList
    boxOrderNumberList = res.data.boxList
    snackOrderList = res.data.snackList
    msOrderList = res.data.msList
  }
  // 渲染
  let hallIncomeDom = document.getElementById('HallIncome')
  let hallIncomeChart = echarts.init(hallIncomeDom)
  let options = {
    tooltip: {
      trigger: 'item'
    },
    title: {
      text: '各订单数量统计',
      // subtext: 'Fake Data',
      left: 'center'
    },
    legend: {
      data: ['包厢订单', '零食订单', '会员订单'],
      top: 'center',
      right: '5',
      orient: 'vertical'
    },
    xAxis: {
      type: 'category',
      data: orderDateList
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        data: boxOrderNumberList,
        type: 'line',
        name: '包厢订单'
      },
      {
        data: snackOrderList,
        type: 'line',
        name: '零食订单'
      },
      {
        data: msOrderList,
        type: 'line',
        name: '会员订单'
      }
    ]
  }
  hallIncomeChart.setOption(options)
}

// 获取用户增量数据
var newUserList
var totalUserList
var userDateList
const getUserIncreaseData = async () => {
  let obj = {
    begin: selectTime.value.startTimeStr,
    end: selectTime.value.endTimeStr
  }
  const res = await getUserIncrDataService(obj)
  if (res.code === 0) {
    newUserList = res.data.newUserList
    totalUserList = res.data.totalUserList
    userDateList = res.data.dateList
  }
  // 渲染图表
  // 用户增量折线图
  let userIncreaseDom = document.getElementById('userIncrease')
  let userIncreaseChart = echarts.init(userIncreaseDom)
  let options = {
    tooltip: {
      trigger: 'item'
    },
    title: {
      text: '用户统计',
      // subtext: 'Fake Data',
      left: 'center'
    },
    legend: {
      data: ['用户总量', '新增用户'],
      top: 'center',
      right: '5',
      orient: 'vertical'
    },
    xAxis: {
      type: 'category',
      data: userDateList
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        data: totalUserList,
        type: 'line',
        name: '用户总量'
      },
      {
        data: newUserList,
        type: 'line',
        name: '新增用户'
      }
    ]
  }
  userIncreaseChart.setOption(options)
}


// 获取最热电影top10图
var movieNameList
var movieNumberList
const getMovieData = async () => {
  // 发送请求拿到数据
  let obj = {
    begin: selectTime.value.startTimeStr,
    end: selectTime.value.endTimeStr
  }
  const res = await getMovieCountDataService(obj)
  if (res.code === 0) {
    movieNameList = res.data.nameList
    movieNumberList = res.data.numberList
  }
  // 渲染图表
  let movieChart = echarts.init(document.getElementById('movieCount'))
  let options = {
    title: {
      text: '最热电影top10',
      // subtext: 'Fake Data',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow' // 鼠标悬停时显示阴影
      }
    },
    xAxis: {
      type: 'value', // 数值轴
      name: '销量'
    },
    yAxis: {
      type: 'category', // 类目轴
      data: movieNameList, // Y 轴数据（产品名称）
      inverse: true // 将数据从上到下排序
    },
    series: [
      {
        name: '销量',
        type: 'bar', // 柱状图
        data: movieNumberList, // 系列数据（销量）
        itemStyle: {
          color: '#5470C6' // 柱状图颜色
        }
      }
    ]
  }
  movieChart.setOption(options)

}

// 获取各个省份当前可用的影厅数量图
var provinceHall = []
const getProvinceHall = async () => {
  // 发送请求获取数据
  const res = await provinceHallNumberService()
  if (res.code === 0) {
    provinceHall = res.data
  }
  // 设置数据
  chinaMapConfig.setMapData(provinceHall)
  // 渲染图表
  let chinaDom = document.getElementById('mapBox')
  let chinaChart = echarts.init(chinaDom)
  echarts.registerMap('china', chinaJson) //在给图表添加选项之前必须注册地图
  chinaChart.setOption(chinaMapConfig.mapOption)
}

// 监听 selectedRange 的变化
watch(timeOptionSelect, () => {
  updateSelectTime();
  // 重新渲染表格
  getBoxTurnoverData();
  getUserIncreaseData();
  getMovieData();
  getOrderNumberData();
});

onMounted(() => {
  updateSelectTime();
  getBoxTurnoverData();
  getUserIncreaseData();
  getMovieData();
  getOrderNumberData();
  getProvinceHall();
})

</script>

<template>
  <div style="width: 100%;background-color: #ebebeb;overflow: hidden;">
    <header>
      <div class="selector">
        <el-segmented v-model="timeOptionSelect" :options="timeOptions" style="margin-bottom: 1rem" size="large" />
        <div class="timeDesc">已选时间：{{ selectTime.startTimeStr }} 至 {{ selectTime.endTimeStr }}</div>
      </div>
      <div class="rightBox">
        <!-- <el-button type="primary" size="large" :icon="Upload">导出数据</el-button> -->
      </div>
    </header>
    <el-scrollbar :height="heightStore.height.dataStatisticHeight">
      <main style="width: 100%; background-color: #ebebeb;overflow: hidden;">
        <div class="row">
          <div class="dataContainer" style="margin-right: 10px;" id="income"></div>
          <div class="dataContainer" id="HallIncome"></div>
        </div>
        <div class="row">
          <div class="dataContainer" style="margin-right: 10px;" id="userIncrease"></div>
          <div class="dataContainer" id="movieCount"></div>
        </div>
        <!--第三行，地图-->
        <div class="rowMap">
          <div class="mapBox" id="mapBox"></div>
        </div>
      </main>
    </el-scrollbar>
  </div>
</template>

<style scoped>
/**地图相关 */
.mapBox {
  width: 100%;
  height: 800px;
  background-color: #fff;
  border-radius: 5px;
}

.row,
.rowMap {
  width: 100%;
  height: 600px;
  background-color: transparent;
  border-radius: 3px;
  display: flex;
  justify-content: space-between;
  margin-bottom: 30px;
}

.rowMap {
  height: 800px;
  margin-bottom: 10px;
}

.row .dataContainer {
  flex: 1;
  background-color: #fff;
  border-radius: inherit;
}

header {
  background-color: #fff;
  border-radius: 5px;
  width: 100%;
  height: 60px;
  display: flex;
  justify-content: space-between;
  padding-top: 10px;
  padding-left: 20px;
  padding-right: 50px;
  margin-bottom: 20px;
}

header .selector {
  display: flex;
  align-items: center;
}

.timeDesc {
  margin-left: 50px;
  /* border: 1px solid black; */
  height: 100%;
  line-height: 36px;
  font-size: 16px;
  color: #2e2d2d;
  font-style: italic;
}
</style>