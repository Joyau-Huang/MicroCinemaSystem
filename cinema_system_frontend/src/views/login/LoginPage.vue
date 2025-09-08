<script setup>
import { Search, User, View, Hide } from '@element-plus/icons-vue'
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { LoginService } from '@/api/seniorAdmin'
import { useTokenStore, useUserStore } from '@/stores'
import { parseTokenService } from '@/api/seniorAdmin';
// import imgSrc from '@/img/miao01.jpg'
import imgSrc from '@/img/ikun.jpg'
const userStore = useUserStore()
// import { ElMessage } from 'element-plus'
const tokenStore = useTokenStore()
const router = useRouter()
const route = useRoute()
// 表单数据
const formData = ref({
    account: '',
    password: '',
    role: '1'
})
// 表单校验
const formRules = ref({
    account: [
        { required: true, message: '不能为空', triggle: 'blur' },
        // 自定义校验，账号需要符合一定规则
        // { reqiured: true, message: '不能为空', triggle: 'blur' },
    ],
    password: [
        { required: true, message: '不能为空', triggle: 'blue' }
    ]
})
// 处理登录
// 拿到表单
const formRef = ref()
// 获取登录用户的信息 角色+姓名+员工的所属影厅+头像信息+邮箱
const userInfo = ref({
    role: '',
    name: '',
    movieHall: '',
    avatar: '',
    email: ''
})
const handleLogin = async () => {
    // 校验表单
    formRef.value.validate()
    const res = await LoginService(formData.value)
    let token = res.data
    if (token) {
        // 将token存入pinia进行持久化
        tokenStore.setToken(token)
        // 直接解析token，并将解析的数据存入userStorage
        const userInfoRes = await parseTokenService(token)
        var roleTitle = ''
        if (userInfoRes.data.role == 1) {
            roleTitle = '高级管理员'
        } else if (userInfoRes.data.role == 2) {
            roleTitle = '影厅管理员'
        } else {
            roleTitle = '员工'
        }
        userInfo.value.role = roleTitle
        userInfo.value.name = userInfoRes.data.name || '游客'
        userInfo.value.movieHall = userInfoRes.data.movieHall || '无数据'
        userInfo.value.avatar = userInfoRes.data.avatar || imgSrc
        // 邮箱数据库设置了不为空，故一定能够获取到
        userInfo.value.email = userInfoRes.data.email
        // 将查询的用户数据进行存储
        userStore.setUserInfo(userInfoRes.data)  // 设置完整信息
        userStore.setDisplayUserInfo(userInfo.value)  // 设置展示信息
        ElMessage.success('登录成功')
        router.replace('/')
        return;
    }
    ElMessage.error('登录失败')
}
</script>

<template>
    <div class="container">
        <div class="left">
        <!-- logo区域 -->
        <div class="logoBox">
                <div class="logo">
                    <div class="logoCircle"></div>
                </div>
                <p class="logoContent">Fantasy space</p>
                <p class="logoContent" style="padding-left: 20px;">梦 影 空 间</p>
            </div>
        
        </div>
        <div class="right">
            <div class="formContainer">
                <!-- 这个容器用来v-if,虽然管理员不需要，但是先留着 -->
                <div style="width: 100%; height: 100%;">
                    <p class="formTitle">登 录</p>
                    <el-form :model="formData" style="max-width: 400px;" size="large" :rules="formRules" ref="formRef">
                        <el-form-item prop="account">
                            <el-input :prefix-icon="User" v-model="formData.account" placeholder="account"
                                class="account" />
                        </el-form-item>
                        <el-form-item prop="password">
                            <el-input :prefix-icon="Hide" v-model="formData.password" type="password"
                                placeholder="password" class="password" />
                        </el-form-item>
                        <!-- 选择角色 -->
                        <el-radio-group v-model="formData.role" class="role" size="large">
                            <el-radio value="1">高级管理员</el-radio>
                            <el-radio value="2">影厅管理员</el-radio>
                            <el-radio value="3">员工</el-radio>
                        </el-radio-group>
                        <el-button type="primary" @click="handleLogin" class="loginBtn formBtn">登 录</el-button>
                    </el-form>
                </div>
            </div>
        </div>
    </div>
</template>

<style scoped>
.container {
    width: 100%;
    height: 100%;
    display: flex;
    /* border: 1px solid red; */
}

.left,
.right {
    flex: 1;
}

.left {
    position: relative;
    /* border: 1px solid skyblue; */
    border-radius: 0 10px 10px 0;
    /* background-image: url('@/img/ikun.jpg'); */
    /* background-color: skyblue; */
    background-position: center;
    background-repeat: no-repeat;
}

/**
logo样式 */
.left .logoBox {
    position: absolute;
    /* border: 1px solid red; */
    top: 50%;
    left: 50%;
    transform: translate(-50%, -60%);
}
.logoContent {
    /* border: 1px solid red; */
    /* margin-top: 3px; */
    margin-top: 30px;
    font-weight: 700;
    font-size: 24px;
    background-image: linear-gradient(to right, #864cf0, skyblue);
    background-clip: text;
    color: transparent;
    text-align: left;
}

.logo .logoCircle {
    position: absolute;
    top: -26px;
    right: -44px;
    /* width: 36px;
    height: 36px; */
    width: 180px;
    height: 180px;
    border-radius: 50%;
    background-color: skyblue;
}

.logo {
    margin-top: 30px;
    margin-left: 50%;
    transform: translateX(-60%);
    position: relative;
    /* width: 40px;
    height: 40px; */
    width: 200px;
    height: 200px;
    /* border-radius: 4px; */
    border-radius: 12px;
    border-bottom-left-radius: -4px;
    background-color: rgba(105, 33, 238, .8);
}

.right {
    display: flex;
}

.right .formContainer {
    flex: 1;
    height: 60%;
    margin-left: 50%;
    margin-top: 50%;
    transform: translate(-50%, -50%);
    /* background-color: pink; */
}

.right .formContainer .formTitle {
    font-weight: 600;
    font-size: 24px;
    /* border: 1px solid black; */
    /* margin-bottom: 30px; */
    background-image: linear-gradient(to right, rgb(121, 187, 255), rgb(50, 137, 191));
    background-clip: text;
    color: transparent;
}

.account,
.password,
.role,
.loginBtn {
    margin-top: 35px;
}

.loginBtn {
    display: block;
    width: 400px;
}
</style>