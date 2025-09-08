<script setup>
import { ref, onMounted } from 'vue'
import { Back } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { addSaAdminService, getSaListService, deleteSaService } from '@/api/seniorAdmin.js'
const router = useRouter()
import { useUserStore } from '@/stores'
const userStore = useUserStore()
// 数据展示
const saList = ref([])
// 查询全部高管数据
const getSaList = async () => {
    const res = await getSaListService()
    if (res.code === 0) {
        saList.value = res.data
    }
}
onMounted(() => {
    getSaList()
})
const formdata = ref({
    account: '',
    name: '',
    password: '',
    gender: '',
    phone: '',
    email: '',
    createAdmin: userStore.userInfo.id
})
// 校验：账号，密码，姓名，性别不为空即可
const rules = ref({
    account: [
        { required: true, message: '必填项', trigger: 'blur' },
    ],
    password: [
        { required: true, message: '必填项', trigger: 'blur' },
    ],
    name: [
        { required: true, message: '必填项', trigger: 'blur' },
    ],
    gender: [
        { required: true, message: '必填项', trigger: 'change' },
    ],
})
// 将随机字符加入数组中返回
const defineRandomChars = () => {
    // 将数字，大小写字母，$_加入到随机数组中进行随机抽取
    let chars = []
    for (let i = 0; i <= 9; i++) {
        chars.push(i)
    }
    for (let i = 65; i <= 90; i++) {
        chars.push(String.fromCharCode(i))
    }
    for (let i = 97; i <= 122; i++) {
        chars.push(String.fromCharCode(i))
    }
    chars.push('$', '_')
    return chars
}
// 根据传入的字符数组进行指定长度的随机分配
const randomPickAndToString = (arr, length) => {
    let result = '';
    const arrLength = arr.length;
    for (let i = 0; i < length; i++) {
        // 生成一个 0 到 arrLength - 1 之间的随机索引
        const randomIndex = Math.floor(Math.random() * arrLength);
        result += arr[randomIndex];
    }
    return result;
}
// 分配账号
const randomAccount = () => {
    let prefix = 'sa'
    let chars = defineRandomChars()
    console.log('chars', chars);
    let randomPart = randomPickAndToString(chars, 8)
    let result = prefix + randomPart
    formdata.value.account = result
}
// 分配密码
const randomPassword = () => {
    formdata.value.password = randomPickAndToString(defineRandomChars(), 8)
}
// 提交新增
const formRef = ref(null)
// 新增高管
const handleAdd = () => {
    formRef.value.validate().then(async () => {
        const res = await addSaAdminService(formdata.value)
        if (res.code === 0) {
            // 清空表单数据
            formdata.value = {
                account: '',
                name: '',
                password: '',
                gender: '',
                phone: '',
                email: '',
                createAdmin: userStore.userInfo.id
            }
            getSaList() // 刷新列表
            ElMessage.success('操作成功')
        }
    }).catch(() => { })
}
// 删除
const handelClickDelete = (id) => {
    ElMessageBox.confirm(
        '该操作不可逆，你确定要删除改账户吗',
        '危险操作',
        {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'error'
        }
    ).then(async() => {
        const res = await deleteSaService(id)
        if(res.code === 0) {
            getSaList()
            ElMessage.success('操作成功')
        }
    }).catch((err) => {
        console.log('delete sa:',err);
        ElMessage.error('删除失败')
    })
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;padding: 15px 15px">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
            <el-button type="primary" size="large" style="margin-right: 10px;" @click="handleAdd">确认新增</el-button>
        </header>
        <el-scrollbar>
            <main style="width: 100%; min-height: 760px; background-color: #fff;">
                <div class="formContainer">
                    <el-form :model="formdata" label-position="top" :rules="rules" ref="formRef">
                        <div style="display: flex; justify-content: space-around; margin-bottom: 20px;">
                            <div style="margin-right: 50px;">
                                <el-form-item label="账户名" prop="account">
                                    <el-input v-model="formdata.account" style="width: 300px;"></el-input>
                                </el-form-item>
                            </div>
                            <div style="margin-right: 50px;">
                                <el-form-item label="密码" prop="password">
                                    <el-input v-model="formdata.password" style="width: 300px;"></el-input>
                                </el-form-item>
                            </div>
                        </div>
                        <!-- 第二行 -->
                        <div style="display: flex; justify-content: space-between; margin-bottom: 30px;">
                            <div style="margin-right: 50px;">
                                <el-form-item label="姓名" prop="name">
                                    <el-input v-model="formdata.name" style="width: 300px;"></el-input>
                                </el-form-item>
                            </div>
                            <div style="margin-right: 50px;">
                                <el-form-item label="性别" prop="gender">
                                    <el-select clearable v-model="formdata.gender"
                                        style="width: 300px; height: 40px; font-size: 16px;">
                                        <el-option label="男" value="1"></el-option>
                                        <el-option label="女" value="0"></el-option>
                                    </el-select>
                                </el-form-item>
                            </div>
                        </div>
                        <!-- 第四行 -->
                        <div style="display: flex; justify-content: space-around; margin-bottom: 20px;">
                            <div style="margin-right: 50px;">
                                <el-form-item label="邮箱">
                                    <el-input v-model="formdata.email" style="width: 300px;"></el-input>
                                </el-form-item>
                            </div>
                            <div style="margin-right: 50px;">
                                <el-form-item label="手机号">
                                    <el-input v-model="formdata.phone" style="width: 300px;"></el-input>
                                </el-form-item>
                            </div>
                        </div>
                    </el-form>
                </div>
                <!-- 右边区域 -->
                <div
                    style="width: 200px; height: 120px; border-radius: 5px; position: absolute; top: 100px; right: 10px;display: flex; flex-direction: column; justify-content: space-between; align-items: flex-end; padding-top: 10px;">
                    <el-button type="success" size="large" @click="randomAccount">分配账号</el-button>
                    <el-button type="success" size="large" @click="randomPassword">分配密码</el-button>
                </div>
                <!-- 表格区域 -->
                <section style="transform: translateY(100px); width: 100%; height: 20px; margin-top: 70px;">
                    <el-table style="font-size: 16px;" :data="saList" row-key="id">
                        <el-table-column label="编号" type="index" width="60"></el-table-column>
                        <el-table-column label="账号" prop="account"></el-table-column>
                        <el-table-column label="创建者" prop="createAdminName"></el-table-column>
                        <el-table-column label="姓名" prop="name"></el-table-column>
                        <el-table-column label="性别" prop="gender">
                            <template #default="scope">
                                {{ scope.row.gender == 0 ? '女' : '男' }}
                            </template>
                        </el-table-column>
                        <el-table-column label="邮箱" prop="email"></el-table-column>
                        <el-table-column label="手机号" prop="phone"></el-table-column>
                        <el-table-column label="操作">
                            <template #default="scope">
                                <el-button type="danger" @click="handelClickDelete(scope.row.id)">删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                </section>
            </main>
        </el-scrollbar>
    </div>
</template>

<style scoped>
* {
    user-select: none;
}

main {
    position: relative;
}

.formContainer {
    transform: translateY(100px);
    padding: 80px 50px;
    border-radius: 8px;
    width: 1200px;
    margin: 0px 100px;
    display: flex;
    justify-content: center;
    box-shadow: rgba(100, 100, 111, 0.2) 0px 7px 29px 0px;
}

.header {
    width: 100%;
    height: 50px;
    display: flex;
    justify-content: space-between;
    padding-left: 10px;
    border-bottom: 1px solid #ccc;
}
</style>