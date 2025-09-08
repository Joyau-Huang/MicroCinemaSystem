<script setup>
import { Download, Upload, Delete, Plus } from '@element-plus/icons-vue';
import axios from 'axios'
import {
  getMovieListService,
  getAllPartnerService,
  deleteSingleMovieService,
  deleteMovieBatchService,
  exportAllDataToExcelService,
  testDownloadService,
  batchImportMovieService,
  exportSelectedMovieData
} from '@/api/movieService';
import { ref, onMounted } from 'vue'
import TypeSelector from './components/TypeSelector.vue'
import { useCopyMovieInfoStore } from '@/stores';
import RegionSelector from './components/RegionSelector.vue'
import PartnerSelector from './components/PartnerSelector.vue'
import { useRouter } from 'vue-router'
import { nextTick } from 'vue'
// import { ElLoading } from 'element-plus' 添加loading服务
const router = useRouter()
const cmis = useCopyMovieInfoStore()
// 全屏loading
const fullscreenLoading = ref(false)
// 报表上传,代码由deepseek生成
const reportUploadRef = ref(null)
const beforeUpload = (file) => {
  const isExcel = file.type === 'application/vnd.ms-excel' || file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet';
  if (!isExcel) {
    ElMessage.error('只能上传 Excel 文件');
    return false;
  }
  return true;
};
// 自定义上传
import request from '@/utils/request.js'
const customUpload = async (options) => {
  const formData = new FormData();
  formData.append('file', options.file);
  try {
    fullscreenLoading.value = true
    const response = await request.post('/admin/movie/batchImport', formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    });
    fullscreenLoading.value = false
    ElNotification({
      title: '操作成功',
      message: '数据导入成功',
      type: 'success'
    })
    getMovieList()
  } catch (error) {
    fullscreenLoading.value = false
    ElMessage.error('文件上传失败');
  }
};
// 高度控制
import { useHeightStore } from '@/stores';
import { ElNotification } from 'element-plus';
const heightStore = useHeightStore()
// 弹窗开关
const dialogVisible = ref(false)
// 查询条件,注意分页的默认值需要与分页条上绑定的默认值一致
const queryData = ref({
  name: '',
  director: '',
  typeId: '',
  partnerId: '',
  pageSize: 20,
  currentPage: 1
})
// 表格数据
const movieListTotal = ref(0)  // 总记录数
const movieList = ref([])
// 从后台拉取数据
const getMovieList = async () => {
  fullscreenLoading.value = true
  const res = await getMovieListService(queryData.value).then(res => {
    if (res.code === 0) {
      movieListTotal.value = res.data.total
      movieList.value = res.data.data
    }
    fullscreenLoading.value = false
  }).catch(err => { fullscreenLoading.value = false })
  setTimeout(() => {
    fullscreenLoading.value = false
  }, 100)
  // 把筛选条件页也查询出来
  const parternsResponse = await getAllPartnerService()
  if (parternsResponse.code === 0) {
    let data = parternsResponse.data
    let parternFilterBuilder = []   // 构造过滤条件数组
    parternFilterBuilder.length = data.length
    for (let i = 0; i < data.length; i++) {
      let obj = { text: '', value: '' }  // 每一条过滤条件
      obj.text = data[i].name
      obj.value = data[i].name
      parternFilterBuilder[i] = obj
    }
    parternFilterReceive.value = parternFilterBuilder
  }
}
// 跳转页面时，需要先把当前的查询参数保存起来，返回时，回显查询参数，并重新发起请求,这里进行封装
const saveQueryParams = (obj) => {
  cmis.setQueryParams(obj)
}

