<script setup>
import { ref, onMounted } from 'vue'
import { Back } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { getAllHallAddress2 } from '@/api/movieHallService.js'
import { addNewEmpService } from '@/api/employeeService.js'
const router = useRouter()
import { useUserStore } from '@/stores'
const userStore = useUserStore()
// 影厅自动补全功能
const hallList = ref([])
const getHallAddress = async () => {
    const res = await getAllHallAddress2()
    if(res.code === 0) {
        hallList.value = res.data
    }
}
// 自动提示
const hallAutocomplete = (word, cb) => {
    let result = hallList.value ? hallList.value.filter(item => item.value.includes(word)) : hallList.value
    cb(result)
}
onMounted(() => {
    getHallAddress()
})
const formdata = ref({
    jobNumber: '',
})
// 校验：工号，密码，角色，性别不能为空即可
const rules = ref({
    jobNumber: [
        { required: true, message: '必填项', trigger: 'blur' }
    ],
    password: [
        { required: true, message: '必填项', trigger: 'blur' }
    ],
    role: [
        { required: true, message: '必填项', trigger: 'change' }
    ],
    gender: [
        { required: true, message: '必填项', trigger: 'change' }
    ],
    movieHall: [
        { required: true, message: '必填项', trigger: 'blur' }
    ]
})
// 将随机字符加入数组中返回
const defineRandomChars = () => {
 // 将数字，大小写字母，$_加入到随机数组中进行随机抽取
    let chars = []
    for(let i = 0;i <= 9;i++) {
        chars.push(i)
    }
    for(let i = 65; i <= 90;i++) {
        chars.push(String.fromCharCode(i))
    }
    for(let i = 97;i <= 122;i++) {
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
// 分配工号
const randomJobNumber = () => {
    let prefix = 'fantasy'
    let chars = defineRandomChars()
    console.log('chars',chars);
    
    let randomPart = randomPickAndToString(chars, 8)
    console.log('result:', prefix + randomPart);
    let result =  prefix + randomPart   
    formdata.value.jobNumber = result
}
// 分配密码
const randomPassword = () => {
    formdata.value.password = randomPickAndToString(defineRandomChars(), 6)
}
// 提交新增
const formRef = ref(null)
const addEmployee = () => {
    formRef.value.validate().then(async() => {
        const res = await addNewEmpService(formdata.value)
        if(res.code === 0) {
            ElMessage.success('新增成功')
        }
    }).catch(() => {})
}
// 点击添加高管
const handleClickAddSaAdmin = () => {
    if(userStore.userInfo.role != 1) {
        // 不是高级管理员无法直接新增高管账号
        ElMessage.error('权限不足')
        return;
    }
    router.push('/sa/add')
}
</script>

<template>
    <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;padding: 15px 15px">
        <header class="header">
            <el-button text :icon="Back" size="large" type="info" style="font-size: 16px;"
                @click="router.back()">返回</el-button>
                <el-button type="danger" size="large" style="margin-right: 10px;" @click="handleClickAddSaAdmin">添加高管</el-button>
        </header>
        <main style="width: 100%; min-height: 760px; background-color: #fff;">
            <div class="formContainer">
                <el-form :model="formdata" label-position="top" :rules="rules" ref="formRef">
                   <div style="display: flex; justify-content: space-around; margin-bottom: 20px;">
                    <div style="margin-right: 50px;">
                        <el-form-item label="工号" prop="jobNumber">
                        <el-input v-model="formdata.jobNumber" style="width: 300px;" ></el-input>
                    </el-form-item>
                    </div>
                    <div style="margin-right: 50px;">
                        <el-form-item label="密码" prop="password">
                        <el-input v-model="formdata.password" style="width: 300px;" ></el-input>
                    </el-form-item>
                    </div>
                    <div>
                        <el-form-item label="角色" prop="role">
                            <el-select clearable v-model="formdata.role" style="width: 150px; height: 40px; font-size: 16px;">
                                <el-option label="影厅管理员" value="2"></el-option>
                                <el-option label="普通员工" value="3"></el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                   </div>
                   <!-- 第二行 -->
                   <div style="margin-bottom: 30px;">
                    <el-form-item label="所属影厅" prop="movieHall">
                        <el-autocomplete v-model="formdata.movieHall"
                        :fetch-suggestions="hallAutocomplete" clearable></el-autocomplete>
                    </el-form-item>
                   </div>
                   <!-- 第三行 -->
                   <div style="display: flex; justify-content: space-around; margin-bottom: 30px;">
                    <div style="margin-right: 50px;">
                        <el-form-item label="姓名">
                        <el-input v-model="formdata.name" style="width: 300px;" ></el-input>
                    </el-form-item>
                    </div>
                    <div style="margin-right: 50px;">
                        <el-form-item label="年龄">
                        <!-- <el-input v-model="formdata.age" style="width: 300px;" ></el-input> -->
                        <el-input-number v-model="formdata.age" :min="18" :max="100" style="width: 300px;" />
                    </el-form-item>
                    </div>
                    <div>
                        <el-form-item label="性别" prop="gender">
                            <el-select clearable v-model="formdata.gender" style="width: 150px; height: 40px; font-size: 16px;">
                                <el-option label="男" value="1"></el-option>
                                <el-option label="女" value="0"></el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                   </div>
                    <!-- 第四行 -->
                    <div style="display: flex; justify-content: space-around;">
                    <div style="margin-right: 250px;">
                        <el-form-item label="邮箱">
                        <el-input v-model="formdata.email" style="width: 300px;" ></el-input>
                    </el-form-item>
                    </div>
                    <div>
                        <el-form-item label="手机号">
                            <el-input v-model="formdata.phone" style="width: 300px;" ></el-input>
                        </el-form-item>
                    </div>
                   </div>
                </el-form>
            </div>
            <!-- 右边区域 -->
             <div style="width: 200px; height: 200px; border-radius: 5px; position: absolute; top: 100px; right: 10px;display: flex; flex-direction: column; justify-content: space-between; align-items: flex-end; padding-top: 10px;">
                <el-button type="success" size="large" @click="randomJobNumber">分配工号</el-button>
                <el-button type="success" size="large" @click="randomPassword">分配密码</el-button>
                <el-button type="primary" size="large" @click="addEmployee">提交新增</el-button>
             </div>
        </main>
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
    /* border: 1px solid red; */
    width: 100%;
    height: 50px;
    display: flex;
    /* justify-content: flex-start; */
    justify-content: space-between;
    padding-left: 10px;
    /* line-height: 30px; */
    border-bottom: 1px solid #ccc;
}
</style>