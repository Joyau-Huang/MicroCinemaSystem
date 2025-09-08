<script setup>
import { onBeforeUnmount, ref, shallowRef, onMounted } from 'vue'
// wangEditor
import '@wangeditor/editor/dist/css/style.css' // 引入 css
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { addAppealService, getAppealService, recallService } from '@/api/appeal.js'
import { useUserStore } from '@/stores';
const userStore = useUserStore()
const info = ref({
  userId: userStore.userInfo.id,
  content: ''
})
const drawer = ref(false)
// 富文本编辑器
// 编辑器实例，必须用 shallowRef
const editorRef = shallowRef()
const mode = ref('default')
const toolbarConfig = {}
const editorConfig = {
  placeholder: '请输入邮件内容...',
  MENU_CONF: {
    uploadImage: {
      fieldName: 'file',  // 与后端接收的参数名称一致，且表示传递的类型是一个文件，详情可以到网络中抓取这个请求
      server: '/api/common/uploadToEmailPic', // 后端接口地址,这里需要加上/api,否则不会代理，导致跨域或404
      customInsert(res, insertFn) {
        // res 即服务端的返回结果
        console.log('图片上传，服务端返回的结果： ', res);
        let url = res.data
        insertFn(url)
      }
    },
    // 视频配置
    uploadVideo: {
      fieldName: 'file',
      server: '/api/common/uploadToEmailPic',
      // 单个文件的最大体积限制，默认为 10M
      maxFileSize: 150 * 1024 * 1024, // 190M,后端真实限制最大大小为200MB
      customInsert(res, insertFn) {
        let url = res.data
        insertFn(url)
      }
    }
  }
}
// 组件销毁时，也及时销毁编辑器
onBeforeUnmount(() => {
  const editor = editorRef.value
  if (editor == null) return
  editor.destroy()
})
const handleCreated = (editor) => {
  editorRef.value = editor // 记录 editor 实例，重要！
}
// 提交数据
const submit = () => {
  ElMessageBox.confirm(
    '你确认提交该申诉吗',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'success'
    }
  ).then(async () => {
    const res = await addAppealService(info.value)
    if (res.code === 0) {
      ElMessage.success('感谢您的申诉，我们将持续改进服务')
      getAllAppeal()
    }
  }).catch(() => { })
}
// 清空内容
const clearContent = () => {
  ElMessageBox.confirm(
    '你确定要清空编辑器中的内容吗',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(() => {
    info.value.content = ''
  }).catch(() => { })
}
// 获取我的全部未删除的提交记录
const appealList = ref([])
const getAllAppeal = async () => {
  const res = await getAppealService(userStore.userInfo.id)
  if (res.code === 0) {
    appealList.value = res.data
  }
}
// 点击查看详情
const currentAppeal = ref({})
const handleShowDetail = (item) => {
  drawer.value = true
  currentAppeal.value = item
}
// 撤回
const handleRecall = (id) => {
  ElMessageBox.confirm(
    '你确定要撤回这条申诉吗?该申诉如果没有处理完成，将被直接删除，不再做处理，如果申诉已经处理完成，将直接删除记录，无任何影响✨',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async() => {
    const res = await recallService(id)
    if(res.code === 0) {
      ElMessage.success('操作成功')
      getAllAppeal()
    }
  }).catch(() => {})
}
onMounted(() => {
  getAllAppeal()
})
</script>

<template>
  <el-scrollbar>
    <div style="width: 100%; height: 100%; padding: 20px 15px; background-color: #fff;">
      <!-- 文本编辑器位置 -->
      <main>
        <div class="editorContainer" style="border: 1px solid #ccc; font-size: 16px;">
          <Toolbar style="border-bottom: 1px solid #ccc" :editor="editorRef" :defaultConfig="toolbarConfig"
            :mode="mode" />
          <Editor style="height: 500px; overflow-y: hidden;" v-model="info.content" :defaultConfig="editorConfig"
            :mode="mode" @onCreated="handleCreated" />
        </div>
        <div style="width: 100%; margin: 30px 0px; display: flex; justify-content: center;">
          <div>
            <el-button type="primary" plain size="large" style="margin-right: 20px;"
              @click="clearContent">清空内容</el-button>
            <el-button type="primary" size="large" @click="submit">确认提交</el-button>
          </div>
        </div>
      </main>

      <section style="width: 100%; padding: 20px 30px;">
        <p style="font-size: 18px;">我的申诉</p>
        <ul style="width: 100%; min-height: 300px;" v-if="appealList.length > 0">
          <li v-for="item in appealList" class="infoItem">
            <div class="itemLeft" @click="handleShowDetail(item)">
              <span style="color: green; margin-right: 30px;" v-if="item.finished">已处理</span>
              <span style="color: red; margin-right: 30px;" v-else>处理中</span>
              {{ item.createTime }}的提交
            </div>
            <div>
              <el-button type="danger" size="large" style="margin-right: 30px;" @click="handleRecall(item.id)">撤回</el-button>
            </div>
          </li>
        </ul>
        <el-empty v-else description="暂无申诉"></el-empty>
      </section>
      <!-- 申诉详情 -->
      <el-drawer v-model="drawer" title="申诉详情" direction="ltr" size="60%" :with-header="true">
        <div style="width: 100%; min-height: 20px; border: 1px solid #ccc; border-radius: 8px; padding: 20px 15px; font-size: 17px; color: rgba(1,1,1,.5);">
          <div style="margin-bottom: 10px;">提交时间：<span>{{ currentAppeal.createTime }}</span> </div>
          <div style="margin-bottom: 10px;">内容</div>
          <div style="margin-top: 5px; margin-bottom: 20px; padding: 20px 15px;" class="bgc" v-html="currentAppeal.content"></div>
        </div>
      </el-drawer>
    </div>
  </el-scrollbar>

</template>

<style scoped>
* {
  user-select: none;
}
.bgc {
  background-color: rgba(220, 244, 240, 0.5);
}
.itemLeft {
  width: 80%;
  height: 100%;
  padding-left: 30px;
  border-radius: inherit;
  background-color: rgba(26, 243, 145, 0.1);
  transition: all .3s;
}

.itemLeft:hover {
  animation: itemMove .5s linear;
}

.infoItem {
  width: 100%;
  height: 60px;
  margin-top: 50px;
  border-radius: 5px;
  margin-bottom: 15px;
  line-height: 60px;
  font-size: 17px;
  cursor: pointer;
  transition: all .5s;
  display: flex;
  justify-content: space-between;
  border-radius: 8px;
}

@keyframes itemMove {
  from {
    transform: translateX(0);
  }

  50% {
    transform: translateX(15px);
  }

  to {
    transform: translateX(0);
  }
}

.UpperFather {
  flex: 1;
  height: 100%;
  padding: 20px 15px 0 15px;
  margin-bottom: 30px;
  border-right: 1px solid #ccc;
}

.lowerFather {
  flex: 1;
  height: 100%;
  background-color: #fff;
  border: 1px solid black;
}
</style>