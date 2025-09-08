<script setup>
import { ref, onMounted } from 'vue'
import { Back, Plus, Search } from '@element-plus/icons-vue'
import { useHeightStore } from '@/stores';
import { useRouter } from 'vue-router'
import {
    getAllCinemaService,
    getCinemaListByConditionService,
    closeShopService,
} from '@/api/cinemaService';
const router = useRouter()
const heightStore = useHeightStore()
const queryData = ref({
    city: '',
    status: ''
})
// 表格数据
const cinemaList = ref([
    { id: 1, city: '南昌市', pic: '', address: '南昌市青山湖区解放东路万达广场二楼404', latitude: '88.999', longitude: '34.23333', status: '营业中' },
])
// 查询全部影厅数据
const getCinemaList = async () => {
    const res = await getAllCinemaService()
    if (res.code === 0) {
        cinemaList.value = res.data
    }
}
onMounted(() => {
    getCinemaList()
})
// 条件搜索
const queryByCondition = async () => {
    const res = await getCinemaListByConditionService(queryData.value)
    if (res.code === 0) {
        cinemaList.value = res.data
    }
}
// 点击查询
const handleClickSearch = () => {
    queryByCondition()
}
// 清空查询条件
const handleClickClear = () => {
    queryData.value.city = '',
        queryData.value.status = ''
    getCinemaList()
}
// 点击新增影厅
const handleClickAddCinema = () => {
    router.push('/cinema/add')
}
// 关店
const handleCloseShop = async (row) => {
    const res = await closeShopService(row.id, 0)
    if (res.code === 0) {
        // 提醒
        ElNotification({
            title: '操作成功',
            message: '店铺已关闭',
            type: 'warning'
        })
        // 刷新
        getCinemaList()
    }
}
// 恢复营业
const handleOpenShop = async (row) => {
    const res = await closeShopService(row.id, 1)
    if(res.code === 0) {
         // 提醒
         ElNotification({
            title: '操作成功',
            message: '店铺已恢复营业',
            type: 'success'
        })
        // 刷新
        getCinemaList()
    }
}
// 编辑影厅信息
const handleClickEdit = (data) => {
    router.push({
        path: '/cinema/update',
        query: {
            id: data.id
        }
    })
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
        </header>
        <el-divider></el-divider>
        <el-scrollbar :height="heightStore.height.cinemaDetailHeight">
            <div class="content">
                <div class="componentBox">
                    <div class="queryArea">
                        <el-form :inline="true" :model="queryData" class="demo-form-inline">
                            <el-form-item label="所在城市">
                                <el-input v-model="queryData.city" size="large" clearable></el-input>
                            </el-form-item>
                            <el-form-item label="营业状态">
                                <el-select size="large" v-model="queryData.status" clearable>
                                    <el-option label="营业中" value="1"></el-option>
                                    <el-option label="关店中" value="0"></el-option>
                                </el-select>
                            </el-form-item>
                            <el-form-item>
                                <el-button type="primary" size="large" :icon="Search"
                                    @click="handleClickSearch">搜索</el-button>
                            </el-form-item>
                        </el-form>
                    </div>
                    <div class="operationArea">
                        <el-tooltip content="新增影厅" placement="top">
                            <el-button type="primary" circle :icon="Plus" @click="handleClickAddCinema"></el-button>
                        </el-tooltip>
                    </div>
                </div>
                <el-table :data="cinemaList" row-key="id" style="margin-top: 20px;font-size: 16px;" v-if="cinemaList.length > 0">
                    <el-table-column type="index" label="编号" width="60" />
                    <el-table-column label="所属城市" prop="city">
                        <template #default="scope">
                            <el-tag type="warning">{{ scope.row.city }}</el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column label="管理员" min-width="100">
                        <template #default="scope">
                            {{ scope.row.adminName || '未分配' }}
                        </template>
                    </el-table-column>
                    <el-table-column label="包厢数量" prop="boxNumber">
                        <template #default="scope">
                            <el-tag type="primary">{{ scope.row.boxNumber }}</el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column label="详细地址" prop="address" width="480"></el-table-column>
                    <el-table-column label="开张时间" prop="createTime" width="150">
                        <template #default="scope">
                            {{ scope.row.createTime ? scope.row.createTime : '关店中' }}
                        </template>
                    </el-table-column>
                    <el-table-column label="状态" prop="status">
                        <template #default="scope">
                            <div style="width: 20px; height: 20px; position: relative;" v-if="scope.row.status === 0">
                                <div class="circle0">
                                    <div class="buttom"></div>
                                    <div class="redian1"></div>
                                    <div class="redian2"></div>
                                    <div class="redian3"></div>
                                </div>
                            </div>
                            <div style="width: 20px; height: 20px; position: relative;" v-else>
                                <div class="circle1">
                                    <div class="buttom"></div>
                                    <div class="redian1"></div>
                                    <div class="redian2"></div>
                                    <div class="redian3"></div>
                                </div>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column label="月租金" prop="rent">
                        <template #default="scope">
                            <el-tag type="info" style="color:red;">{{ scope.row.rent }}</el-tag>
                        </template>
                    </el-table-column>
                    <!-- <el-table-column label="纬度" prop="latitude"></el-table-column>
                    <el-table-column label="经度" prop="longitude"></el-table-column> -->
                    <el-table-column label="操作" width="150" align="center">
                        <template #default="scope">
                            <div style="display: flex;justify-content: space-between;">
                                <el-button type="primary" @click="handleClickEdit(scope.row)">编辑</el-button>
                                <el-divider direction="vertical" />
                                <el-button type="danger" @click="handleCloseShop(scope.row)" v-if="scope.row.status === 1">关店</el-button>
                                <el-button type="success" @click="handleOpenShop(scope.row)" v-else>恢复</el-button>
                            </div>
                        </template>
                    </el-table-column>
                </el-table>
                <el-empty v-else :image-size="250">
                    <el-button type="info" plain @click="handleClickClear">清空查询条件，重新拉取数据</el-button>
                </el-empty>
            </div>
        </el-scrollbar>
    </div>
</template>

<style scoped>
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
    50% {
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

.city div.redian2 {
    animation-delay: 0.4s;
}

.city div.redian3 {
    animation-delay: 0.8s;
}

/**elementPlus的输入框样式 */
.demo-form-inline .el-input {
    --el-input-width: 250px;
    /* --el-input-height: 40px; */
}

.demo-form-inline .el-select {
    --el-select-width: 220px;
    /* --el-select-height: 40px; */
}

.header {
    width: 100%;
    height: 30px;
    margin-bottom: 20px;
    display: flex;
    justify-content: flex-start;
    padding-left: 10px;
    /* line-height: 30px; */
    padding-top: 5px;
}

.content {
    width: 100%;
    min-height: 960px;
    background-color: #fff;
    border-radius: 3px;
    padding-left: 30px;
    padding-right: 30px;
}

.content .componentBox {
    width: 100%;
    height: 50px;
    /* border: 1px solid red; */
    display: flex;
    justify-content: space-between;
    margin-top: 5px;
}

.componentBox .queryArea {
    flex: 5;
    padding-left: 15px;
    /* border: 1px solid purple; */
}

.componentBox .operationArea {
    flex: 1;
    display: flex;
    padding-right: 10px;
    justify-content: end;
    /* border: 1px solid green; */
}
</style>