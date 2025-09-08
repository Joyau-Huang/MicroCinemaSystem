<script setup>
import { ref, onMounted, watch } from 'vue'
import { useUserStore } from '@/stores';
import { useRouter } from 'vue-router'
import { Back, Right } from '@element-plus/icons-vue'
import {
    judgeNicknameIsUniqueService,
    updateUserBaseInfoService,
    getUserInfoByIdService,
    modifyPasswordService,
    uploadAvatarService
} from '@/api/userService.js'
const userStore = useUserStore()
const router = useRouter()
import defaultAvatar from '@/img/vueAvatar.png'
import emoji001 from '@/img/emoji001.png'
import emoji002 from '@/img/watch.png'
const frontForm = ref(null)  // 正面的表单
const backForm = ref(null)  // 反面的表单
const baseInfoData = ref({
    id: userStore.userInfo.id,
    avatar: userStore.userInfo.avatar,
    nickname: userStore.userInfo.nickname,
    realname: userStore.userInfo.realname,
    gender: userStore.userInfo.gender,
    registerTime: userStore.userInfo.registerTime,
    birthday: userStore.userInfo.birthday,
    phone: userStore.userInfo.phone,
    email: userStore.userInfo.email,
    address: userStore.userInfo.address
})  // 用户基本数据
const updatePwdData = ref({
    id: userStore.userInfo.id,
    originPwd: '',
    newPwd: '',
    rePwd: ''
})
// 文件上传
const UploadRef = ref(null)
// 限制一个文件
const handleExceed = (files) => {
    UploadRef.value.clearFiles()
    nextTick(() => {
        UploadRef.value.handleStart(files[0])
    })
}
// 文件上传之前的判断
const beforeUpload = async (rawFile) => {
    if (rawFile.size / 1024 / 1024 > 2) {
        ElMessage.error('海报大小不能超过2MB!')
        return false
    }
    return true
}
// 自定义文件上传
const handleHttpRequest = async (data) => {
    let file = data.file
    let filedata = new FormData()
    filedata.append('file', file)
    // 发送请求
    const res = await uploadAvatarService(filedata)
    if (res.code === 0) {
        baseInfoData.value.avatar = res.data
    }
}

// 自定义昵称校验方法,昵称全局唯一，需要异步校验
const validateNickname = async (rule, value, callback) => {
    if (!value) {
        callback(new Error('昵称不能为空'));
    } else {
        // 这里可以添加自定义校验逻辑
        // 先判断昵称是否被修改
        if (value === userStore.userInfo.nickname) {
            callback()  // 没有修改，直接放行
        } else {
            const res = await judgeNicknameIsUniqueService(value)
            if (res.code === 0 && res.data == '不存在') {
                callback()
            } else {
                callback(new Error('该昵称已存在'));
            }
        }
    }
};

// 自定义生日校验方法
const validateBirthday = (rule, value, callback) => {
    if (value) {
        const selectedDate = new Date(value);
        const currentDate = new Date();
        if (selectedDate >= currentDate) {
            callback(new Error('生日必须小于当前日期'));
        } else {
            callback();
        }
    } else {
        callback();
    }
};

// 自定义电话号码校验方法
const validatePhone = (rule, value, callback) => {
    if (!value) {
        callback(new Error('电话号码不能为空'));
    } else if (!/^1[3-9]\d{9}$/.test(value)) {
        callback(new Error('请输入有效的电话号码'));
    } else {
        callback();
    }
};
// 自定义邮箱校验方法
const validateEmail = (rule, value, callback) => {
    if (value) {
        // 邮箱格式正则表达式
        const emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;
        if (!emailPattern.test(value)) {
            callback(new Error('请输入有效的邮箱地址'));
        } else {
            callback();
        }
    } else {
        callback();
    }
};
// 表单校验规则 from deepSeek
const frontRule = ref({
    nickname: [
        { required: true, validator: validateNickname, trigger: 'blur' }
    ],
    birthday: [
        { validator: validateBirthday, trigger: 'change' }
    ],
    phone: [
        { required: true, validator: validatePhone, trigger: 'blur' }
    ],
    email: [
        { validator: validateEmail, trigger: 'blur' }
    ]
})
// 自定义确认密码校验方法
const validateRePwd = (rule, value, callback) => {
    if (!value) {
        callback(new Error('请再次输入新密码'));
    } else if (value !== updatePwdData.value.newPwd) {
        callback(new Error('两次输入的密码不一致'));
    } else {
        callback();
    }
};

