<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import defaultAvatar from '@/img/miao01.jpg'
import { 
  registerService, 
  normalLoginService, 
  generatorShapeCodeService, 
  phoneLoginAndRegisterService, 
  sendVerificationService,
  sendCodeToPhoneService,
  updatePwdService,
  nicknameUniqueService,
  getBaseUserInfoService
} from '@/api/login'
import { useTokenStore } from '@/stores'
import { useUserStore } from '@/stores'
const userStore = useUserStore()
// 在登录成功的时候获取用户基本信息，并将其存储在userStore中，然后再layout架子中对这些信息进行渲染
// 定义需要的基本信息用户昵称 + 邮箱 + 头像
// 在获取信息之前，最好先清除上一个用户登录过后的信息，因为pinia进行了持久化
onMounted(() => {
  userStore.removeAll()
})
const baseUserInfo = ref({
  nickname: '',
  email: '',
  avatar: ''
})
// 引入静态资源
import loginPeopleImg from '@/img/loginImg/img2.png'
import loginSphereImg from '@/img/loginImg/img1.png'
import loginPhoneImg from '@/img/loginImg/phoneLogin.png'
import loginQQImg from '@/img/loginImg/QQ.png'
import loginWechatImg from '@/img/loginImg/Wechat.png'
const tokenStore = useTokenStore()
const router = useRouter()
// 动画效果
onMounted(() => {
    document.querySelector(".people").addEventListener('animationend', function () {
        this.classList.remove('p-animtion');
        this.classList.add('p-other-animtion')
    });
    document.querySelector(".sphere").addEventListener('animationend', function () {
        this.classList.remove('s-animtion');
        this.classList.add('s-other-animtion')
    });	
})
// 组件切换的标记，一开始就是登录页面
const modeFlag = ref('登录')
// 获取事件委托的对象
const toggleBar = ref()
// 在组件挂载完成之后对点击事件进行监听
onMounted(() => {
    toggleBar.value.addEventListener('click', function(e) {
        // 只有点击到span标签才需要触发，这里通过css实现了只能点击到span标签
        // console.log(e.target.innerText);
        // 改变样式,改变的是父节点的样式
        let parent = e.target.parentElement
        // 获取父节点的全部兄弟节点
        let items = document.querySelectorAll('.top-item')
        // 先清除全部的样式
        for(let i = 0; i < items.length;i++) {
            items[i].classList.remove('active')
        }
        // 再单独给激活状态的按钮添加样式
        parent.classList.add('active')
        modeFlag.value = e.target.innerText
    })
})
// 获取密码框
const pwdIpt = ref()
const isText = ref(false)
const displayPwd = () => {
    isText.value = true
    pwdIpt.value.type = 'text'
}
const hiddenPwd = () => {
    isText.value = false
    pwdIpt.value.type = 'password'
}
// 获取确认密码框
const againIsText = ref(false)
const againPwdIpt = ref()
const displayPwdForAgain = () => {
    againIsText.value = true
    againPwdIpt.value.type = 'text'
}
const hiddenPwdForAgain = () => {
    againIsText.value = false
    againPwdIpt.value.type = 'password'
}
// 处理从忘记密码页面返回到账号登录界面，这里需要强制刷新一下，否则上方导航栏会无法点击
const handleFindPwdBack = () => {
    modeFlag.value = '登录'
    window.location.href = 'http://localhost:5174/login'
}

// 注册的数据
const registerFormData = ref({
  registerNickname: '',
  registerPassword: '',
  registerRePassword: ''
})
// 处理注册时，nickname在数据库中的唯一性
const handleUniqueNickname = async () => {
  // 如果昵称为空，不能直接注册
  if(registerFormData.value.registerNickname == null || registerFormData.value.registerNickname.trim() == '') {
    ElMessage.error('昵称不能为空')
    return;
  }
  const res = await nicknameUniqueService(registerFormData.value.registerNickname)  
    if(res.data.data === '存在') {
      // 昵称已经存在，弹出提醒
      ElNotification({
      title: '错误',
      message: '该昵称已经被使用了哦',
      type: 'error',
    })
  }
  // 把响应的结果进行返回，方便后续校验
  return res.data.data === '存在' ? false : true
}
// 校验密码不能为空
const handlePasswordNotNull = () => {
  if(registerFormData.value.registerPassword === '') {
    ElMessage.error('密码不能为空')
  }
}
// 校验确认密码的输入框
const handleCheckRePassword = () => {
  if(registerFormData.value.registerPassword !== registerFormData.value.registerRePassword) {
    ElMessage.error('两次输入的密码不一致')
  }
}
// 处理注册按钮点击事件
const handleRegister = async () => {
  // 校验
  const exists = await handleUniqueNickname()
  if(!exists) {
    // 昵称重复，或为空
    return;
  }
  if(registerFormData.value.registerPassword === '') {
    ElMessage.error('密码不能为空')
    return;
  }
  if(registerFormData.value.registerPassword !== registerFormData.value.registerRePassword) {
    ElMessage.error('两次输入的密码不一致')
    return;
  }
  // 请求
  const res = await registerService({
    nickname: registerFormData.value.registerNickname,
    password: registerFormData.value.registerPassword
  })
  // 注册成功，将页面切换到登录
  if(res.code === 0) {
    ElNotification({
    title: '注册成功',
    message: '请登录',
    type: 'success',
  })
    modeFlag.value = '登录'
    // 刷新页面，因为上面的切换栏绑定的是点击事件，不会随着modeFlag的改变而改变
    Window.href = 'http://localhost:5174/login'
  }
}
// 登录表单的数据
const loginFormData = ref({
  nickname: '',
  password: ''
})
// 使用昵称 + 密码进行登录
const handleNormalLogin = async () => {
  const res = await normalLoginService(loginFormData.value)
  let token = res.data
  if(token) {
    tokenStore.setToken(token)
    // 获取基本信息
    const info = await getBaseUserInfoService()
    baseUserInfo.value.avatar = info.data.avatar || defaultAvatar
    baseUserInfo.value.nickname = info.data.nickname || '游客'
    baseUserInfo.value.email = info.data.email || '------@---'
    // 设置展示信息
    userStore.setDisplay_userInfo(baseUserInfo.value)
    // 设置完整信息
    userStore.setUserInfo(info.data)
    router.push('/')
  }else {
    ElNotification({
      title: '登录失败',
      message: '请确认信息后重试',
      type: 'error',
    })
  }
}
// 点击手机登录
const shapeCodeSrc = ref('')
const handleLinkToPhoneLogin = async () => {
  modeFlag.value = '手机登录'
  const res = await generatorShapeCodeService()  
  // 生成图形验证码
  let imgData = res.data
  let blob = new Blob([imgData], { type: 'image/png'} )
  // 将验证码路径设置成临时URL
  shapeCodeSrc.value = URL.createObjectURL(blob)
  console.log("shapeCodeSrc.value", shapeCodeSrc.value);
  
}
// 手机号登录的表单数据
const phoneLoginFormData = ref({
  phone: '',
  captcha: '',
  phoneCode: ''
})
// 切换验证码
const toggleShapeCode = async () => {
  const res = await generatorShapeCodeService()
  shapeCodeSrc.value = URL.createObjectURL(new Blob([res.data], { type: 'image/png'}))
}
// 发送手机验证码
const phoneVerificationControl = ref({
  totalSeconds: 60,  // 倒计时总秒数
  currentSeconds: 60,  // 当前剩余秒数
})
const timer = ref(null)
const sendPhoneVerification = async () => {
  // 先校验图形验证码是否校验通过
  // 只有两数相等，才发送请求，避免同时开多个定时器
  if(phoneVerificationControl.value.totalSeconds === phoneVerificationControl.value.currentSeconds) {
    if(!phoneLoginFormData.value.phone) {
      ElMessage.error('手机号不能为空')
      return;
    }
    const res = await sendVerificationService(phoneLoginFormData.value)
    if(res.code === 0) {
      ElNotification({
        title: '操作成功',
        message: '验证码已发送',
        type: 'success'
      })
      timer.value = setInterval(() => {
      phoneVerificationControl.value.currentSeconds--
      if(phoneVerificationControl.value.currentSeconds < 0) {
        // 归位，清除
        clearInterval(timer.value)
        timer.value = null   // 清除定时器id,必须有这步操作，否则定时器不会停止
        phoneVerificationControl.value.currentSeconds = phoneVerificationControl.value.totalSeconds
      }
    }, 1000)
    }else {
      ElNotification({
        title: '操作失败',
        message: '图形验证码不匹配，请重新输入',
        type: 'error'
      })
      // 刷新图形验证码
      await toggleShapeCode()
    }
  }  
}
// 页面关闭，清除定时器
onUnmounted(() => {
  clearInterval(timer.value)
  timer.value = null
})

