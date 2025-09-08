<script setup>
import { ref, onMounted } from 'vue'
import { getLogsService, batchDeleteService } from '@/api/logService.js'
import { Refresh, Delete } from '@element-plus/icons-vue'
const logs = ref([])
const refreshLoading = ref(false)
// 日期范围选择器快速选择的官方配置
const shortcuts = [
  {
    text: '上周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: '上月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: '三个月前',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    },
  },
]
// 条件查询餐宿
const filterParmas = ref({
    role: '',
    name: '',
    type: '',
    dateRange: [],
    pageSize: 50,
    currentPage: 1
})
// 后续需要分页，这里暂时先不分页
const totalRecords = ref(0)
const getAllLogs = async() => {
    const res = await getLogsService(filterParmas.value)
    if(res.code === 0) {
        logs.value = res.data.data
        totalRecords.value = res.data.total
    }
}
// 提交查询
const submitQuery = () => {
    getAllLogs()
}
// 监听表格选中数据变化
const selectIds = ref([])
const handleSelectionChange = (rows) => {
    let ids = []
    for(let i = 0; i < rows.length ;i++){
        ids.push(rows[i].id)
    }
    selectIds.value = ids
    // console.log('表格选中数据变化 ', selectIds.value);
}
// 批量删除
const handleBatchDelete = () => {
    if(selectIds.value.length == 0) {
        ElMessage.info('请先选择要操作的数据')
        return;
    }
    ElMessageBox.confirm(
        '你确定要删除这些日志信息吗',
        '提示',
        {
            confirmButtonText: '确认',
            cancelButtonText: '取消',
            type: 'warning'
        }
    ).then(async() => {
        const res = await batchDeleteService(selectIds.value)
        if(res.code === 0) {
            ElMessage.success('删除成功')
            getAllLogs()
        }
    }).catch(() => {})
}
onMounted(() => {
    getAllLogs()
})

// 处理页码变化
const handleCurrentChange = () => {
    getAllLogs()
}
// 刷新数据
const refreshLog = () => {
    refreshLoading.value = true
    setTimeout(function() {
        getAllLogs()
        refreshLoading.value = false
        ElMessage.success('获取日志成功')
    }, 1500)
}
</script>

<template>
<div style="width: 100%; height: 100%; background-color: #fff;">
    <header style="padding: 15px 20px; height: 60px;">
        <div style="display: flex; justify-content: flex-start;">
            <!-- 根据角色，姓名，操作类型，时间进行查询 -->
            <el-form :model="filterParmas" inline="true">
                <el-form-item label="角色"> 
                    <el-select v-model="filterParmas.role" style="width: 140px;" clearable>
                        <el-option label="影厅管理员" value="2"></el-option>
                        <el-option label="普通员工" value="3"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="姓名">
                    <el-input v-model="filterParmas.name" clearable style="width: 200px;"></el-input>
                </el-form-item>
                <el-form-item label="操作类型">
                    <el-select v-model="filterParmas.type" style="width: 140px;" clearable>
                        <el-option label="新增" value="新增"></el-option>
                        <el-option label="修改" value="修改"></el-option>
                        <el-option label="删除" value="删除"></el-option>
                        <el-option label="接单" value="接单"></el-option>
                        <el-option label="拒单" value="拒单"></el-option>
                        <el-option label="完成" value="完成"></el-option>
                    </el-select>
                </el-form-item>
                <el-form-item label="操作时间">
                    <el-date-picker
                    clearable
                    value-format="x"
        v-model="filterParmas.dateRange"
        type="daterange"
        unlink-panels
        range-separator="到"
        start-placeholder="开始日期"
        end-placeholder="结束日期"
        :shortcuts="shortcuts"
      />
                </el-form-item>
            </el-form>
            <div>
                <el-button type="primary" @click="submitQuery">查询</el-button>
            </div>
            <div style="margin-left: 200px; transform: translateY(-5px);">
                <el-button type="danger" size="large" :icon="Delete" circle @click="handleBatchDelete"></el-button>
                <el-button type="success" size="large" :icon="Refresh" :loading="refreshLoading" circle @click="refreshLog"></el-button>
            </div>
        </div>
    </header>
    <el-scrollbar height="780">
   <div style="padding: 20px 20px; margin-top: 20px;">
    <el-table :data="logs" row-key="id"  @selection-change="handleSelectionChange" style="font-size: 17px;" v-if="logs.length > 0">
        <!-- <el-table-column type="index" width="60" label="编号"></el-table-column> -->
        <el-table-column type="selection" width="60" label="编号"></el-table-column>
        <el-table-column label="所属模块" prop="module"></el-table-column>
        <el-table-column label="操作人id" prop="userId"></el-table-column>
        <el-table-column label="操作人角色" prop="userRole">
            <template #default="scope">
                {{ scope.row.userRole == 2 ? '影厅管理员' : '普通员工' }}
            </template>
        </el-table-column>
        <el-table-column label="姓名" prop="name"></el-table-column>
        <el-table-column label="操作类型" prop="type"></el-table-column>
        <el-table-column label="描述" prop="remark"></el-table-column>
        <el-table-column label="操作时间" prop="time"></el-table-column>
    </el-table>
    <el-empty v-else description="暂无日志信息"></el-empty>
   </div>
   <div style="margin-top: 30px; margin-left: 30px;">
    <el-pagination  
        @current-change="handleCurrentChange"
        v-model:page-size="filterParmas.pageSize"
        v-model:current-page="filterParmas.currentPage"
        :pager-count="11"
        background
        layout="prev, pager, next" 
      :total="totalRecords" />
   </div>
</el-scrollbar>
</div>
</template>

<style scoped>

</style>