const backRule = ref({
    originPwd: [
        { required: true, message: '请输入原密码', trigger: 'blur' }
    ],
    newPwd: [
        { required: true, message: '请输入新密码', trigger: 'blur' }
    ],
    rePwd: [
        { required: true, validator: validateRePwd, trigger: 'blur' }
    ]
})
// 点击修改密码，和基本信息切换
const centerArea = ref(null)
const handleClickToggleCenterArea = () => {
    centerArea.value.classList.toggle('toggle')
}
// 点击修改基本信息
const handleClickUpdateBaseInfo = () => {
    // 表单校验
    frontForm.value.validate().then(async (result) => {
        // 处理生日信息
        if(baseInfoData.value.birthday) {
            // baseInfoData.value.birthday = 
        }
        // 校验成功，发送请求，进行修改
        const res = await updateUserBaseInfoService(baseInfoData.value)
        if (res.code === 0) {
            // 发送请求获取修改之后的信息，这样就不用重新登录后再看到新信息了
            const value = await getUserInfoByIdService(userStore.userInfo.id)
            if (value.code === 0) {
                // 修改pinia中的值
                let temp = value.data
                let displayUserInfo = {
                    nickname: temp.nickname,
                    email: temp.email,
                    avatar: temp.avatar || defaultAvatar
                }
                userStore.setUserInfo(temp)
                userStore.setDisplay_userInfo(displayUserInfo)
            }
            ElMessage.success('修改成功')
        }
    }).catch((error) => { })
}
// 点击修改密码
const modifyPwd = () => {
    backForm.value.validate().then(async (result) => {
        const res = await modifyPasswordService(updatePwdData.value)
        if (res.code === 0) {
            ElNotification({
                title: '操作成功',
                message: '密码修改成功，请重新登录',
                type: 'success',
            })
            setTimeout(function () {
                router.push('/login')
            }, 3000)
        }
    }).catch((err) => { })
}

</script>

<template>
    <el-scrollbar>
        <div style="width: 100%; height: 100%; background-color: #fff;" class="page">
            <div class="leftArea">
                <!-- <img :src="emoji001" alt="" style="width: 100%; height: 100%;"> -->
            </div>
            <!--个人信息放中间，修改基本信息和修改密码的逻辑分开-->
            <div class="centerArea" ref="centerArea">
                <!--正面修改基本信息-->
                <div class="frontend">
                    <el-button type="primary" @click="handleClickToggleCenterArea" :icon="Back"></el-button>
                    <div class="form-item-avatar">
                        <div class="avatarBox">
                            <img :src="baseInfoData.avatar || defaultAvatar" alt="avatar">
                        </div>
                    </div>
                    <div class="register-time">{{ baseInfoData.registerTime }}</div>
                    <div>
                        <el-form ref="frontForm" :model="baseInfoData" class="demo-form-inline" label-position="top"
                            :rules="frontRule">
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="昵称" prop="nickname">
                                    <el-input v-model="baseInfoData.nickname" clearable
                                        style="width: 300px; height: 40px; font-size: 16px;" />
                                </el-form-item>
                                <el-form-item label="真实姓名">
                                    <el-input v-model="baseInfoData.realname" clearable
                                        style="width: 300px; height: 40px; font-size: 16px;" />
                                </el-form-item>
                            </div>
                            <div style="display: flex; justify-content: space-between;">
                                <el-form-item label="性别">
                                    <el-radio-group v-model="baseInfoData.gender">
                                        <el-radio size="large" :value="1">男</el-radio>
                                        <el-radio size="large" :value="0">女</el-radio>
                                    </el-radio-group>
                                </el-form-item>
                                <!--这里填写生日信息,然后计算年龄-->
                                <el-form-item label="生日" prop="birthday">
                                    <el-date-picker v-model="baseInfoData.birthday" type="date" value-format="YYYY-MM-DD" format="YYYY-MM-DD"
                                        clearable style="width: 300px; height: 40px; font-size: 16px;" />
                                </el-form-item>
                            </div>
                            <el-form-item label="手机号" prop="phone">
                                <el-input v-model="baseInfoData.phone" clearable
                                    style="height: 40px; font-size: 16px;"></el-input>
                            </el-form-item>
                            <el-form-item label="邮箱" prop="email">
                                <el-input v-model="baseInfoData.email" clearable
                                    style="height: 40px; font-size: 16px;"></el-input>
                            </el-form-item>
                            <el-form-item label="地址">
                                <el-input v-model="baseInfoData.address" clearable
                                    style="height: 40px; font-size: 16px;"></el-input>
                            </el-form-item>
                            <el-form-item style="margin-top: 50px;">
                                <div style="display: flex; flex: center;margin-left: 220px;">
                                    <el-upload  ref="UploadRef" class="upload-demo" :limit="1" :on-exceed="handleExceed"
                                    :before-upload="beforeUpload"
                                    :http-request="handleHttpRequest"
                                    :on-change="handleUploadFile"
                                    accept=".jpg, .png"
                                        :auto-upload="true">
                                        <template #trigger>
                                            <el-button type="primary" style="margin-right: 30px;">更换头像</el-button>
                                        </template>
                                    </el-upload>
                                    <el-button type="primary" @click="handleClickUpdateBaseInfo">保存修改</el-button>
                                </div>
                            </el-form-item>
                        </el-form>
                    </div>
                </div>
                <!--反面修改密码-->
                <div class="backend">
                    <el-button type="primary" style="float: right;" @click="handleClickToggleCenterArea"
                        :icon="Right"></el-button>
                    <div class="form-item-avatar" style="margin-top: 30px;">
                        <div class="avatarBox">
                            <img :src="userStore.userInfo.avatar || defaultAvatar" alt="avatar">
                        </div>
                    </div>
                    <div style="margin-top: 70px;">
                        <el-form :model="updatePwdData" label-position="top" ref="backForm" :rules="backRule">
                            <el-form-item label="原始密码" prop="originPwd">
                                <el-input v-model="updatePwdData.originPwd"
                                    style="height: 50px; font-size: 18px;"></el-input>
                            </el-form-item>
                            <el-form-item label="请输入新密码" prop="newPwd">
                                <el-input v-model="updatePwdData.newPwd" type="password"
                                    style="height: 50px; font-size: 18px;"></el-input>
                            </el-form-item>
                            <el-form-item label="确认新密码" prop="rePwd">
                                <el-input v-model="updatePwdData.rePwd" type="password"
                                    style="height: 50px; font-size: 18px;"></el-input>
                            </el-form-item>
                            <el-form-item style="margin-top: 20px;">
                                <el-button type="primary" size="large" @click="modifyPwd"
                                    style="margin-left: 50%; transform: translateX(-50%);">确认</el-button>
                            </el-form-item>
                        </el-form>
                    </div>
                </div>
            </div>
            <div class="rightArea" style="overflow: hidden;">
                <!-- <img :src="emoji002" alt="" style="width: 100%; height: 100%; border-radius: inherit;"> -->
            </div>
        </div>
    </el-scrollbar>