// 分页条size变化
const handleSizeChange = (size) => {
  queryData.value.pageSize = size
  getMovieList()
}
// 当前页变化
const handleCurrentChange = (current) => {
  queryData.value.currentPage = current
  getMovieList()
}
// 合作方的筛选数据
const parternFilterReceive = ref()
// 过滤合作方
const filterPartner = (value, row) => {
  return row.partner === value
}
onMounted(() => {
  // 判断cmis中是否存在查询条件
  if (cmis.queryParams) {
    queryData.value = cmis.queryParams
  }
  // 直接拉取数据
  getMovieList()
})
// 添加资源
const handleAddMovie = () => {
  // 先保存当前查询参数
  saveQueryParams(queryData.value)
  router.push('/movie/add')
}
// 表格选择的数据变化
const selectionRowCount = ref(0)  // 当前选中的行数
const selectionIds = ref([])   // 当前选中数据的id数组
const handleSelectionChange = (data) => {
  // 参数data是一个数组，能够拿到选中行的所有数据
  selectionRowCount.value = data.length
  // console.log('选中数据', data);
  // 每次触发改变都是获得一个新数组
  selectionIds.value = []
  for (let i = 0; i < data.length; i++) {
    selectionIds.value.push(data[i].id)
  }

  // console.log('获取到id集合：', selectionIds.value);
}
// 点击查询按钮，查询数据
const onQuery = () => {
  getMovieList()
}
// 重置查询条件
const handleReset = () => {
  queryData.value.name = ''
  queryData.value.director = ''
  queryData.value.typeId = '',
    queryData.value.partnerId = ''
  // 分页数据不能清空
  getMovieList()
}

// 点击查看详情
const handleClickDetail = (scope) => {
  // 先保存当前查询参数
  saveQueryParams(queryData.value)
  router.push({
    path: '/movie/update',
    query: {
      movieId: scope.row.id
    }
  })
}

// 点击导出数据
const handleClickExport = () => {
  dialogVisible.value = true
}
// 导出全部数据
const exportAllData = () => {
  exportAllDataToExcelService().then(res => {
    if (res.status === 200) {
      const defaultName = "电影信息表.xls"
      const filename = res.headers?.['content-disposition'] ? res.headers['content-disposition'].substring(20) : defaultName
      if ('download' in document.createElement('a')) {
        const blob = new Blob([res.data])
        const link = document.createElement('a')
        const url = URL.createObjectURL(blob)
        link.href = url
        link.download = filename
        link.click()
        URL.revokeObjectURL(url)
      } else {
        navigator.msSaveBlob(blob, filename)
      }
      dialogVisible.value = false
      ElNotification({
        title: '操作成功',
        message: '数据导出中，请稍后',
        type: 'success',
      })
    } else {
      dialogVisible.value = false
      ElMessage.error('文件导出失败，请重试')
    }
  })
}

// 导出选中的数据
const exposeSelectionData = () => {
  if (selectionRowCount.value === 0) {
    ElMessage.error('当前没有选中的数据')
    return;
  }
  exportSelectedMovieData(selectionIds.value).then(res => {
    if (res.status === 200) {
      const defaultName = "电影信息表.xls"
      const filename = res.headers?.['content-disposition'] ? res.headers['content-disposition'].substring(20) : defaultName
      if ('download' in document.createElement('a')) {
        const blob = new Blob([res.data])
        const link = document.createElement('a')
        const url = URL.createObjectURL(blob)
        link.href = url
        link.download = filename
        link.click()
        URL.revokeObjectURL(url)
        dialogVisible.value = false
        ElNotification({
          title: '操作成功',
          message: '数据导出中，请稍后',
          type: 'success',
        })
      } else {
        navigator.msSaveBlob(blob, filename)
      }
    } else {
      dialogVisible.value = false
      ElMessage.error('数据导出失败')
    }
  })
}

// 下架一部影片
const handleDeleteOne = (row) => {
  ElMessageBox.confirm(
    '该操作不可逆，你确定要删除吗？',
    '警告',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    // 删除逻辑
    const res = await deleteSingleMovieService(row.id)
    if (res.code === 0) {
      // 刷新页面
      getMovieList()
      // 弹出提示
      ElMessage({
        type: 'success',
        message: '删除成功',
      })
    }
  }).catch(() => { })
}
// 批量删除
const handleDeleteBatch = () => {
  // 判断是否有选中的数据
  if (selectionRowCount.value === 0) {
    ElMessage.warning('当前无选中的数据')
    return;
  }
  // 提示
  ElMessageBox.confirm(
    '该操作不可逆，是否继续删除',
    '警告',
    {
      confirmButtonText: '是',
      cancelButtonText: '否',
      type: 'warning',
    }
  ).then(async () => {
    // 拿到选中的所有数据的id,发送请求    
    const res = await deleteMovieBatchService(selectionIds.value)
    if (res.code === 0) {
      // 更新数据
      getMovieList()
      // 给提示
      ElMessage({
        type: 'success',
        message: '删除成功',
      })
    }
  }).catch(() => { })
}
</script>

