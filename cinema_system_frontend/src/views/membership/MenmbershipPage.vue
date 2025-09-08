<script setup>
import { ref, onMounted } from 'vue'
import { Plus } from '@element-plus/icons-vue'
import {
    getMembershipDataService,
    updateMembershipInfo,
    addMembershipInfo,
    membershipIdUesdService,
    deleteMsService
} from '@/api/membershipService.js'
import { ElMessage } from 'element-plus'
// 表单校验规则
const editFormRef = ref(null)
// 新增或编辑的标识
const isEdit = ref(true)
const rules = ref({
    name: [
        { required: true, message: '不能为空', trigger: 'blur' }
    ],
    price: [
        { required: true, message: '不能为空', trigger: 'change' }
    ],
    discount: [
        { required: true, message: '不能为空', trigger: 'change' }
    ],
    period: [
        { required: true, message: '不能为空', trigger: 'change' }
    ],
    prefix: [
        { required: true, message: '不能为空', trigger: 'blur' }
    ]
})
// 弹窗
const dialogVisible = ref(false)
// 拉取会员信息列表
const msList = ref([])
const getMemberShipList = async () => {
    const res = await getMembershipDataService()
    if (res.code === 0) {
        msList.value = res.data
    }
}
onMounted(() => {
    getMemberShipList()
})
// 修改表单
const editFormdata = ref({
    id: '',
    name: '',
    price: '',
    discount: '',
    description: '',
    period: '',
    prefix: '',
    type: ''
})
// 编辑
const handleClickEdit = (row) => {
    console.log(row);

    dialogVisible.value = true
    isEdit.value = true
    editFormdata.value = row
}
const updateInfo = () => {
    // 校验
    editFormRef.value.validate().then(async (result) => {
        const res = await updateMembershipInfo(editFormdata.value)
        if (res.code === 0) {
            ElMessage.success('修改成功')
        }
        dialogVisible.value = false
    }).catch(() => {
        console.log('数据校验失败');
    })
}
// 新增
const handleClickAdd = () => {
    dialogVisible.value = true
    isEdit.value = false
    editFormdata.value = {}
}
const addMembership = () => {
    editFormRef.value.validate().then(async (result) => {
        const res = await addMembershipInfo(editFormdata.value)
        if (res.code === 0) {
            ElMessage.success('新增成功')
            // 刷新列表
            getMemberShipList()
        }
        dialogVisible.value = false
    }).catch(() => { })
}
// 点击删除
const handleClickDelete = async (id) => {
    // 先查询当前会员有没有人在使用
    const res = await membershipIdUesdService(id)
    if (res.code === 0) {
        if (res.data) {  // 后端返回boolean类型，false表示无人使用
            ElNotification({
                title: '删除失败',
                message: '只有当前无人使用的会员可以被删除',
                type: 'warning',
            })
            return;
        } else {
            // 无人使用
            // 直接删除
            const result = await deleteMsService(id)
            if(result.code === 0) {
                ElMessage.success('删除成功')
            }
            // 刷新列表
            getMemberShipList()
        }
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
        <header class="header">
            <div class="headerBox">
                <el-button :icon="Plus" type="primary" size="large" style="transform: translateY(5px);"
                    @click="handleClickAdd">新增会员类型</el-button>
            </div>
        </header>
        <el-scrollbar height="770">
            <section class="sectionBox">
                <el-table :data="msList" stripe style="width: 100%; font-size: 16px;" v-if="msList.length > 0">
                    <el-table-column type="index" width="70" />
                    <el-table-column prop="name" label="会员名称" min-width="180" />
                    <el-table-column label="会员类型">
                        <template #default="scope">
                            <span v-if="scope.row.type === 1">
                                <el-tag type="warning" size="large">零食会员</el-tag>
                            </span>
                            <span v-else-if="scope.row.type === 2">
                                <el-tag type="primary" size="large">电影会员</el-tag>
                            </span>
                            <span v-else>
                                <el-tag type="success" size="large">联合会员</el-tag>
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="price" label="会员价格" />
                    <el-table-column prop="discount" label="会员折扣" />
                    <el-table-column prop="description" label="详细描述" min-width="200" />
                    <el-table-column prop="prefix" label="会员号前缀" min-width="120" />
                    <el-table-column prop="period" label="周期" />
                    <el-table-column fixed="right" label="操作" min-width="120">
                        <template #default="scope">
                            <el-button type="primary" @click="handleClickEdit(scope.row)">
                                编辑
                            </el-button>
                            <el-button type="danger" @click="handleClickDelete(scope.row.id)">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
                <el-empty :image-size="200" decription="暂无数据" v-else />

                <!-- 弹窗组件 -->
                <el-dialog v-model="dialogVisible" title="操作" width="650" draggable>
                    <div style="width: 100%; min-height: 420px; padding: 10px 15px;">
                        <el-form label-position="top" style="font-size: 16px;" :model="editFormdata" :rules="rules"
                            ref="editFormRef">
                            <!-- 第一行 -->
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="会员名称" prop="name">
                                    <el-input v-model="editFormdata.name"
                                        style="width: 250px; height: 38px;"></el-input>
                                </el-form-item>
                                <!-- 会员类型设置成无法修改，否则需要使用下拉框，label与value不一致，导致数据回显复杂 -->
                                <el-form-item label="会员类型" prop="type">
                                    <div v-if="!isEdit">
                                        <el-select v-model="editFormdata.type" size="large" style="width: 250px">
                                            <el-option label="零食会员" value="1" />
                                            <el-option label="影视会员" value="2" />
                                            <el-option label="联合会员" value="3" />
                                        </el-select>
                                    </div>
                                    <div style="margin-right: 160px;" v-else>
                                        <el-tag type="primary" size="large" v-if="editFormdata.type === 1">零食会员</el-tag>
                                        <el-tag type="primary" size="large"
                                            v-else-if="editFormdata.type === 2">影视会员</el-tag>
                                        <el-tag type="primary" size="large" v-else>联合会员</el-tag>
                                    </div>
                                </el-form-item>
                            </div>
                            <!-- 第二行 -->
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="会员价格" prop="price">
                                    <el-input-number v-model="editFormdata.price" :precision="2" :step="0.1" :min="0"
                                        size="large" />
                                </el-form-item>
                                <el-form-item label="会员折扣" style="margin-right: 70px;" prop="discount">
                                    <el-input-number v-model="editFormdata.discount" :precision="2" :step="0.1" :min="0"
                                        size="large" />
                                </el-form-item>
                            </div>
                            <!-- 第三行 -->
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="描述信息">
                                    <el-input maxlength="255" show-word-limit type="textarea"
                                        v-model="editFormdata.description" style="width: 580px" rows="3"></el-input>
                                </el-form-item>
                            </div>
                            <!-- 第四行 -->
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="会员号前缀" prop="prefix">
                                    <el-input v-model="editFormdata.prefix" :disabled="isEdit"
                                        style="width: 250px; height: 38px;"></el-input>
                                </el-form-item>
                                <el-form-item label="执行周期" style="margin-right: 70px;" prop="period">
                                    <el-input-number v-model="editFormdata.period" :step="1" :min="0" size="large" />
                                </el-form-item>
                            </div>
                        </el-form>
                    </div>
                    <template #footer>
                        <div class="dialog-footer">
                            <el-button @click="dialogVisible = false">取消</el-button>
                            <el-button type="primary" @click="updateInfo" v-if="isEdit">
                                提交修改
                            </el-button>
                            <el-button type="primary" @click="addMembership" v-else>
                                提交
                            </el-button>
                        </div>
                    </template>
                </el-dialog>
            </section>
        </el-scrollbar>
    </div>
</template>

<style scoped>
:deep(.el-tag) {
    font-size: 16px;
}

.header {
    width: 100%;
    height: 70px;
    display: flex;
    justify-content: flex-end;
    padding: 10px 15px;
}

.header .headerBox {
    display: flex;
    justify-content: center;
    align-items: center;
    width: 200px;
    height: 100%;
    margin-right: 30px;
}

.sectionBox {
    margin-top: 10px;
    padding: 20px 30px;
}

* {
    user-select: none;
}
</style>