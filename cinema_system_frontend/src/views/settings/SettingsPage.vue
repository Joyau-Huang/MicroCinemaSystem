<script setup>
import { ref, onMounted, nextTick, onUnmounted } from 'vue'
import { useShortcutKeys, useHeightStore, useUserStore } from '@/stores';
import { Plus, Delete, CopyDocument } from '@element-plus/icons-vue'
import {
  getAllKeyWordsService,
  addKeyWordService,
  deleteKeyWordService,
  batchImportKeywordsSevice,
  lbtUploadService,
  saveLbtService,
  getAllLbtService,
  getAllNoticeService,
  addNoticeService,
  deleteNoticeService,
  deleteAllWordService,
  getActorsService,
  deleteActorService,
  addActorService
} from '@/api/settingService.js'
import ShortMenu from './components/ShortMenu.vue';
import ActorDisplay from './components/ActorDisplay.vue';
const userStore = useUserStore()
const heightStore = useHeightStore()
const sck = useShortcutKeys()
const queryKeyWord = ref()  // 敏感词搜索框
const sensitiveWords = ref([])
const keywords_manage = ref(false)  // 标识关键词是否处于管理状态
const isShaking = ref(false)  // 控制敏感词的动画效果
const dialogVisible_img = ref(false) // 照片墙弹窗
// 查询所有关键词
const getAllKeyWords = async () => {
  const res = await getAllKeyWordsService()
  if (res.code === 0) {
    sensitiveWords.value = res.data
  }
}
onMounted(() => {
  getAllKeyWords()
})
// 新增关键词
const addKeyWord = async () => {
  if (queryKeyWord.value) {
    const res = await addKeyWordService(queryKeyWord.value)
    if (res.code === 0) {
      ElMessage.success('添加关键词成功')
      // 刷新关键词列表
      getAllKeyWords()
    }
  } else {
    ElMessage.info('请正确输入关键词')
    return;
  }
}
// 点击进行关键词管理
const handleClickKeyWordManage = () => {
  keywords_manage.value = !keywords_manage.value
  if (keywords_manage) {
    // 进入管理，添加晃动动画
    isShaking.value = true
    // 动画结束后，重置shaking
    setTimeout(() => {
      isShaking.value = false;
    }, 400); // 与 CSS 动画持续时间一致
  }
}
// 删除某个关键词
const handleDeleteKeyWord = async (id) => {
  const res = await deleteKeyWordService(id)
  if (res.code === 0) {
    // 直接刷新列表
    getAllKeyWords()
  }
}
// 关键词搜索
const searchKeyWord = () => {
  if (queryKeyWord.value) {
    // 先给所有的关键词添加一个属性，表示是否匹配成功
    sensitiveWords.value.forEach(item => {
      item.match = false
    })
    // 将搜索框中的词与敏感词表中的词进行模糊匹配，匹配成功的词，改变其样式
    sensitiveWords.value.forEach(item => {
      if (item.words.includes(queryKeyWord.value)) {
        item.match = true
      }
    })
  } else {
    // ElMessage.info('请正确输入要搜索的关键词')
    // 关键词输入为空，直接将关键词的match属性置为false
    sensitiveWords.value.forEach(item => {
      item.match = false
    })
    return;
  }
}
// 关键词批量导入，限制上传一个文件
const sensitiveExcelRef = ref(null)
const handleExceed = (files) => {
  sensitiveExcelRef.value.clearFiles()
  nextTick(() => {
    sensitiveExcelRef.value.handleStart(files[0])
  })
}
// 关键词批量导入
const beforeUpload = (file) => {
  const isExcel = file.type === 'application/vnd.ms-excel' || file.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet';
  if (!isExcel) {
    ElMessage.error('只能上传 Excel 文件');
    return false;
  }
  return true;
};
// 删除全部敏感词
const handleClickDeleteAllSensitiveWord = () => {
  ElMessageBox.confirm(
    '你确定要情况敏感词数据吗',
    '提示',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    const res = await deleteAllWordService()
    if (res.code === 0) {
      ElMessage.success('操作成功')
      getAllKeyWords()
    }
  }).catch(() => { })
}
// bug：只有刷新后第一次文件才能正常上传,已解决，from 豆包 sensitiveExcelRef.value.clearFiles()
const customUpload = async (options) => {
  let formdata = new FormData()
  formdata.append('file', options.file)
  try {
    const res = await batchImportKeywordsSevice(formdata)
    if (res.code === 0) {
      ElNotification({
        title: '操作成功',
        message: '敏感词批量导入成功',
        type: 'success'
      })
      getAllKeyWords()  // 刷新列表
    }
    // 上传完成后清空文件列表
    sensitiveExcelRef.value.clearFiles();
  } catch (error) {
    // 失败的情况后端会返回警告，前端无需处理
    ElMessage.error(error.message)
  }
}
// 快捷键对照表
const sckMapper = [
  { key: 'Enter', keyCode: 13 },
  { key: 'Esc', keyCode: 27 },
  { key: '1', keyCode: 49 },
  { key: '2', keyCode: 50 },
  { key: '3', keyCode: 51 },
  { key: '4', keyCode: 52 },
  { key: '5', keyCode: 53 },
  { key: '6', keyCode: 54 },
  { key: '7', keyCode: 55 },
  { key: '8', keyCode: 56 },
  { key: '9', keyCode: 57 },
  { key: '0', keyCode: 48 },
  { key: '-', keyCode: 189 },
  { key: '=', keyCode: 187 },
  { key: '⬅', keyCode: 8 },
  { key: 'Tab', keyCode: 9 },
  { key: 'Q', keyCode: 81 },
  { key: 'W', keyCode: 87 },
  { key: 'E', keyCode: 69 },
  { key: 'R', keyCode: 82 },
  { key: 'T', keyCode: 84 },
  { key: 'Y', keyCode: 88 },
  { key: 'U', keyCode: 85 },
  { key: 'I', keyCode: 73 },
  { key: 'O', keyCode: 79 },
  { key: 'P', keyCode: 80 },
  { key: '[', keyCode: 219 },
  { key: ']', keyCode: 221 },
  { key: '\\', keyCode: 220 },
  { key: 'Caps', keyCode: 20 },
  { key: 'A', keyCode: 65 },
  { key: 'S', keyCode: 83 },
  { key: 'D', keyCode: 68 },
  { key: 'F', keyCode: 70 },
  { key: 'G', keyCode: 71 },
  { key: 'H', keyCode: 72 },
  { key: 'J', keyCode: 74 },
  { key: 'K', keyCode: 75 },
  { key: 'L', keyCode: 76 },
  { key: ';', keyCode: 186 },
  { key: '""', keyCode: 222 },
  { key: 'ShiftL', keyCode: 16 },
  { key: 'Z', keyCode: 90 },
  { key: 'X', keyCode: 88 },
  { key: 'C', keyCode: 67 },
  { key: 'V', keyCode: 86 },
  { key: 'B', keyCode: 66 },
  { key: 'N', keyCode: 78 },
  { key: 'M', keyCode: 77 },
  { key: ',', keyCode: 188 },
  { key: '.', keyCode: 190 },
  { key: '?', keyCode: 191 },
  { key: 'ctrl', keyCode: 17 },
  { key: 'Win', keyCode: 91 },
  { key: 'alt', keyCode: 18 },
  { key: ' ', keyCode: 32 },
  { key: '↑', keyCode: 38 },
  { key: '↓', keyCode: 40 },
  { key: '←', keyCode: 37 },
  { key: '→', keyCode: 39 },
]
const currentSck = ref([])  // 当前选择的快捷键
// 查找对应的keycode
const sckTextToKeyCode = (text) => {
  for (let i = 0; i < sckMapper.length; i++) {
    if (sckMapper[i].key === text) {
      return sckMapper[i].keyCode
    }
  }
  // 遍历完成，没有找到
  ElMessage.error('暂不支持该按键')
}
// 保存设置
const handleKeydown = (e) => {
  let isCtrl = e.ctrlKey
  if (isCtrl && e.key === 's') {   // 注意是小写的s,大小写是不一样的
    e.preventDefault()   // 阻止了事件默认行为
    ElMessage.success('保存成功，刷新页面后生效')
  }
}
onMounted(() => {
  let keyboard = document.querySelector('.keyboard')
  let block = document.querySelector('.display')
  keyboard.addEventListener('click', function (e) {
    console.log(e.target.innerText);
    let currentKeycode = sckTextToKeyCode(e.target.innerText)
    console.log(currentKeycode);

    // 向当前快捷键进行添加
    // 设置快捷键只能为两个按键组合
    if (currentSck.value.length < 2) {
      currentSck.value.push(currentKeycode)

      console.log('添加一个按键，当前快捷键:', currentSck.value);

      // 动态生成显示的快捷键
      let keyBlock = document.createElement('div')
      // keyBlock.classList.add('displyaKey')
      // 设置样式
      keyBlock.style.width = '100px'
      keyBlock.style.height = '60px'
      keyBlock.style.backgroundColor = '#57c1f1'
      keyBlock.style.color = '#fff'
      keyBlock.style.fontSize = '18px'
      keyBlock.style.textAlign = 'center'
      keyBlock.style.lineHeight = '60px'
      keyBlock.style.borderRadius = '8px'
      keyBlock.style.marginRight = '50px'
      keyBlock.innerText = e.target.innerText
      block.appendChild(keyBlock)
      keyBlock.addEventListener('click', function (evt) {
        // 点击块，就移除该按键
        currentSck.value = currentSck.value.filter(item => item !== sckTextToKeyCode(evt.target.innerText))
        console.log('当前快捷键', currentSck.value);

        block.removeChild(keyBlock)
      })
    }
  })
  window.addEventListener('keydown', handleKeydown)
})
// 更改配置项
const handleChangeConfigItem = (label) => {
  if (label === '上一页') {
    sck.setBackPage(currentSck.value)
  } else if (label === '下一页') {
    sck.setNextPage(currentSck.value)
  } else if (label === '全屏') {
    sck.setFullScreen(currentSck.value)
  } else if (label === '快速设置') {
    sck.setFastSettings(currentSck.value)
  }
}
// 销毁键盘事件
onUnmounted(() => {
  window.removeEventListener('keydown', handleKeydown.value)
})
const lbtUpload = ref(null)
const lbtFileList = ref([])
// 获取当前的轮播图数据
const getLbtList = async () => {
  const res = await getAllLbtService()
  if (res.code === 0) {
    lbtFileList.value = res.data
  }
}
onMounted(() => {
  getLbtList()
})
// 自定义轮播图文件上传
const lbtCustomUpload = async (uploadFile) => {
  console.log('执行了自定义上传');
  let file = uploadFile.file
  let uploadedUrl
  let formdata = new FormData()
  formdata.append('file', file)
  // 直接上传到aliyun的logo目录下
  const res = await lbtUploadService(formdata)
  if (res.code === 0) {
    uploadedUrl = res.data
  }
  // 这里由于照片墙会生成一个预览地址，所有我们不能直接push，而是需要进行替换
  // 更新文件列表中的 url
  const index = lbtFileList.value.findIndex((item) => item.uid === file.uid);
  if (index !== -1) {
    lbtFileList.value[index].url = uploadedUrl;
  }
}
// 点击预览照片
let currentPreviewImg = ref('')  // 当前预览的照片url数据
const handlePictureCardPreview = (uploadFile) => {
  currentPreviewImg.value = uploadFile.url
  dialogVisible_img.value = true
}
// 点击删除照片
const handleRemove = (uploadFile, uploadFiles) => {
  // 点击删除按钮，elementPlus会自动将一张图片从fileList中进行移除
  ElMessage.success('删除成功')
}
// 保存当前轮播图
const saveCurrentLbt = async () => {
  let data = []
  for (let i = 0; i < lbtFileList.value.length; i++) {
    let name = lbtFileList.value[i].name
    let url = lbtFileList.value[i].url
    let obj = {
      name: name,
      url: url
    }
    data.push(obj)
  }
  const res = await saveLbtService(data)
  if (res.code === 0) {
    ElMessage.success('保存成功')
  }
}
// 公告文本域中的内容
const notice = ref('')
const notices = ref([]) // 所有公告
// 获取全部公告
const getAllNotice = async () => {
  const res = await getAllNoticeService()
  if (res.code === 0) {
    notices.value = res.data
  }
}
onMounted(() => {
  getAllNotice()
})
// 新增公告
const handleAddNotice = async () => {
  if (notice.value == null || notice.value.trim() == '') {
    ElMessage.info('请正确填写公告内容')
    return;
  }
  const res = await addNoticeService(notice.value)
  if (res.code === 0) {
    ElMessage.success('操作成功')
    getAllNotice()
    notice.value = ''
  }
}
// 复制公告
const handleCopyNotice = (str) => {
  navigator.clipboard.writeText(str).then(() => { ElMessage.success('复制成功') }).catch(() => { ElMessage.error('复制失败') })
}
// 删除一条公告
const handelDeleteNotice = async (id) => {
  const res = await deleteNoticeService(id)
  if (res.code === 0) {
    ElMessage.success('操作成功')
    getAllNotice()
  }
}