</template>

<style scoped>
:deep(.el-form-item) {
    margin-bottom: 30px;
}

:deep(.el-form-item__label) {
    font-size: 17px;
    /* color: orange; */
}

.form-item-avatar {
    height: 100px;
    /* border: 1px solid red; */
    margin-bottom: 15px;
}

.register-time {
    height: 40px;
    text-align: center;
    margin-bottom: 10px;
}

.form-item-avatar .avatarBox {
    width: 100px;
    height: 100px;
    border-radius: 50%;
    margin-left: 50%;
    transform: translateX(-50%);
    background-color: #fff;
    overflow: hidden;
}

.form-item-avatar .avatarBox img {
    width: 100%;
    height: 100%;
    border-radius: inherit;
}

.form-item {
    margin-bottom: 15px;
    width: 100%;
    height: 30px;
    /* border: 1px solid red; */
}

.page {
    padding: 16px 30px;
    perspective: 1400px;
    display: flex;
    justify-content: space-between;
    /* border: 1px solid red; */
    background-image: url('@/img/bg/profile001.jpg');
    background-repeat: no-repeat;
    background-position: center;
    background-size: cover;
}

.leftArea,
.rightArea {
    flex: 4;
    overflow: hidden;
}

.centerArea {
    position: relative;
    flex: 5;
    min-height: 800px;
    /* border: 1px solid skyblue; */
    border-radius: 5px;
    /*子盒子backend先添加了3d旋转，所以父级要保持孩子的3d效果*/
    transform-style: preserve-3d;
    /* box-shadow: rgba(50, 50, 93, 0.25) 0px 6px 12px -2px, rgba(0, 0, 0, 0.3) 0px 3px 7px -3px; */
    box-shadow: 0 8px 32px rgba(222, 171, 171, 0.1);
     /* 文字样式 */
    color: white;
    font-family: Arial, sans-serif;
    transition: all 1s;
}

.centerArea:hover {
    cursor: pointer;
    transform: translateY(180deg) !important;
}

.frontend,
.backend {
    width: 100%;
    height: 100%;
    border-radius: inherit;
    position: absolute;
    top: 0;
    left: 0;
    /*必须设置背面不可见，否则会一直只能看到一个盒子的正面和背面*/
    backface-visibility: hidden;
    padding: 10px 15px;
    /**毛玻璃效果 */
    background-color: rgba(255,255,255,.1);
    backdrop-filter: blur(10px);
    border: 1px solid rgba(255, 255, 255, 0.2);
    border-radius: 12px;
}

.toggle {
    transform-origin: center center;
    transform: rotateY(180deg);
}

.frontend {
    /*提升前面盒子的优先级*/
    z-index: 1;
    /* background-color: rgba(160, 165, 239, 0.3); */
   
}

.backend {
    /* background-color: rgba(149, 208, 245, 0.3); */
    /*后端必须先翻转180度，然后才不会出现文字倒置的情况*/
    transform-origin: center center;
    transform: rotateY(180deg);
}
</style>