<script setup>



// 该页面已弃用




import { ref, onMounted } from 'vue'
// 高度控制
import { useHeightStore } from '@/stores';
const heightStore = useHeightStore()
// 引入echarts,局部注册
import * as echarts from 'echarts';
// 引入echart的china文件，自己下载的资源，必须在echarts之后引入
import chinaJson from '@/assets/map/json/china.json'
// 导入地图数据
import { useChinaMapConfig } from '@/stores'
const chinaMapConfig = useChinaMapConfig()
chinaMapConfig.setMapData('各地区影厅数量分布图')
onMounted(() => {
  let chinaDom = document.getElementById('mapBox')
  let chinaChart = echarts.init(chinaDom)
  echarts.registerMap('china', chinaJson) //在给图表添加选项之前必须注册地图
  chinaChart.setOption(chinaMapConfig.mapOption)
}) 
</script>

<template>
 <el-scrollbar :height="heightStore.height.employeeContentHeight">
  <div style="width: 100%; height: 100%; background-color: #ebebeb; overflow: hidden;">
    <div class="mapBox" id="mapBox">

    </div>
  </div>
 </el-scrollbar>
</template>

<style scoped>
.mapBox {
  width: 100%;
  height: 800px;
  background-color: #fff;
  border-radius: 5px;
}
</style>