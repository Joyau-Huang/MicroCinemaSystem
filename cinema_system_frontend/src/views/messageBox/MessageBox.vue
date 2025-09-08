<script setup>
import { onBeforeUnmount, ref, shallowRef, onMounted } from 'vue'
import { useHeightStore } from '@/stores';
import { More, Delete } from '@element-plus/icons-vue'
// wangEditor
import '@wangeditor/editor/dist/css/style.css' // 引入 css
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { submitAnInfoService, getMyRecordsService, deleteRecordService } from '@/api/infoSubmit.js'
const heightStore = useHeightStore()
import { useUserStore } from '@/stores';
const userStore = useUserStore()
const info = ref({
  empId: userStore.userInfo.id,
  content: '',
  remark: ''
})
// 记录我的提交记录,注意，这里的角色必须是影厅管理员,结果按照提交时间降序排列
const myRecords = ref([])
// 获取我的未删除提交记录
const getMyRecords = async () => {
  const res = await getMyRecordsService(userStore.userInfo.id)
  if (res.code === 0) {
    myRecords.value = res.data
  }
}
onMounted(() => {
  getMyRecords()
})
// 富文本编辑器
// 编辑器实例，必须用 shallowRef
const editorRef = shallowRef()
const mode = ref('default')
const toolbarConfig = {}
const editorConfig = {
  placeholder: '请输入...',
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
  if (info.value.remark == null || info.value.remark == '') {
    ElMessage.info('请添加备注')
    return;
  }
  ElMessageBox.confirm(
    '你确定要向上级提交这份内容吗',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'success'
    }
  ).then(async () => {
    const res = await submitAnInfoService(info.value)
    if (res.code === 0) {
      ElMessage.success('提交成功')
      getMyRecords()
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
    info.value.remark = ''
    info.value.content = ''
  }).catch(() => { })
}

// 删除一条记录
const handleClickDelete = (id) => {
  ElMessageBox.confirm(
    '该删除操作会删除您本地的提交记录，但是管理端仍然存在这份记录，您是否确认要将其删除',
    '提示',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    // 删除
    const res = await deleteRecordService(id)
    if (res.code === 0) {
      ElMessage.success('删除成功')
      getMyRecords()
    }
  }).catch(() => { })
}

// 查看详情
const drawer = ref(false)
const currentItem = ref({})
const showDetail = (item) => {
  drawer.value = true
  currentItem.value = item
}
</script>

<template>
  <el-scrollbar :height="heightStore.height.messageBoxHeight">
    <div style="width: 100%; height: 100%; padding: 20px 15px;">
      <!-- 文本编辑器位置 -->
      <main>
        <!-- 备注 -->
        <el-input v-model="info.remark" placeholder="此处添加备注, 必填项"
          style="height: 40px; font-size: 17px; margin-bottom: 20px;"></el-input>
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
        <p style="font-size: 18px;">我的提交记录</p>
        <div v-if="myRecords.length > 0">
          <ul style="width: 100%;">
            <li v-for="item in myRecords" class="infoItem">
              <div style="width: 100%; height: 100%; display: flex; justify-content: space-between;">
                <div class="left">
                  <p>{{ item.remark }}</p>
                </div>
                <div class="right">
                  <div v-if="item.finished == 0">
                    <span style="color: yellowgreen;">待审核</span>
                    <span style="margin-left: 30px;">提交时间: {{ item.createTime }}</span>
                  </div>
                  <div v-else-if="item.finished == 1" style="display: flex; flex-direction: column; justify-content: space-between;">
                    <div><span style="color: green;">审核通过</span> <span style="margin-left: 30px;">处理时间: {{
                        item.finishTime }}</span>
                    </div>
                  </div>
                  <div v-else>
                    <span style="color: red;">已驳回</span>
                    <span style="margin-left: 30px;">处理时间: {{ item.createTime }}</span>
                  </div>
                </div>
                <div class="iconBox">
                  <div>
                    <el-button size="large" type="primary" circle :icon="More" @click="showDetail(item)"></el-button>
                    <el-button size="large" type="danger" circle :icon="Delete"
                      @click="handleClickDelete(item.id)"></el-button>
                  </div>
                </div>
              </div>
            </li>
          </ul>
        </div>
        <div v-else>
          <el-empty description="暂无提交记录"></el-empty>
        </div>
        <!-- 抽屉，展示详情数据 -->
        <el-drawer v-model="drawer" title="内容详情" direction="ltr" size="80%" :with-header="true">
         <div class="drawerDiy">
          <div><span style="font-size: 18px;">备注：</span> <span class="remark">{{ currentItem.remark }}</span></div>
          <div v-if="currentItem.finished == 2" style="margin-top: 20px;"><span style="font-size: 18px;">驳回原因: {{ currentItem.reason }}</span></div>
          <div style="margin-top: 20px;"><span style="font-size: 18px;">内容</span>
            <div class="drawerContent" v-html="currentItem.content"></div>
          </div>
         </div>
        </el-drawer>
      </section>
    </div>
  </el-scrollbar>

</template>

<style scoped>
* {
  user-select: none;
}
/**自定义抽屉样式 */
.remark {
  color: rgb(84, 231, 231);
}
.drawerDiy {
  font-size: 18px;
  color: rgb(37, 37, 37);
}
.drawerContent {
  border: 1px solid rgb(89, 89, 90); 
  min-height: 50px; 
  border-radius: 5px; 
  margin-top: 8px; 
  padding: 15px 20px;
}
.left,
.right,
.iconBox {
  padding-left: 15px;
  /* border: 1px solid red; */
  border-radius: 5px;
  height: 100%;
}

.left {
  margin-right: 10px;
  flex: 10;
  overflow: hidden;
}

.right {
  margin-right: 10px;
  flex: 5;
}

.iconBox {
  flex: 1;
  padding-left: 0;
  padding-right: 10px;
}

.infoItem {
  width: 100%;
  height: 60px;
  background-color: rgb(200, 235, 232);
  margin-top: 50px;
  border-radius: 5px;
  margin-bottom: 15px;
  cursor: pointer;
  box-shadow: rgba(149, 157, 165, 0.2) 0px 8px 24px;
  font-size: 17px;
  line-height: 60px;
}

.infoItem:hover {
  animation: itemInfoMove .5s ease-in-out;
}

@keyframes itemInfoMove {
  from {
    transform: translateY(-0px);
  }

  50% {
    transform: translateY(-5px);
  }

  to {
    transform: translateY(0);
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