<template>
  <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
    <div class="header">
      <div class="queryArea">
        <el-form :inline="true" :model="queryData" class="demo-form-inline" style="padding-top: 15px;">
          <div style="margin-top: 25px;">
            <el-form-item label="名称">
              <el-input v-model="queryData.name" placeholder="" clearable />
            </el-form-item>
            <el-form-item label="导演" style="margin-left: 200px;">
              <el-input v-model="queryData.director" placeholder="" clearable />
            </el-form-item>
            <el-form-item>
              <el-button type="success" style="margin-left: 5px;" @click="handleReset">重置</el-button>
            </el-form-item>
          </div>
          <div>
            <el-form-item label="类型">
              <TypeSelector v-model="queryData.typeId" :isDisabled="false"></TypeSelector>
            </el-form-item>
            <el-form-item label="合作方" style="margin-left: 190px;">
              <PartnerSelector v-model="queryData.partnerId" :isDisabled="false" style="width: 200px;">
              </PartnerSelector>
            </el-form-item>
            <el-form-item style="margin-left: 100px;">
              <el-button type="primary" @click="onQuery">查询</el-button>
            </el-form-item>
          </div>
        </el-form>
      </div>
      <div class="btnGroupArea">
        <el-tooltip content="导入数据" effect="dark" placement="top-start">
          <el-upload class="upload-demo" style="margin-right: 10px; padding-top: 0px;" :before-upload="beforeUpload"
            :limit="1" :show-file-list="false" accept=".xlsx, .xls" :http-request="customUpload">
            <el-button size="large" type="success" circle :icon="Download"></el-button>
            <template #tip>
              <!-- <div class="el-upload__tip">
                jpg/png files with a size less than 500KB.
              </div> -->
            </template>
          </el-upload>
        </el-tooltip>
        <el-tooltip content="导出数据" effect="dark" placement="top-end">
          <el-button size="large" type="success" circle :icon="Upload" @click="handleClickExport"></el-button>
        </el-tooltip>
        <el-tooltip content="批量删除" effect="dark" placement="top">
          <el-button size="large" type="danger" circle :icon="Delete" @click="handleDeleteBatch"></el-button>
        </el-tooltip>
        <el-button size="large" type="primary" :icon="Plus" @click="handleAddMovie">添加资源</el-button>
      </div>
    </div>
    <!-- 分割线 -->
    <el-divider>

    </el-divider>
    <!-- 内容区域 -->
    <el-scrollbar :height="heightStore.height.movieResourceContentHeight">
      <div class="content">
        <el-scrollbar height="595">
          <div class="tableArea">
            <el-table :data="movieList" row-key="id" @selection-change="handleSelectionChange"
              :default-sort="{ prop: 'score', order: 'descending' }" v-if="movieList.length > 0" class="loading-target"
              v-loading.fullscreen.lock="fullscreenLoading" style="font-size: 16px;">
              <el-table-column type="selection" width="55" />
              <el-table-column label="名称" prop="name" width="200" show-overflow-tooltip></el-table-column>
              <el-table-column label="类型" prop="type" width="90">
                <template #default="scope">
                  <el-tag type="primary" size="large">{{ scope.row.type || '无' }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="导演" prop="director" width="160" show-overflow-tooltip></el-table-column>
              <el-table-column label="主演" prop="actor" width="220" show-overflow-tooltip></el-table-column>
              <el-table-column label="地区" prop="region" width="140">
                <template #default="scope">
                  <el-tag type="warning" size="large">{{ scope.row.region || '未知' }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="官方评分" prop="score" width="120" sortable></el-table-column>
              <el-table-column label="发行年份" prop="releaseTime" width="160" show-overflow-tooltip></el-table-column>
              <el-table-column label="合作方" prop="partner" width="160" :filters="parternFilterReceive"
                :filter-method="filterPartner" filter-placement="top-start">
                <template #default="scope">
                  <el-tag type="success" size="large">{{ scope.row.partner || '暂无信息' }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="观众评分" prop="star" width="120"></el-table-column>
              <el-table-column label="操作" align="center" width="240">
                <template #default="scope">
                  <div>
                    <el-button text type="primary" @click="handleClickDetail(scope)">详情</el-button>
                    <el-divider direction="vertical" />
                    <el-button text type="danger" @click="handleDeleteOne(scope.row)">下架</el-button>
                  </div>
                </template>
              </el-table-column>
            </el-table>
            <el-empty v-else description="暂无数据" />
          </div>
        </el-scrollbar>
        <div class="pageNavigation">
          <!-- 这个分页条不能设置每页的数据 -->
          <el-pagination background layout="total, sizes, prev, pager, next, jumper" size="large"
            :default-page-size="20" :total="movieListTotal" v-model:page-size="queryData.pageSize"
            v-model:current-page="queryData.currentPage" @size-change="handleSizeChange"
            @current-change="handleCurrentChange" :pager-count="11" />
        </div>
      </div>
    </el-scrollbar>

    <!-- 弹窗组件 -->
    <el-dialog v-model="dialogVisible" title="" width="500">
      <div
        style="padding-top: 10px; width: 100%; height: 120px;display: flex; flex-direction: column; justify-content: space-between;">
        <div style="width: 100%; height: 100%; display: flex; justify-content: space-between; margin-top: 30px;">
          <el-button type="success" size="large" style="margin-left: 70px;"
            @click="exposeSelectionData">导出选中数据</el-button>
          <el-button type="primary" size="large" style="margin-right: 70px;" @click="exportAllData">导出全部数据</el-button>
        </div>
        <div style="width: 100%;display: flex; justify-content: center;">
          <!-- 进度条 -->
          <!-- <el-progress type="circle" :percentage="25" /> -->
        </div>
      </div>
      <!-- <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="dialogVisible = false">
            Confirm
          </el-button>
        </div>
      </template> -->
    </el-dialog>

  </div>
</template>

<style scoped>
* {
  user-select: none;
}

:deep(.el-tag) {
  font-size: 15px;
}

/**elementPlus的输入框样式 */
.demo-form-inline .el-input {
  --el-input-width: 300px;
  /* --el-input-height: 40px; */
  --el-input-height: 40px;
  font-size: 16px;
}

.demo-form-inline .el-select {
  --el-select-width: 300px;
  --el-select-height: 40px;
  font-size: 16px;
}

:deep(.demo-form-inline .el-input) {
  --el-input-width: 300px;
  /* --el-input-height: 40px; */
  --el-input-height: 35px;
  font-size: 16px;
}

.header {
  width: 100%;
  height: 100px;
  /* background-color: aqua; */
  border-radius: 6px;
  display: flex;
  margin-bottom: 10px;
}

.header .queryArea {
  /* background-color: pink; */
  border-radius: inherit;
  flex: 5;
  margin-right: 10px;
  display: flex;
  align-items: center;
  padding-left: 100px;
}

.header .btnGroupArea {
  /* background-color: palegreen; */
  border-radius: inherit;
  flex: 1;
  display: flex;
  justify-content: flex-end;
  padding-right: 30px;
  align-items: center;
}

/**elementPlus的输入框样式 */
/* .demo-form-inline .el-input {
  --el-input-width: 200px;
  --el-input-height: 30px;
}

.demo-form-inline .el-select {
  --el-select-width: 200px;
  --el-select-height: 30px;
} */

/**内容区域 */
.content {
  position: relative;
  margin-top: 30px;
  height: 900px;
}

.pageNavigation {
  position: absolute;
  top: 620px;
  right: 20px;
  /* float: right;
  margin-top: 50px;
  margin-right: 50px;
  margin-bottom: 50px; */
}

.tableArea {
  width: 100%;
  height: 595px;
  /* background-color: pink; */
}
</style>