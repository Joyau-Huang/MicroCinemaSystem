// 中国地图的配置项抽离到这个文件中
import { defineStore } from "pinia";
import { ref } from 'vue'
export const useChinaMapConfig = defineStore('chinaMapConfig', () => {
    const mapTitle = ref('各地区可用影厅数量分布图')  // 图表标题
    const mapName = ref('china')  // 先写着，不知道有啥用
    const mapData = ref()
    // 修改数据
    const setMapData = (data) => {
        mapData.value = data
        // 修改配置项中的数据
        mapOption.value.series[0].data = mapData.value
    }
    // 配置项
    const mapOption = ref({
        title: {
            text: mapTitle.value,
            x: 'center',
            top: 30,
            link: 'http://localhost:5173/cinema/detail',
            target: 'self',
            textStyle: {
              fontSize: 24
            },
          },
          tooltip: {
            trigger: 'item',
            formatter: function (params) {
              console.log('chinaMap', params);
              
              var toolTiphtml = ''
              if (isNaN(params.value)) {
                // 如果数据是空的，格式如下
                toolTiphtml = params.name + '  ' +  '暂无数据'
              } else {
                // 数据不是空的，格式如下
                toolTiphtml = params.name + '影厅数量:  ' + params.value + '家'
              }
              //console.log(toolTiphtml)                        
              return toolTiphtml;
            }
          },
          // 工具栏，一个下载按钮
          toolbox: {
            feature: {
              saveAsImage: {},
            }
          },
          // 颜色值映射
          visualMap: {
            show: true,
            left: 150,
            top: 600,
            seriesIndex: [0],
            // 映射类型
            type: 'piecewise',
            // 范围映射，min + max ,color可以使用RGB和十六进制
            pieces: [
              { min: 11, color: 'rgb(254,57,101)' },
              { min: 6, max: 10, color: 'rgb(252,157,154)' },
              { min: 2, max: 5, color: 'rgb(249,205,173)' },
              { min: 1, max: 1, color: 'rgb(200,200,169)' },
              // { min: 0, max: 0, color: 'rgb(131,175,155)' },
            ],
            textStyle: {
              color: '#000000'
            }
          },
          geo: {
            show: true,
            map: mapName.value,
            label: {
              normal: {
                show: true,
                fontSize: 12,
              },
              emphasis: {
                show: false,
                focus: 'none',
              }
            },
            roam: false,
            itemStyle: {
              normal: {
                areaColor: '#FFFFFF',
                borderColor: '#666666',
              },
              emphasis: {
                areaColor: '#0099CC',
              }
            }
          },
          series: [
            {
              type: 'map',
              map: mapName.value,
              geoIndex: 0,
              animation: false,
              data: mapData.value
            },
          ]
    })
    return {
        mapData,
        setMapData,
        mapOption,
    }
},{ persist: true })