// 中国大陆手机号校验规则
const validatePhoneNumber = (phoneNumber) => {
  if(phoneNumber == null || phoneNumber.trim() == '') {
    return false;
  }
    const reg = /^1[3-9]\d{9}$/;
    return reg.test(phoneNumber);
}
// 手机号登录、注册
const phoneLoginAndRegister = async () => {
  // 先校验手机号是否为正确格式
  let test = validatePhoneNumber(phoneLoginFormData.value.phone)
  if(!test) {
    ElMessage.error('手机号格式错误')
    return;
  }
  const res = await phoneLoginAndRegisterService(phoneLoginFormData.value)
  if(res.code === 0) {
    if(res.data) {
      tokenStore.setToken(res.data)
       // 获取基本信息
      const info = await getBaseUserInfoService()
      baseUserInfo.value.avatar = info.data.avatar || defaultAvatar
      baseUserInfo.value.nickname = info.data.nickname || '游客'
      baseUserInfo.value.email = info.data.email || '------@---'
      // 设置展示信息
      userStore.setDisplay_userInfo(baseUserInfo.value)
      // 设置完整信息
      userStore.setUserInfo(info.data)
      ElNotification({
      title: '操作成功',
      message: '登录成功，欢迎',
      type: 'success'
    })
      router.push('/')
      return;
    }
    ElNotification({
      title: '操作成功',
      message: '注册成功，请登录',
      type: 'success'
    })
  }
}
// 修改密码模块
const retrievePwdFormData = ref({
  phone: '',
  checkCode: '',
  newPassword: ''
})
// 修改密码的短信验证码时间控制
const updatePwdTimer = ref(null)
const updatePwdTimeControl = ref({
  totalSeconds: 10,
  currentSeconds: 10
})
// 发送验证码
const handleGetUpdatePwdCode = async () => {
  if(!retrievePwdFormData.value.phone) {
    ElMessage.error('手机号不能为空')
    return;
  }
  if(updatePwdTimeControl.value.totalSeconds === updatePwdTimeControl.value.currentSeconds) {
    // 发送验证码，这个请求无需带上图形验证码参数
    const res = await sendCodeToPhoneService(retrievePwdFormData.value.phone)
   if(res.code === 0) {
    ElNotification({
      title: '操作成功',
      message: '验证码发送成功',
      type: 'success'
    })
     // 开始倒计时
     updatePwdTimer.value = setInterval(() => {
      updatePwdTimeControl.value.currentSeconds--
      if(updatePwdTimeControl.value.currentSeconds <= 0) {
        // 归位，清除
        clearInterval(updatePwdTimer.value)
        updatePwdTimer.value = null
        updatePwdTimeControl.value.currentSeconds = updatePwdTimeControl.value.totalSeconds
      }
    }, 1000)
   }
  }
}
// 修改密码按钮
const handleUpdatePwd = async () => {
    const res = await updatePwdService(retrievePwdFormData.value)
    if(res.code === 0) {
      ElMessage.success('修改成功')
    }else {
      ElMessage.error('修改失败')
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%;" class="body">
        <div class="content">
        <div class="left">
            <!-- <img src="./asset/img2.png" class="people p-animtion" alt="people">
            <img src="./asset/img1.png" class="sphere s-animtion" alt="sphere"> -->
            <img :src="loginPeopleImg" class="people p-animtion" alt="people">
            <img :src="loginSphereImg" class="sphere s-animtion" alt="sphere">
        </div>
        <div class="right">
            <!-- 只有在登录注册页面才有上方的这个条，这更好条i额样式 -->
            <div class="top" ref="toggleBar" v-if="modeFlag === '登录' || modeFlag === '注册'">
                <div class="top-item">
                    <!-- <span class="top-text" @click="router.replace('/')">首页</span> -->
                    <span class="top-text" @click="router.replace('/')"></span>
                </div>
                <div class="top-item active">
                    <span class="top-text">登录</span>
                </div>
                <div class="top-item">
                    <span class="top-text">注册</span>
                </div>
                <!-- <div class="top-item">
                    <span class="top-text">Help</span>
                </div> -->
            </div>
            <!-- 登录表单 -->
            <div class="form-wrappepr" v-if="modeFlag === '登录'">
                <!-- <h1>Enter Our Plantform</h1> -->
                <h1>欢迎</h1>
                <!-- <input type="text" class="inputs user" placeholder="Enter Email Or Number"> -->
               <div class="userBox">
                <input type="text" class="inputs user" placeholder="昵称" v-model="loginFormData.nickname">
                <span class="iconBox">
                    <svg t="1736392406957" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="4299" width="32" height="32"><path d="M828.1 722.4c-17.3-40.9-42-77.5-73.5-109s-68.2-56.2-109.1-73.5c-10.2-4.3-20.6-8.1-31-11.4 54.5-34.7 90.8-95.7 90.8-164.9 0-107.7-87.6-195.4-195.4-195.4-107.7 0-195.4 87.6-195.4 195.4 0 69.9 36.9 131.3 92.2 165.8-9.6 3.1-19 6.6-28.3 10.5-40.9 17.3-77.5 42-109 73.5s-56.2 68.2-73.5 109c-17.9 42.3-27 87.2-27 133.6h46c0-163.8 133.3-297.1 297.1-297.1S809.1 692.2 809.1 856h46c0-46.4-9.1-91.3-27-133.6zM360.6 363.5c0-82.4 67-149.4 149.4-149.4s149.4 67 149.4 149.4-67 149.4-149.4 149.4c-82.4-0.1-149.4-67.1-149.4-149.4z" p-id="4300" fill="#8a8a8a"></path></svg>
                </span>
               </div>
                
                <!-- <input type="password" class="inputs pwd" placeholder="Password"> -->
                <div class="pwdBox">
                    <input type="password" class="inputs pwd" placeholder="密码" ref="pwdIpt" v-model="loginFormData.password">
                    <span class="iconBox" v-if="!isText" @click="displayPwd">
                        <svg t="1736392878640" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6375" width="32" height="32"><path d="M332.8 729.6l34.133333-34.133333c42.666667 12.8 93.866667 21.333333 145.066667 21.333333 162.133333 0 285.866667-68.266667 375.466667-213.333333-46.933333-72.533333-102.4-128-166.4-162.133334l29.866666-29.866666c72.533333 42.666667 132.266667 106.666667 183.466667 192-98.133333 170.666667-243.2 256-426.666667 256-59.733333 4.266667-119.466667-8.533333-174.933333-29.866667z m-115.2-64c-51.2-38.4-93.866667-93.866667-132.266667-157.866667 98.133333-170.666667 243.2-256 426.666667-256 38.4 0 76.8 4.266667 110.933333 12.8l-34.133333 34.133334c-25.6-4.266667-46.933333-4.266667-76.8-4.266667-162.133333 0-285.866667 68.266667-375.466667 213.333333 34.133333 51.2 72.533333 93.866667 115.2 128l-34.133333 29.866667z m230.4-46.933333l29.866667-29.866667c8.533333 4.266667 21.333333 4.266667 29.866666 4.266667 46.933333 0 85.333333-38.4 85.333334-85.333334 0-12.8 0-21.333333-4.266667-29.866666l29.866667-29.866667c12.8 17.066667 17.066667 38.4 17.066666 64 0 72.533333-55.466667 128-128 128-17.066667-4.266667-38.4-12.8-59.733333-21.333333zM384 499.2c4.266667-68.266667 55.466667-119.466667 123.733333-123.733333 0 4.266667-123.733333 123.733333-123.733333 123.733333zM733.866667 213.333333l29.866666 29.866667-512 512-34.133333-29.866667L733.866667 213.333333z" fill="#707070" p-id="6376"></path></svg>
                    </span>
                    <span class="iconBox" v-else @click="hiddenPwd">
                        <svg t="1736393241672" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6633" width="32" height="32"><path d="M512 298.666667c-162.133333 0-285.866667 68.266667-375.466667 213.333333 89.6 145.066667 213.333333 213.333333 375.466667 213.333333s285.866667-68.266667 375.466667-213.333333c-89.6-145.066667-213.333333-213.333333-375.466667-213.333333z m0 469.333333c-183.466667 0-328.533333-85.333333-426.666667-256 98.133333-170.666667 243.2-256 426.666667-256s328.533333 85.333333 426.666667 256c-98.133333 170.666667-243.2 256-426.666667 256z m0-170.666667c46.933333 0 85.333333-38.4 85.333333-85.333333s-38.4-85.333333-85.333333-85.333333-85.333333 38.4-85.333333 85.333333 38.4 85.333333 85.333333 85.333333z m0 42.666667c-72.533333 0-128-55.466667-128-128s55.466667-128 128-128 128 55.466667 128 128-55.466667 128-128 128z" fill="#707070" p-id="6634"></path></svg>
                    </span>
                </div>
                <span class="tips" @click="modeFlag = '找回密码'">忘记密码？</span>
                <!-- <button>Sigin In</button> -->
                <button @click="handleNormalLogin">登录</button>
                <div class="other-login">
                    <div class="divider">
                        <span class="line"></span>
                        <!-- <span class="divider-text">or continue with</span> -->
                        <span class="divider-text">其他登录方式</span>
                        <span class="line"></span>
                    </div>
                    <div class="other-login-wrapper">
                        <div class="other-login-item" @click="handleLinkToPhoneLogin">
                            <!-- <img src="./asset/WeChat.png" alt="WeChat"> -->
                            <img :src="loginPhoneImg" alt="Phone">
                        </div>
                        <div class="other-login-item">
                            <!-- <img src="./asset/QQ.png" alt="QQ"> -->
                            <img :src="loginQQImg" alt="QQ">
                        </div>
                        <div class="other-login-item">
                            <!-- <img src="./asset/WeChat.png" alt="WeChat"> -->
                            <img :src="loginWechatImg" alt="WeChat">
                        </div>
                    </div>
                </div>
            </div>
            <!-- 注册表单，直接使用手机号进行注册，账号就是后面自己修改的 -->
            <div class="form-wrappepr" v-if="modeFlag === '注册'">
                <h1>请填写个人信息</h1>
               <div class="userBox">
                <input type="text" class="inputs user" placeholder="昵称" v-model="registerFormData.registerNickname" @blur="handleUniqueNickname">
                <span class="iconBox">
                  <svg t="1736941845493" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="4302" width="28" height="28"><path d="M442.181818 418.909091a186.181818 186.181818 0 1 1 0-372.363636 186.181818 186.181818 0 0 1 0 372.363636z m0-46.545455a139.636364 139.636364 0 1 0 0-279.272727 139.636364 139.636364 0 0 0 0 279.272727z m395.636364 581.818182a23.272727 23.272727 0 0 1-23.272727 23.272727H69.818182a23.272727 23.272727 0 0 1-23.272727-23.272727v-46.545454c0-218.507636 177.128727-395.636364 395.636363-395.636364s395.636364 177.128727 395.636364 395.636364v46.545454z m-46.545455-23.272727v-23.272727c0-192.791273-156.299636-349.090909-349.090909-349.090909-192.791273 0-349.090909 156.299636-349.090909 349.090909v23.272727h698.181818z m0-698.181818V186.181818h186.181818v46.545455h-186.181818z m0 186.181818v-46.545455h186.181818v46.545455h-186.181818z m93.090909 186.181818v-46.545454h93.090909v46.545454h-93.090909z" fill="#707070" p-id="4303"></path></svg>
                </span>
               </div>
                <div class="pwdBox">
                    <input type="password" class="inputs pwd" placeholder="密码" ref="pwdIpt" v-model="registerFormData.registerPassword" @blur="handlePasswordNotNull">
                    <span class="iconBox" v-if="!isText" @click="displayPwd">
                        <svg t="1736392878640" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6375" width="32" height="32"><path d="M332.8 729.6l34.133333-34.133333c42.666667 12.8 93.866667 21.333333 145.066667 21.333333 162.133333 0 285.866667-68.266667 375.466667-213.333333-46.933333-72.533333-102.4-128-166.4-162.133334l29.866666-29.866666c72.533333 42.666667 132.266667 106.666667 183.466667 192-98.133333 170.666667-243.2 256-426.666667 256-59.733333 4.266667-119.466667-8.533333-174.933333-29.866667z m-115.2-64c-51.2-38.4-93.866667-93.866667-132.266667-157.866667 98.133333-170.666667 243.2-256 426.666667-256 38.4 0 76.8 4.266667 110.933333 12.8l-34.133333 34.133334c-25.6-4.266667-46.933333-4.266667-76.8-4.266667-162.133333 0-285.866667 68.266667-375.466667 213.333333 34.133333 51.2 72.533333 93.866667 115.2 128l-34.133333 29.866667z m230.4-46.933333l29.866667-29.866667c8.533333 4.266667 21.333333 4.266667 29.866666 4.266667 46.933333 0 85.333333-38.4 85.333334-85.333334 0-12.8 0-21.333333-4.266667-29.866666l29.866667-29.866667c12.8 17.066667 17.066667 38.4 17.066666 64 0 72.533333-55.466667 128-128 128-17.066667-4.266667-38.4-12.8-59.733333-21.333333zM384 499.2c4.266667-68.266667 55.466667-119.466667 123.733333-123.733333 0 4.266667-123.733333 123.733333-123.733333 123.733333zM733.866667 213.333333l29.866666 29.866667-512 512-34.133333-29.866667L733.866667 213.333333z" fill="#707070" p-id="6376"></path></svg>
                    </span>
                    <span class="iconBox" v-else @click="hiddenPwd">
                        <svg t="1736393241672" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6633" width="32" height="32"><path d="M512 298.666667c-162.133333 0-285.866667 68.266667-375.466667 213.333333 89.6 145.066667 213.333333 213.333333 375.466667 213.333333s285.866667-68.266667 375.466667-213.333333c-89.6-145.066667-213.333333-213.333333-375.466667-213.333333z m0 469.333333c-183.466667 0-328.533333-85.333333-426.666667-256 98.133333-170.666667 243.2-256 426.666667-256s328.533333 85.333333 426.666667 256c-98.133333 170.666667-243.2 256-426.666667 256z m0-170.666667c46.933333 0 85.333333-38.4 85.333333-85.333333s-38.4-85.333333-85.333333-85.333333-85.333333 38.4-85.333333 85.333333 38.4 85.333333 85.333333 85.333333z m0 42.666667c-72.533333 0-128-55.466667-128-128s55.466667-128 128-128 128 55.466667 128 128-55.466667 128-128 128z" fill="#707070" p-id="6634"></path></svg>
                    </span>
                </div>
                <div class="againPwdBox">
                    <input type="password" class="inputs pwd" placeholder="确认密码" ref="againPwdIpt" v-model="registerFormData.registerRePassword" @blur="handleCheckRePassword">
                    <span class="iconBox" v-if="!againIsText" @click="displayPwdForAgain">
                        <svg t="1736392878640" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6375" width="32" height="32"><path d="M332.8 729.6l34.133333-34.133333c42.666667 12.8 93.866667 21.333333 145.066667 21.333333 162.133333 0 285.866667-68.266667 375.466667-213.333333-46.933333-72.533333-102.4-128-166.4-162.133334l29.866666-29.866666c72.533333 42.666667 132.266667 106.666667 183.466667 192-98.133333 170.666667-243.2 256-426.666667 256-59.733333 4.266667-119.466667-8.533333-174.933333-29.866667z m-115.2-64c-51.2-38.4-93.866667-93.866667-132.266667-157.866667 98.133333-170.666667 243.2-256 426.666667-256 38.4 0 76.8 4.266667 110.933333 12.8l-34.133333 34.133334c-25.6-4.266667-46.933333-4.266667-76.8-4.266667-162.133333 0-285.866667 68.266667-375.466667 213.333333 34.133333 51.2 72.533333 93.866667 115.2 128l-34.133333 29.866667z m230.4-46.933333l29.866667-29.866667c8.533333 4.266667 21.333333 4.266667 29.866666 4.266667 46.933333 0 85.333333-38.4 85.333334-85.333334 0-12.8 0-21.333333-4.266667-29.866666l29.866667-29.866667c12.8 17.066667 17.066667 38.4 17.066666 64 0 72.533333-55.466667 128-128 128-17.066667-4.266667-38.4-12.8-59.733333-21.333333zM384 499.2c4.266667-68.266667 55.466667-119.466667 123.733333-123.733333 0 4.266667-123.733333 123.733333-123.733333 123.733333zM733.866667 213.333333l29.866666 29.866667-512 512-34.133333-29.866667L733.866667 213.333333z" fill="#707070" p-id="6376"></path></svg>
                    </span>
                    <span class="iconBox" v-else @click="hiddenPwdForAgain">
                        <svg t="1736393241672" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6633" width="32" height="32"><path d="M512 298.666667c-162.133333 0-285.866667 68.266667-375.466667 213.333333 89.6 145.066667 213.333333 213.333333 375.466667 213.333333s285.866667-68.266667 375.466667-213.333333c-89.6-145.066667-213.333333-213.333333-375.466667-213.333333z m0 469.333333c-183.466667 0-328.533333-85.333333-426.666667-256 98.133333-170.666667 243.2-256 426.666667-256s328.533333 85.333333 426.666667 256c-98.133333 170.666667-243.2 256-426.666667 256z m0-170.666667c46.933333 0 85.333333-38.4 85.333333-85.333333s-38.4-85.333333-85.333333-85.333333-85.333333 38.4-85.333333 85.333333 38.4 85.333333 85.333333 85.333333z m0 42.666667c-72.533333 0-128-55.466667-128-128s55.466667-128 128-128 128 55.466667 128 128-55.466667 128-128 128z" fill="#707070" p-id="6634"></path></svg>
                    </span>
                </div>
                <button @click="handleRegister">注册</button>
            </div>
            <!-- 手机号登录页面 -->
            <div class="form-wrappepr" v-if="modeFlag === '手机登录'">
                <h1 style="width: 100%; height: 40px; text-align: left;">手机号登录</h1>
                <div class="userBoxForPhoneLoginPage">
                <input type="text" class="inputs user" placeholder="手机号" v-model="phoneLoginFormData.phone">
                <span class="iconBox">
                    <svg t="1736395601582" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8173" width="32" height="32"><path d="M698.7 64.3H328.8c-53.7 0-97.4 43.7-97.4 97.4v700.9c0 53.7 43.7 97.4 97.4 97.4h369.9c53.7 0 97.4-43.7 97.4-97.4V161.7c0-53.7-43.7-97.4-97.4-97.4z m58.4 798.3c0 32.2-26.2 58.4-58.4 58.4H328.8c-32.2 0-58.4-26.2-58.4-58.4V161.7c0-32.2 26.2-58.4 58.4-58.4h369.9c32.2 0 58.4 26.2 58.4 58.4v700.9z" p-id="8174" fill="#707070"></path><path d="M292.1 784.6h443.4V220.1H292.1v564.5z m19.4-545.1H716v525.6H311.5V239.5zM513.8 804.3c-26.8 0-48.6 21.8-48.6 48.6s21.8 48.6 48.6 48.6 48.6-21.8 48.6-48.6-21.8-48.6-48.6-48.6z m0 77.8c-16.1 0-29.2-13.1-29.2-29.2s13.1-29.2 29.2-29.2 29.2 13.1 29.2 29.2-13.1 29.2-29.2 29.2z" p-id="8175" fill="#707070"></path></svg>
                </span>
               </div>
                <div class="shapeVerification" style="display: flex;">
                    <input type="text" class="inputs pwd" placeholder="验证" v-model="phoneLoginFormData.captcha">
                    <!-- 这里不放图标 -->
                    <!-- <span class="iconBox">
                        <svg t="1736397052867" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="9315" width="26" height="26"><path d="M943.1 172c-2.4-0.2-245.1-25.3-413.8-147.8-5.1-3.7-11-5.6-17.3-5.6-6.2 0-12.2 1.9-17.3 5.6C326.9 146 83.3 171.8 80.9 172c-15.2 1.4-26.6 14.1-26.6 29.3 0 6.7 0.6 165.8 54.8 344.4 32.1 105.8 76.4 196.4 131.9 269.2 70.3 92.3 158.5 156 262 189.2 2.9 0.9 5.9 1.4 9 1.4s6.1-0.5 8.9-1.4c103.6-33.2 191.7-96.8 262-189.2 55.4-72.7 99.8-163.2 131.9-269.2 54.1-178.6 54.8-337.7 54.8-344.4C969.7 186.1 958.3 173.5 943.1 172zM910.1 227.2l-0.1 1.6c-2.9 58.1-13.4 174.4-51.4 299.9-66.7 220.1-183.1 360.1-346 416.1L512 945l-0.6-0.2C349 888.9 232.7 749.4 165.8 530.1c-39.8-130.5-49.4-254.2-51.8-301.4l-0.1-1.6 1.5-0.2c70.6-10.3 250.5-44.8 395.5-142.4l0.9-0.7 1 0.7C658 182.1 837.9 216.6 908.5 227L910.1 227.2z" p-id="9316" fill="#707070"></path><path d="M641.8 351 467 580.3l-89-76.1c-5.3-4.5-12.1-7-19.1-7-8.6 0-16.8 3.7-22.4 10.3-10.5 12.3-9.1 31 3.3 41.5l112.7 96.4c5.2 4.4 12.4 7 19.6 7 0.9 0 1.8 0 2.7-0.1 8-0.8 15.4-5 20.3-11.4l193.7-254c4.8-6.3 6.8-14 5.7-21.8-1-7.8-5.1-14.7-11.3-19.5C670.1 335.6 651.6 338.1 641.8 351z" p-id="9317" fill="#707070"></path></svg>
                    </span> -->
                    <div class="checkCodeBox" style="width: 200px;height: 60px; margin-left: 30px;border-radius: 5px; overflow: hidden;">
                      <img :src="shapeCodeSrc" alt="验证码" style="width: 100%; height: 100%;" @click="toggleShapeCode">
                    </div>
                </div>
                <div class="phoneVerification">
                    <input type="text" class="inputs pwd" placeholder="手机验证码" v-model="phoneLoginFormData.phoneCode">
                    <span class="iconBox">
                        <svg t="1736397066377" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="9574" width="32" height="32"><path d="M535.912619 487.919559 535.912619 335.071382l103.370299 0c11.04659 0 19.999496-8.952906 19.999496-19.999496 0-11.04659-8.952906-19.999496-19.999496-19.999496L535.912619 295.072389 535.912619 183.078689l103.370299 0c11.04659 0 19.999496-8.952906 19.999496-19.999496 0-11.04659-8.952906-19.999496-19.999496-19.999496L535.912619 143.079696 535.912619 91.082438c0-11.04659-8.952906-19.999496-19.999496-19.999496-11.04659 0-19.999496 8.952906-19.999496 19.999496l0 396.83712c-120.800273 10.18599-215.989239 111.74299-215.989239 235.133252 0 130.126686 105.86205 235.988736 235.988736 235.988736s235.988736-105.86205 235.988736-235.988736C751.901859 599.662549 656.712893 498.105548 535.912619 487.919559zM515.913123 919.042553c-108.073414 0-195.990766-87.917352-195.990766-195.990766 0-108.069321 87.917352-195.990766 195.990766-195.990766s195.990766 87.921445 195.990766 195.990766C711.903889 831.125201 623.986537 919.042553 515.913123 919.042553z" fill="#707070" p-id="9575"></path></svg>
                    </span>
                </div>
                <div>
                  <span style="display: block; color: orange; cursor: pointer;"  @click="sendPhoneVerification">
                    {{ phoneVerificationControl.totalSeconds === phoneVerificationControl.currentSeconds ? '发送验证码' : '验证码发送成功, ' + phoneVerificationControl.currentSeconds + '秒后可重新发送' }}
                  </span>
                </div>
                <button @click="phoneLoginAndRegister">登录</button>
                <span style="display: block;width: 60px; height: 30px;margin-top: 50px; margin-left: 10px; font-size: 16px;text-align: center; line-height: 30px;">
                        <div @click="modeFlag = '登录'" style="width: 100%; height: 100%;background-color: transparent; border-radius: 3px;margin-top: 5px;color: rgb(110, 106,106);cursor: pointer;">返回</div>
                    </span>
            </div>
            <!-- 找回密码页面 -->
            <div class="form-wrappepr" v-if="modeFlag === '找回密码'">
                <h1>找回密码</h1>
               <div class="userBox">
                <input type="text" class="inputs user" placeholder="手机号" v-model="retrievePwdFormData.phone">
                <span class="iconBox">
                    <svg t="1736395601582" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="8173" width="32" height="32"><path d="M698.7 64.3H328.8c-53.7 0-97.4 43.7-97.4 97.4v700.9c0 53.7 43.7 97.4 97.4 97.4h369.9c53.7 0 97.4-43.7 97.4-97.4V161.7c0-53.7-43.7-97.4-97.4-97.4z m58.4 798.3c0 32.2-26.2 58.4-58.4 58.4H328.8c-32.2 0-58.4-26.2-58.4-58.4V161.7c0-32.2 26.2-58.4 58.4-58.4h369.9c32.2 0 58.4 26.2 58.4 58.4v700.9z" p-id="8174" fill="#707070"></path><path d="M292.1 784.6h443.4V220.1H292.1v564.5z m19.4-545.1H716v525.6H311.5V239.5zM513.8 804.3c-26.8 0-48.6 21.8-48.6 48.6s21.8 48.6 48.6 48.6 48.6-21.8 48.6-48.6-21.8-48.6-48.6-48.6z m0 77.8c-16.1 0-29.2-13.1-29.2-29.2s13.1-29.2 29.2-29.2 29.2 13.1 29.2 29.2-13.1 29.2-29.2 29.2z" p-id="8175" fill="#707070"></path></svg>
                </span>
               </div>
               <div class="phoneVerification">
                    <input type="text" class="inputs pwd" placeholder="手机验证码" v-model="retrievePwdFormData.checkCode">
                    <span class="iconBox">
                        <svg t="1736397066377" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="9574" width="32" height="32"><path d="M535.912619 487.919559 535.912619 335.071382l103.370299 0c11.04659 0 19.999496-8.952906 19.999496-19.999496 0-11.04659-8.952906-19.999496-19.999496-19.999496L535.912619 295.072389 535.912619 183.078689l103.370299 0c11.04659 0 19.999496-8.952906 19.999496-19.999496 0-11.04659-8.952906-19.999496-19.999496-19.999496L535.912619 143.079696 535.912619 91.082438c0-11.04659-8.952906-19.999496-19.999496-19.999496-11.04659 0-19.999496 8.952906-19.999496 19.999496l0 396.83712c-120.800273 10.18599-215.989239 111.74299-215.989239 235.133252 0 130.126686 105.86205 235.988736 235.988736 235.988736s235.988736-105.86205 235.988736-235.988736C751.901859 599.662549 656.712893 498.105548 535.912619 487.919559zM515.913123 919.042553c-108.073414 0-195.990766-87.917352-195.990766-195.990766 0-108.069321 87.917352-195.990766 195.990766-195.990766s195.990766 87.921445 195.990766 195.990766C711.903889 831.125201 623.986537 919.042553 515.913123 919.042553z" fill="#707070" p-id="9575"></path></svg>
                    </span>
                </div>
                <div class="pwdBox">
                    <input type="password" class="inputs pwd" placeholder="请输入新密码" ref="pwdIpt" v-model="retrievePwdFormData.newPassword">
                    <span class="iconBox" v-if="!isText" @click="displayPwd">
                        <svg t="1736392878640" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6375" width="32" height="32"><path d="M332.8 729.6l34.133333-34.133333c42.666667 12.8 93.866667 21.333333 145.066667 21.333333 162.133333 0 285.866667-68.266667 375.466667-213.333333-46.933333-72.533333-102.4-128-166.4-162.133334l29.866666-29.866666c72.533333 42.666667 132.266667 106.666667 183.466667 192-98.133333 170.666667-243.2 256-426.666667 256-59.733333 4.266667-119.466667-8.533333-174.933333-29.866667z m-115.2-64c-51.2-38.4-93.866667-93.866667-132.266667-157.866667 98.133333-170.666667 243.2-256 426.666667-256 38.4 0 76.8 4.266667 110.933333 12.8l-34.133333 34.133334c-25.6-4.266667-46.933333-4.266667-76.8-4.266667-162.133333 0-285.866667 68.266667-375.466667 213.333333 34.133333 51.2 72.533333 93.866667 115.2 128l-34.133333 29.866667z m230.4-46.933333l29.866667-29.866667c8.533333 4.266667 21.333333 4.266667 29.866666 4.266667 46.933333 0 85.333333-38.4 85.333334-85.333334 0-12.8 0-21.333333-4.266667-29.866666l29.866667-29.866667c12.8 17.066667 17.066667 38.4 17.066666 64 0 72.533333-55.466667 128-128 128-17.066667-4.266667-38.4-12.8-59.733333-21.333333zM384 499.2c4.266667-68.266667 55.466667-119.466667 123.733333-123.733333 0 4.266667-123.733333 123.733333-123.733333 123.733333zM733.866667 213.333333l29.866666 29.866667-512 512-34.133333-29.866667L733.866667 213.333333z" fill="#707070" p-id="6376"></path></svg>
                    </span>
                    <span class="iconBox" v-else @click="hiddenPwd">
                        <svg t="1736393241672" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6633" width="32" height="32"><path d="M512 298.666667c-162.133333 0-285.866667 68.266667-375.466667 213.333333 89.6 145.066667 213.333333 213.333333 375.466667 213.333333s285.866667-68.266667 375.466667-213.333333c-89.6-145.066667-213.333333-213.333333-375.466667-213.333333z m0 469.333333c-183.466667 0-328.533333-85.333333-426.666667-256 98.133333-170.666667 243.2-256 426.666667-256s328.533333 85.333333 426.666667 256c-98.133333 170.666667-243.2 256-426.666667 256z m0-170.666667c46.933333 0 85.333333-38.4 85.333333-85.333333s-38.4-85.333333-85.333333-85.333333-85.333333 38.4-85.333333 85.333333 38.4 85.333333 85.333333 85.333333z m0 42.666667c-72.533333 0-128-55.466667-128-128s55.466667-128 128-128 128 55.466667 128 128-55.466667 128-128 128z" fill="#707070" p-id="6634"></path></svg>
                    </span>
                </div>
                <div>
                  <span style="display: block; color: orange;cursor: pointer;" @click="handleGetUpdatePwdCode">{{ updatePwdTimeControl.currentSeconds === updatePwdTimeControl.totalSeconds ? '发送验证码' : '验证码发送成功,' + updatePwdTimeControl.currentSeconds + '秒后可重新发送' }}</span>
                </div>
                <button @click="handleUpdatePwd">确定</button>
                <span style="display: block;width: 60px; height: 30px;margin-top: 50px; margin-left: 10px; font-size: 16px;text-align: center; line-height: 30px;">
                        <div @click="handleFindPwdBack" style="width: 100%; height: 100%;background-color: transparent; border-radius: 3px;margin-top: 5px;color: rgb(110, 106,106);cursor: pointer;">返回</div>
                    </span>
            </div>
        </div>
    </div>
    </div>
</template>

<style scoped>
:root {
  font-size: 15px;
}
.body {
    user-select: none;
    margin: 0;
    min-height: 100vh;
    background-color: #abc6f8;
    background-image: radial-gradient(closest-side, rgb(255, 255, 255), rgba(235, 105, 78, 0)), radial-gradient(closest-side, rgb(250, 203, 203), rgba(243, 11, 164, 0)), radial-gradient(closest-side, rgb(237, 252, 202), rgba(254, 234, 131, 0)), radial-gradient(closest-side, rgb(197, 248, 241), rgba(170, 142, 245, 0)), radial-gradient(closest-side, rgb(206, 200, 243), rgba(248, 192, 147, 0));
    background-size: 130vmax 130vmax, 80vmax 80vmax, 90vmax 90vmax, 110vmax 110vmax, 90vmax 90vmax;
    background-position: -80vmax -80vmax, 60vmax -30vmax, 10vmax 10vmax, -30vmax -10vmax, 50vmax 50vmax;
    background-repeat: no-repeat;
    animation: 10s movement linear infinite;
}
.body::after {
    content: "";
    display: block;
    position: fixed;
    width: 100%;
    height: 100%;
    top: 0;
    left: 0;
    backdrop-filter: blur(10px);
    -webkit-backdrop-filter: blur(10px);
}
.content {
  width: 90vw;
  height: 90vh;
  position: absolute;
  left: 50%;
  top: 50%;
  transform: translate(-50%, -50%);
  z-index: 1;
  border-radius: 30px;
  background: rgba(255, 255, 255, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.18);
  display: flex;
}
.content .left {
  flex: 1;
  position: relative;
}
.content .left .sphere {
  position: absolute;
  left: 30%;
  width: 90%;
  z-index: 1;
  animation: sphereAnimation 2s;
  animation-fill-mode: forwards;
  animation-timing-function: ease;
}
.content .left .people {
  position: absolute;
  left: -50%;
  top: 20%;
  width: 70%;
  z-index: 2;
  /* z-index: 10; */
}
.content .left .p-animtion {
  animation: peopleAnimation 2s;
  animation-fill-mode: forwards;
  animation-timing-function: ease;
}
.content .left .p-other-animtion {
  animation-name: pOtherAnimation;
  animation-direction: alternate;
  animation-timing-function: linear;
  animation-iteration-count: infinite;
  animation-duration: 3s;
}
.content .left .s-animtion {
  animation: sphereAnimation 2s;
  animation-fill-mode: forwards;
  animation-timing-function: ease;
}
.content .left .s-other-animtion {
  animation-name: sOtherAnimation;
  animation-direction: alternate;
  animation-timing-function: linear;
  animation-iteration-count: infinite;
  animation-duration: 3s;
}
.content .right {
  flex: 1;
  position: relative;
  z-index: 12;
}
.content .right .top {
  width: 80%;
  margin-left: 38px;
  color: rgb(51, 52, 124);
  font-size: 20px;
  font-weight: 600;
  font-family: "Century Gothic", Times, serif;
  position: absolute;
  left: 50%;
  top: 5%;
  transform: translate(-50%, 0);
}
.content .right .top .top-item {
  float: left;
  width: 150px;
  height: 40px;
  line-height: 40px;
  text-align: center;
  margin-right: 10px;
  transition: 0.5s;
}
.content .right .top .top-item:hover {
  border: 0;
  background-color: #fff;
  border-radius: 50px;
  cursor: pointer;
  box-shadow: -20px 10px 32px 1px rgba(182, 183, 185, 0.37);
}
/**修改top-text样式，使其充满真个item,这样js事件才不会受影响,否则span没有填满item,会导致委托的父级不一致 */
.content .right .top .top-item .top-text {
    display: block;
    width: 100%;
    height: 100%;
    border-radius: inherit;
}
/**激活状态 */
.content .right .top .top-item.active {
    border: 0;
    background-color: #fff;
    border-radius: 50px;
    /* color: skyblue; */
    box-shadow: -20px 10px 32px 1px rgba(182, 183, 185, 0.37);
}
.content .right .form-wrappepr {
  width: 60%;
  position: absolute;
  left: 50%;
  top: 50%;
  transform: translate(-50%, -50%);
  text-align: right;
}
.content .right .form-wrappepr h1 {
  float: left;
  font-family: "Century Gothic", Times, serif;
  margin: 30px 0;
}
.content .right .form-wrappepr .inputs {
  display: block;
  width: 100%;
  height: 70px;
  margin: 30px 0;
  border-radius: 10px;
  border: 0;
  background-color: rgb(210, 223, 237);
  color: rgb(80, 82, 84);
  font-family: "Century Gothic", Times, serif;
  outline: none;
  padding: 20px;
  box-sizing: border-box;
  font-size: 20px;
}
.userBox,
.pwdBox {
    position: relative;
}
.userBox .iconBox {
    position: absolute;
    top: 118px;
    right: 15px;
}
.pwdBox .iconBox {
    cursor: pointer;
    position: absolute;
    top: 21px;
    right: 15px;
}
/**注册页面独有的样式 */
.againPwdBox {
    position: relative;
}
.againPwdBox .iconBox {
    position: absolute;
    cursor: pointer;
    top: 17px;
    right: 15px;
}
/**手机登录独有的样式 */
/* .userBoxForPhoneLoginPage {
    height: 60px;
} */ 
 .userBoxForPhoneLoginPage {
    position: relative;
 }
 .userBoxForPhoneLoginPage .iconBox {
    position: absolute;
    top: 115px;
    right: 15px;
 }
.shapeVerification {
    position: relative;
}
.shapeVerification .checkCodeBox {
    /* position: absolute;
    top: 0;
    right: 0; */
    transform: translateY(35px);
    cursor: pointer;
}
.shapeVerification .iconBox {
    position: absolute;
    top: 0;
    right: 15px;
}
.phoneVerification {
    position: relative;
}
.phoneVerification .iconBox {
    position: absolute;
    top: 17px;
    right: 15px;
}
.content .right .form-wrappepr .tips {
  display: block;
  margin-top: -15px;
  color: rgb(160, 170, 182);
  cursor: pointer;
}
.content .right .form-wrappepr button {
  width: 100%;
  height: 50px;
  background-color: rgb(68, 96, 241);
  border-radius: 10px;
  font-size: 15px;
  color: #fff;
  border: 0;
  font-weight: 600;
  margin: 30px 0;
  cursor: pointer;
  box-shadow: -20px 28px 42px 0 rgba(62, 145, 255, 0.37);
  font-family: "Century Gothic", Times, serif;
}
.content .right .form-wrappepr .other-login .divider {
  width: 100%;
  margin: 20px 0;
  text-align: center;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.content .right .form-wrappepr .other-login .divider .line {
  display: inline-block;
  max-width: 35%;
  width: 35%;
  flex: 1;
  height: 1px;
  background-color: rgb(162, 172, 185);
}
.content .right .form-wrappepr .other-login .divider .divider-text {
  vertical-align: middle;
  margin: 0px 20px;
  display: inline-block;
  width: 150px;
  color: rgb(162, 172, 185);
  white-space: normal;
}
.content .right .form-wrappepr .other-login .other-login-wrapper {
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
}
.content .right .form-wrappepr .other-login .other-login-wrapper .other-login-item {
  width: 70px;
  padding: 10px;
  text-align: center;
  border-radius: 10px;
  cursor: pointer;
  font-weight: 600;
  color: rgb(51, 49, 116);
  margin: 0 10px;
  transition: 0.4s;
}
.content .right .form-wrappepr .other-login .other-login-wrapper .other-login-item img {
  width: 40px;
  height: 40px;
  vertical-align: middle;
}
.content .right .form-wrappepr .other-login .other-login-wrapper .other-login-item span {
  vertical-align: middle;
}
.content .right .form-wrappepr .other-login .other-login-wrapper .other-login-item:hover {
  width: 80px;
  height: 50%;
  background-color: #fff;
  border: 0;
  box-shadow: -20px 10px 32px 1px rgba(182, 183, 185, 0.37);
}

@keyframes movement {
  0%, 100% {
    background-size: 130vmax 130vmax, 80vmax 80vmax, 90vmax 90vmax, 110vmax 110vmax, 90vmax 90vmax;
    background-position: -80vmax -80vmax, 60vmax -30vmax, 10vmax 10vmax, -30vmax -10vmax, 50vmax 50vmax;
  }
  25% {
    background-size: 100vmax 100vmax, 90vmax 90vmax, 100vmax 100vmax, 90vmax 90vmax, 60vmax 60vmax;
    background-position: -60vmax -90vmax, 50vmax -40vmax, 0vmax -20vmax, -40vmax -20vmax, 40vmax 60vmax;
  }
  50% {
    background-size: 80vmax 80vmax, 110vmax 110vmax, 80vmax 80vmax, 60vmax 60vmax, 80vmax 80vmax;
    background-position: -50vmax -70vmax, 40vmax -30vmax, 10vmax 0vmax, 20vmax 10vmax, 30vmax 70vmax;
  }
  75% {
    background-size: 90vmax 90vmax, 90vmax 90vmax, 100vmax 100vmax, 90vmax 90vmax, 70vmax 70vmax;
    background-position: -50vmax -40vmax, 50vmax -30vmax, 20vmax 0vmax, -10vmax 10vmax, 40vmax 60vmax;
  }
}
@keyframes sphereAnimation {
  0% {
    width: 10%;
  }
  100% {
    width: 90%;
    transform: translate(-30%, 5%);
  }
}
@keyframes peopleAnimation {
  0% {
    width: 40%;
  }
  100% {
    width: 70%;
    transform: translate(90%, -10%);
  }
}
@keyframes pOtherAnimation {
  0% {
    transform: translate(90%, -10%);
  }
  100% {
    transform: translate(90%, -15%);
  }
}
@keyframes sOtherAnimation {
  0% {
    transform: translate(-30%, 5%);
  }
  100% {
    transform: translate(-30%, 10%);
  }
}/* sourceMappingURL=style.css.map */
</style>