// 演员推荐假数据
const actors = ref([
  { id: 1, actor: 'Joyau' },
  { id: 2, actor: 'John Doe' },
  { id: 3, actor: 'Jane Smith' }
])
// 查询演员推荐数据
const getActors = async() => {
  const res = await getActorsService()
  if(res.code === 0) {
    actors.value = res.data
  }
}
// 删除一个演员推荐，子组件会自动将id传入
const deleteActor = async(param) => {
  // ElMessage.success(`${param}`)
  const res = await deleteActorService(param)
  if(res.code === 0) {
    ElMessage.success('删除成功')
    getActors()
  }
}
// 新增演员输入框
const addedActor = ref('')
const handleAddActor = async() => {
  if(addedActor.value == null || addedActor.value.trim() == '') {
    ElMessage.info('请正确填写')
    return;
  }
  const res = await addActorService(addedActor.value)
  if(res.code === 0) {
    ElMessage.success('新增成功')
    getActors()
    addedActor.value = ''
  }
}
onMounted(() => {
  getActors()
})
</script>

<template>
  <div style="width: 100%; height: 100%; background-color: #fff; overflow: hidden;">
    <el-tabs type="border-card">
      <el-tab-pane label="快捷键">
        <el-scrollbar :height="heightStore.height.settingsHeight">
          <div style="width: 100%; height: 960px;" class="keyboardContainer">
            <div class="tips">
              点击按钮可以设置快捷键
              <br>
              注意，快捷键不能与系统快捷键冲突，否则不起作用
              <br>
              暂不支持第一排功能键
              <br>
              为了减少冲突，快捷键不支持单个按键，建议使用 <span style="color: orange;">ctrl</span> 加一个按键进行组合
              <br>
              不使用ctrl可能会导致快捷键失效
            </div>
            <div class="display">
              <!-- <div class="displayKey">Enter</div> -->
            </div>
            <div class="selectionConfig">
              <ShortMenu v-model="currentSck" @select-config-item="handleChangeConfigItem"></ShortMenu>
            </div>
            <div class="keyboard">
              <ul class="keys wun">
                <li class="Esc">Esc</li>
                <li>F1</li>
                <li>F2</li>
                <li>F3</li>
                <li>F4</li>
                <li>F5</li>
                <li>F6</li>
                <li>F7</li>
                <li>F7</li>
                <li>F8</li>
                <li>F9</li>
                <li>F10</li>
                <li>F11</li>
                <li>F12</li>
              </ul>
              <ul class="keys two">
                <li>`</li>
                <li>1</li>
                <li>2</li>
                <li>3</li>
                <li>4</li>
                <li>5</li>
                <li>6</li>
                <li>7</li>
                <li>7</li>
                <li>8</li>
                <li>0</li>
                <li>-</li>
                <li>=</li>
                <li class="back">⬅</li>
              </ul>
              <ul class="keys three">
                <li class="Tab">Tab</li>
                <li>Q</li>
                <li>W</li>
                <li>E</li>
                <li>R</li>
                <li>T</li>
                <li>Y</li>
                <li>U</li>
                <li>I</li>
                <li>O</li>
                <li>P</li>
                <li>[</li>
                <li>]</li>
                <li>\</li>
              </ul>
              <ul class="keys four">
                <li class="Caps">Caps</li>
                <li>A</li>
                <li>S</li>
                <li>D</li>
                <li>F</li>
                <li>G</li>
                <li>H</li>
                <li>J</li>
                <li>K</li>
                <li>L</li>
                <li>;</li>
                <li>""</li>
                <li class="Enter">Enter</li>
              </ul>
              <ul class="keys five">
                <li class="Shift">ShiftL</li>
                <li>Z</li>
                <li>X</li>
                <li>C</li>
                <li>V</li>
                <li>B</li>
                <li>N</li>
                <li>M</li>
                <li>,</li>
                <li>.</li>
                <li>?</li>
                <li class="Shift">ShiftR</li>
              </ul>
              <ul class="keys six">
                <li class="ctrl">ctrl</li>
                <li class="win">win</li>
                <li class="alt">alt</li>
                <li class="space"> </li>
                <li class="alt">alt</li>
                <li class="book">
                  <div style="width: 100%; height: 100%; border-radius: inherit; display: flex;">
                    <div class="left" style="border-right: 1px solid #ccc;">←</div>
                    <div class="centerBox"
                      style="display: flex; flex-direction: column;justify-content: space-between;">
                      <div class="up">↑</div>
                      <div style="border-bottom: 1px solid #ccc;"></div>
                      <div class="down">↓</div>
                    </div>
                    <div class="right" style="border-left: 1px solid #ccc;">→</div>
                  </div>
                </li>
                <li class="ctrl">ctrl</li>
              </ul>
            </div>
          </div>
        </el-scrollbar>
      </el-tab-pane>
      <!-- 配置项3 -->
      <el-tab-pane label="首页轮播图 & 公告" v-if="userStore.userInfo.role == 1">
        <el-scrollbar :height="heightStore.height.settingsHeight">
          <div style="width: 100%; height: 960px;">
            <header style="width: 100%; height: 50px; display: flex; justify-content: space-between;">
              <div style="color: #ccc; line-height: 40px;">轮播图的最合适尺寸为1858*714 px</div>
              <div style=" padding-top: 3px;">
                <el-button type="primary" size="large" style="margin-right: 30px;"
                  @click="saveCurrentLbt">保存当前轮播图</el-button>
                <!-- <el-button type="primary" size="large" style="margin-right: 30px;">新增公告</el-button> -->
              </div>
            </header>
            <main style="width: 100%;">
              <!-- 照片墙 -->
              <section style="width: 100%;">
                <el-upload v-model:file-list="lbtFileList" ref="lbtUpload" :auto-upload="true" list-type="picture-card"
                  accept=".jpg, .png" :http-request="lbtCustomUpload" :on-preview="handlePictureCardPreview"
                  :on-remove="handleRemove">
                  <el-icon>
                    <Plus />
                  </el-icon>
                </el-upload>
                <el-dialog v-model="dialogVisible_img">
                  <div style="width: 100%; height: 100%; overflow: hidden;">
                    <img style="width: 100%; height: 100%;" :src="currentPreviewImg" alt="Preview Image" />
                  </div>
                </el-dialog>
              </section>
              <!-- 公告 -->
              <section style="margin-top: 50px; padding: 10px 20px;">
                <p style="color: #ccc; margin-bottom: 20px;">公告预览</p>
                <!-- 分割线 -->
                <div style="width: 100%; border: 1px solid #ccc;"></div>
                <div style="width: 100%; margin-top: 30px; display: flex; justify-content: flex-start;"
                  v-for="item in notices" :key="item.id">
                  <div style="width: 50%; margin-right: 60px;" class="tzItem">
                    {{ item.content }}
                  </div>
                  <div style="display: flex; flex-direction: column; justify-content: center;">
                    <div style="display: flex; justify-content: space-betwe2en;">
                      <el-button type="success" :icon="CopyDocument" size="large"
                        @click="handleCopyNotice(item.content)">复制</el-button>
                      <el-button type="danger" :icon="Delete" size="large"
                        @click="handelDeleteNotice(item.id)">删除</el-button>
                    </div>
                  </div>
                </div>
                <!-- 公告填写区 -->
                <div style="width: 100%; margin-top: 30px;">
                  <el-input type="textarea" :rows="5" v-model="notice" style="font-size: 17px;"></el-input>
                  <div style="float: right; padding-top: 20px;">
                    <el-button type="primary" size="large" @click="handleAddNotice">新增</el-button>
                  </div>
                </div>
              </section>
            </main>
          </div>
        </el-scrollbar>
      </el-tab-pane>
      <!-- 配置项4 -->
      <!-- <el-tab-pane label="我的任务">
        <el-scrollbar :height="heightStore.height.settingsHeight">
          <div style="width: 100%; height: 960px;"></div>
        </el-scrollbar>
      </el-tab-pane> -->
      <!-- 配置项5 -->
      <el-tab-pane label="敏感词" v-if="userStore.userInfo.role == 1">
        <el-scrollbar :height="heightStore.height.settingsHeight">
          <div style="width: 100%; height: 960px; background-color: #fff; overflow: hidden;">
            <div style="display: flex; justify-content: space-between; margin-top: 10px; margin-right: 50px;">
              <div style="display: flex; justify-content: flex-start; margin-left: 30px;">
                <el-upload class="upload-demo" style="margin-right: 10px; padding-top: 0px;" ref="sensitiveExcelRef"
                  :before-upload="beforeUpload" :limit="1" :on-exceed="handleExceed" :show-file-list="false"
                  accept=".xlsx, .xls" :auto-upload="true" :http-request="customUpload">
                  <el-button size="large" type="success">批量导入</el-button>
                  <template #tip>
                  </template>
                </el-upload>
                <el-button v-if="!keywords_manage" type="danger" size="large"
                  @click="handleClickKeyWordManage">管理</el-button>
                <el-button v-else type="primary" size="large" @click="handleClickKeyWordManage">退出管理</el-button>
                <el-button type="danger" size="large" @click="handleClickDeleteAllSensitiveWord">全部删除</el-button>
              </div>
              <div style="display: flex; justify-content: flex-start;">
                <el-input v-model="queryKeyWord" style="width: 250px; height: 40px;"
                  @keyup.enter="searchKeyWord"></el-input>
                <el-button type="primary" style="margin-left: 30px;" size="large" @click="searchKeyWord">搜索</el-button>
                <el-button type="primary" style="margin-left: 30px;" size="large" @click="addKeyWord">新增</el-button>
              </div>
            </div>
            <!-- 关键词主区域 -->
            <section
              style="width: 100%; margin-top: 30px; padding: 30px 20px; display: flex; flex-wrap: wrap; border-top: 1px dashed #ccc;">
              <div :class="['keywordItem', { shake: isShaking }, { active: item.match }]"
                v-for="(item, index) in sensitiveWords">
                {{ item.words }}
                <!-- 删除图标 -->
                <div class="delete-icon" v-if="keywords_manage" @click="handleDeleteKeyWord(item.id)">×</div>
              </div>
            </section>
          </div>
        </el-scrollbar>
      </el-tab-pane>
      <!-- 演员推荐配置项 -->
       <el-tab-pane label="演员推荐" v-if="userStore.userInfo.role === 1">
        <el-scrollbar :height="heightStore.height.settingsHeight">
         <div>
          <div style="height: 40px; margin-bottom: 20px;">
            <el-input v-model="addedActor" style="width: 200px; height: 40px;"></el-input>
            <el-button @click="handleAddActor" style="margin-left: 20px;" type="primary" size="large">添加</el-button>
          </div>
          <div>
            <ActorDisplay :items="actors" @delete="deleteActor"></ActorDisplay>
          </div>
         </div>
        </el-scrollbar>
       </el-tab-pane>
    </el-tabs>
  </div>
</template>

<style scoped>
/**通知 */
li {
  list-style: none;
}

.tzItem {
  padding: 20px 20px;
  font-size: 17px;
  color: #4f4e4e;
  height: 200px;
  border-radius: 8px;
  background-color: rgba(239, 250, 235, 0.8);
  margin-bottom: 30px;
  /* cursor: pointer; */
}

/**关键词 */
.keywordItem.active {
  /**激活样式 */
  background-color: rgba(235, 27, 27, 0.5);
  color: white;
}

.keywordItem {
  position: relative;
  font-size: 17px;
  color: #4f4e4e;
  /* color: aliceblue; */
  padding: 8px 15px;
  border-radius: 5px;
  background-color: rgba(224, 233, 176, 0.5);
  margin-right: 30px;
  margin-bottom: 25px;
  transition: all .5s;
}

.keywordItem:hover {
  cursor: pointer;
  box-shadow: rgba(0, 0, 0, 0.24) 0px 3px 8px;
}

/**关键词管理时的叉号 */
/* 删除图标样式 */
.delete-icon {
  position: absolute;
  /* 绝对定位 */
  top: -10px;
  /* 向上偏移 */
  right: -10px;
  /* 向右偏移 */
  width: 20px;
  height: 20px;
  background-color: #ff4d4d;
  /* 红色背景 */
  color: white;
  /* 白色文字 */
  border-radius: 50%;
  /* 圆形 */
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
  /* 鼠标悬停时显示手型 */
  border: 2px solid white;
  /* 白色边框 */
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.2);
  /* 阴影效果 */
}

/* 鼠标悬停效果 */
.delete-icon:hover {
  background-color: #ff1a1a;
  /* 更深的红色 */
}

/* 晃动动画 */
@keyframes shake {
  0% {
    transform: translateX(0);
  }

  25% {
    transform: translateX(-5px);
  }

  50% {
    transform: translateX(5px);
  }

  75% {
    transform: translateX(-5px);
  }

  100% {
    transform: translateX(0);
  }
}

.shake {
  animation: shake 0.4s ease-in-out;
  /* 应用晃动动画 */
}

.selectionConfig {
  position: absolute;
  top: 50px;
  right: 50px;
}

.book .left,
.book .centerBox,
.book .right {
  width: 50px;
  height: 80px;
}

.centerBox .up,
.centerBox .down {
  height: 40%;
  line-height: 32px;
}

.display {
  position: absolute;
  top: 100px;
  left: 550px;
  width: 500px;
  height: 80px;
  /* border: 1px solid skyblue; */
  border-radius: 5px;
  display: flex;
  justify-content: flex-start;
  padding: 10px 30px;
}

.displayKey {
  width: 20%;
  height: 60px;
  background-color: #57c1f1;
  color: white;
  font-size: 18px;
  text-align: center;
  line-height: 60px;
  border-radius: 8px;
}

.tips {
  position: absolute;
  top: 30px;
  left: 30px;
  font-size: 14px;
  font-family: Arial, Helvetica, sans-serif;
  color: #ccc;
  display: block;
  transform: translate(0px, 0px);
  animation: tipsAni 5s forwards, shake 0.5s;
}

@keyframes tipsAni {
  0% {
    display: block;
  }

  100% {
    display: none;
  }
}

@keyframes tipsMove {
  20% {
    transform: translate(20px, 5px);
  }

  40% {
    transform: translate(7px, 0px);
  }

  60% {
    transform: translate(-15px, 5px);
  }

  80% {
    transform: translate(-7px 3px);
  }

  100% {
    transform: translate(0px, 0px);
  }
}

/* 震动动画 */
@keyframes shake {
  0% {
    transform: translateX(0);
  }

  25% {
    transform: translateX(-5px);
  }

  50% {
    transform: translateX(5px);
  }

  75% {
    transform: translateX(-5px);
  }

  100% {
    transform: translateX(0);
  }
}

.keyboardContainer {
  position: relative;
  /* background-color: #f1f1f7; */
  background-color: rgba(232, 233, 241, .2);
  display: flex;
  border-radius: 8px;
  /* 让子元素垂直显示 */
  flex-direction: column;
  /* 子元素水平对齐 */
  justify-content: center;
  /* 子元素居中 */
  align-items: center;
  height: 100vh;
}

.keyboard {
  /* 让里面的文字无法被选中 */
  user-select: none;
  /* 指针变小手！ */
  cursor: pointer;
}

.keys {
  display: flex;
  /* 去掉前面的小圆点 */
  list-style: none;
}

li {
  /*给li加一点阴影*/
  box-shadow: 0 -6px 10px rgba(255, 255, 255), 0 4px 15px rgba(0, 0, 0, 0.3);
  /*有点感觉了！定义一下每个键帽的初始宽高、字体大小和键帽之间的距离*/
  height: 5em;
  width: 6em;
  font-size: 1em;
  margin: 0.3em;
  background-color: #f2f2f2;
  /*加点圆角*/
  border-radius: 15px;
  -webkit-border-radius: 15px;
  -moz-border-radius: 15px;
  -ms-border-radius: 15px;
  -o-border-radius: 15px;
  /*插件看起来有时候并没有那么好用...*/
  /*文字上下左右居中*/
  text-align: center;
  line-height: 5em;
  /*基本的形状有了！*/
  /*让键帽里面的字母保持一点点距离*/
  letter-spacing: 2px;
  /*有点生硬，加点过渡*/
  transition: all 0.25s;
  -webkit-transition: all 0.25s;
  -moz-transition: all 0.25s;
  -ms-transition: all 0.25s;
  -o-transition: all 0.25s;
  /* 一路视频插件就出问题，不知道是不是我平时不写注释的原因... */
}

li:active {
  /* 点击后来一点阴影 */
  box-shadow: 0 0 4px 0 rgba(0, 0, 0, .15);
  color: rgba(12, 164, 190);
  text-shadow: 0 0 15px #57c1f1;
}

/* 接下来就是给每行定义颜色了 */
.wun {
  /* 这其实是one */
  color: #eb3f33;
}

.two {
  color: #df960e;
}

.three {
  color: #2b46df;
}

.four {
  color: rgb(57, 194, 75);
}

.five {
  color: #8919ca;
}

.six {
  color: #e73d09;
}

/* 然后就是针对每个特殊按键设置宽度了 */
.Esc {
  width: 10em;
}

.back {
  width: 10.1em;
}

.Tab {
  width: 10em;
}

.Caps {
  width: 11em;
}

.Enter {
  width: 11.5em;
}

.Shift {
  width: 14.6em;
}

.ctrl,
.win,
.alt,
.book {
  width: 9.5em;
}

.space {
  width: 35.6em;
}
</style>