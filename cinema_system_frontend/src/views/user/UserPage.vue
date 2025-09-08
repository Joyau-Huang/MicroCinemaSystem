<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
const router = useRouter()
const route = useRoute()
import ikun from '@/img/ikun.jpg'
import { Delete, StarFilled, RefreshLeft, Promotion, View, Unlock, Close, Lock } from '@element-plus/icons-vue';
import { getUserListService, batchBanAccountService, batchRelieveAccountService } from '@/api/userService';
// 高度控制
import { useHeightStore } from '@/stores';
const heightStore = useHeightStore()
const onlyBanedFlag = ref(false)  // 标识当前是否只查看被ban账户
const avatarVisible = ref(false)
const filterAndPageParams = ref({
  nickname: '',
  registerTime: '',
  email: '',
  ban: 0,
  currentPage: 1,
  pageSize: 20,
})
// 分页条事件控制
// 当前页码改变
const handleCurrentChange = (number) => {
  filterAndPageParams.value.currentPage = number
  // 刷新数据
  handleClickRefresh()
}
// 当前每页展示的数据大小改变
const handleSizeChange = (number) => {
  filterAndPageParams.value.pageSize = number
  handleClickRefresh()
}
const userList = ref([])
const userListTotal = ref(0)
const getUserList = async() => {
  const res = await getUserListService(filterAndPageParams.value)
  if (res.code === 0) {
    userListTotal.value = res.data.total
    userList.value = res.data.data
  }
} 
// 页面加载直接查询一次
onMounted(() => {
  getUserList()
})
// 刷新按钮loading
const refreshLoading = ref(false)
const handleClickRefresh = async () => {
  refreshLoading.value = true
  const res = await getUserListService(filterAndPageParams.value)
  if (res.code === 0) {
    userListTotal.value = res.data.total
    userList.value = res.data.data
  }
  setTimeout(() => {
    refreshLoading.value = false
  }, 1000)
}
// 清空查询条件
const handleClearParams = async () => {
  filterAndPageParams.value.nickname = ''
  filterAndPageParams.value.membershipId = ''
  filterAndPageParams.value.email = ''
  filterAndPageParams.value.registerTime = ''
  // 清空查询条件时，处于只看被ban账号的模式时，需要退出
  filterAndPageParams.value.ban = 0
  onlyBanedFlag.value = false
  getUserList()
}
// 提交查询条件
const onSubmit = async () => {
  getUserList()
}
// 获取表格，定义多选框选中的数据（数组）
const tableRef = ref()
const tableSelection = ref([])
// 处理表格的选中变化,参数就是选中数据组成的集合（数组，只保留id属性）
const handleSelectionChange = (val) => {
  tableSelection.value = []
  for(let i = 0;i < val.length;i++) {
    tableSelection.value.push(val[i].id)
  } 
}
// 弹窗控制
const dialogVisible = ref(false)
// 查看用户详细信息
const currentUser = ref({})
const handleGetUserDetail = ({ row }) => {
  dialogVisible.value = true
  currentUser.value = row
}
// 处理邮件发送
const handleSendMail = (row) => {
  if (!row.email) {
    ElMessage.error('该用户暂未绑定邮箱')
    return;
  }
  // 参数中，为了管理端的通用性，需要传递role参数和id(toId,放置与数据库中的id重名，后端才好接收)参数（代表邮件接收方的信息）
  router.push({
    path: '/email',
    query: {
      avatar: row.avatar,
      email: row.email,
      nickname: row.nickname,
      toRole: 0,
      toId: row.id
    }
  })
}
// 快捷键设置,上一页
import { useShortcutKeys } from '@/stores'
const sck = useShortcutKeys()
const userPageRef = ref(null)
const handleKeydownBack = (e) => {
  let specialKey = sck.backPage[1]
  if (e.ctrlKey && e.keyCode === specialKey) {
    if (filterAndPageParams.value.currentPage > 1) {
      // 不是第一页
      filterAndPageParams.value.currentPage--
      // 刷新数据
      handleClickRefresh()
    }
  }
}
// 下一页
const handleKeydownNext = (e) => {
  let specialKey = sck.nextPage[1]
  if (e.ctrlKey && e.keyCode === specialKey) {
    // 获取当前总页数
    let yushuFlag = userListTotal.value % filterAndPageParams.value.pageSize  // 标记是否能够整除
    let pageTotal
    pageTotal = yushuFlag === 0 ? Math.floor(userListTotal.value / filterAndPageParams.value.pageSize) : Math.floor(userListTotal.value / filterAndPageParams.value.pageSize) + 1
    console.log('当前总页数:' , pageTotal);
    // 不是最后一页
    if(filterAndPageParams.value.currentPage < pageTotal) {
      filterAndPageParams.value.currentPage++
      // 刷新数据
      handleClickRefresh()
    }
  }
}
// 注册键盘事件
onMounted(() => {
  window.addEventListener('keydown', handleKeydownBack)
  window.addEventListener('keydown', handleKeydownNext)
})
// 页面销毁时，将一些事件监听器销毁
onUnmounted(() => {
  window.removeEventListener('keydown', handleKeydownBack)
  window.removeEventListener('keydown', handleKeydownNext)
})
// 批量禁用账号
const batchBanAccount = () => {
  if(tableSelection.value.length == 0) {
    ElMessage.info('你还没有选择任何账号')
    return;
  }
  ElMessageBox.confirm(
    '你确定要禁用这些账号吗',
    '警告',
    {
      confirmButtonText: '确认',
      cnacelButtonText: '取消',
      type: 'warning'
    }
  ).then(async() => {
    const res = await batchBanAccountService(tableSelection.value)
    if(res.code === 0) {
      getUserList()
      ElMessage.success('操作成功')
    }
  }).catch(() => {})
}
// 批量解除账号禁用
const batchRelieveAccount = () => {
  if(tableSelection.value.length == 0) {
    ElMessage.info('你还没有选择任何账号')
    return;
  }
  ElMessageBox.confirm(
    '你确定要解除选中账号的封禁状态吗',
    '提示',
    {
      confirmButtonText: '确认',
      cnacelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    const res = await batchRelieveAccountService(tableSelection.value)
    if(res.code === 0) {
      getUserList()
      ElMessage.success('操作成功')
    }
  }).catch(() => {})
}
// 只看被封禁的账号
const onlyQueryBanedAccount = () => {
  onlyBanedFlag.value = true
  filterAndPageParams.value.ban = 1
  getUserList()
}

// 展示用户头像
const currentAvatar = ref('')
const displayAvatar = (avatarUrl) => {
  currentAvatar.value = avatarUrl
  avatarVisible.value = true
}
</script>

<template>
  <el-scrollbar :height="heightStore.height.employeeContentHeight">
    <div style="width: 100%;background-color: #fff;overflow: hidden;" ref="userPageRef" id="userPageRef">
      <div class="header">
        <div class="queryArea">
          <el-form :inline="true" :model="filterAndPageParams" class="demo-form-inline" style="padding-top: 15px;">
            <el-form-item label="昵称">
              <el-input v-model="filterAndPageParams.nickname" clearable  />
            </el-form-item>
            <!-- <el-form-item label="会员">
              <el-select v-model="filterAndPageParams.membershipId" clearable>
                <el-option label="是" value="1" />
                <el-option label="否" value="0" />
              </el-select>
            </el-form-item> -->
            <el-form-item label="注册时间">
              <el-date-picker v-model="filterAndPageParams.registerTime" format="YYYY-MM-DD" value-format="x"
                type="date"  />
            </el-form-item>
            <el-form-item label="邮箱">
              <el-input v-model="filterAndPageParams.email" clearable />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="onSubmit">查询</el-button>
              <el-tooltip content="清空条件，并查询所有" placement="top-start">
                <el-button type="primary" @click="handleClearParams" :icon="Close" circle> </el-button>
              </el-tooltip>
            </el-form-item>
          </el-form>
        </div>
        <div class="btnGroupArea">
          <el-button size="large" type="success" circle :icon="RefreshLeft" :loading="refreshLoading"
            @click="handleClickRefresh"></el-button>
          <el-tooltip content="批量禁用" v-if="!onlyBanedFlag" effect="dark" placement="top">
            <el-button size="large" type="danger" circle :icon="Lock" @click="batchBanAccount"></el-button>
          </el-tooltip>
          <el-tooltip content="批量解禁" v-else effect="dark" placement="top">
            <el-button size="large" type="primary" circle :icon="Unlock" @click="batchRelieveAccount"></el-button>
          </el-tooltip>
          <el-tooltip content="只看封禁账号" effect="dark" placement="top-end">
            <el-button size="large" type="primary" :icon="StarFilled" circle @click="onlyQueryBanedAccount"></el-button>
          </el-tooltip>
        </div>
      </div>
      <!-- 表格部分 -->
      <div class="content">
        <div class="tableArea">
          <el-table :data="userList" row-key="id" v-if="userList.length > 0" @selection-change="handleSelectionChange"
            ref="tableRef" style="font-size: 15px;">
            <el-table-column type="selection" width="55" />
            <el-table-column label="昵称" prop="nickname" width="120"></el-table-column>
            <el-table-column label="姓名" prop="realname" width="120"></el-table-column>
            <el-table-column label="头像" prop="avatar" width="100">
              <template #default="scope">
                <div class="tableAvatar" @click="displayAvatar(scope.row.avatar)">
                  <img :src="scope.row.avatar || ikun" alt="" style="width: 100%; height: 100%;border-radius: inherit;">
                </div>
              </template>
            </el-table-column>
            <!-- 该字段在数据库中已被删除，不再维护 -->
            <!-- <el-table-column label="是否有会员" prop="membershipId" width="110">
              <template #default="scope">
                <el-tag type="success" v-if="scope.row.membershipNumber">是</el-tag>
                <el-tag type="danger" v-else>否</el-tag>
              </template>
            </el-table-column> -->
            <el-table-column label="性别" prop="gender" width="100">
              <template #default="scope">
                <span v-if="scope.row.gender === 1">男</span>
                <span v-else-if="!scope.row.gender">未完善信息</span>
                <span v-else>女</span>
              </template>
            </el-table-column>
            <el-table-column label="年龄" prop="age" width="100"></el-table-column>
            <el-table-column label="生日" prop="birthday" width="120"></el-table-column>
            <el-table-column label="邮箱" prop="email" width="200"></el-table-column>
            <el-table-column label="手机号" prop="phone" width="120"></el-table-column>
            <el-table-column label="地址" prop="address" show-overflow-tooltip></el-table-column>
            <el-table-column label="观影次数" prop="viewing" width="100"></el-table-column>
            <el-table-column label="注册时间" prop="registerTime" width="120"></el-table-column>
            <el-table-column label="操作" align="center" width="120">
              <template #default="scope">
                <div style="display: flex; justify-content: space-between;">
                  <el-button type="success" plain circle :icon="Promotion"
                    @click="handleSendMail(scope.row)"></el-button>
                  <el-divider direction="vertical" />
                  <el-button type="primary" plain circle :icon="View" @click="handleGetUserDetail(scope)"></el-button>
                </div>
              </template>
            </el-table-column>
          </el-table>
          <el-empty v-else description="暂无数据" />
        </div>
        <div class="pageNavigation">
          <!-- 这个分页条不能设置每页的数据 -->
          <el-pagination background layout="total, sizes, prev, pager, next, jumper" size="large" :total="userListTotal"
            @size-change="handleSizeChange" @current-change="handleCurrentChange"
            :page-size="filterAndPageParams.pageSize" :current-page="filterAndPageParams.currentPage"
            :pager-count="11" />
        </div>
      </div>

      <!-- 弹框组件 -->
      <el-dialog v-model="dialogVisible" title="用户信息" width="1200" draggable>
        <div style="width: 100%; border-radius: 5px;padding: 15px;">
          <!-- 放置一个描述列表 -->
          <el-descriptions title="详情" :column="4" direction="vertical" border style="margin-top: 5px;">
            <el-descriptions-item :rowspan="2" :width="160" label="头像" align="center">
              <el-image style="width: 100px; height: 100px" :src="currentUser.avatar || ikun" />
            </el-descriptions-item>
            <el-descriptions-item label="昵称">{{ currentUser.nickname }}</el-descriptions-item>
            <el-descriptions-item label="姓名">{{ currentUser.realname }}</el-descriptions-item>
            <el-descriptions-item label="性别">{{ currentUser.gender === 1 ? '男' : '女' }}</el-descriptions-item>
            <el-descriptions-item label="年龄">{{ currentUser.age }}</el-descriptions-item>
            <el-descriptions-item label="电话">{{ currentUser.phone }}</el-descriptions-item>
            <el-descriptions-item label="邮箱">{{ currentUser.email }}</el-descriptions-item>
            <!-- 下面第一行 -->
            <el-descriptions-item label="">
              <el-tag size="large">注册时间</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="">
              {{ currentUser.registerTime }}
            </el-descriptions-item>
            <el-descriptions-item label="">
              <el-tag size="large" type="primary">生日</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="">
              {{ currentUser.birthday }}
            </el-descriptions-item>
            <!-- 第二行 -->
             <!-- 会员号从用户表中移除，这里不再维护 -->
            <!-- <el-descriptions-item label="">
              <el-tag size="large" type="success">会员号</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="">
              {{ currentUser.membershipId }}
            </el-descriptions-item> -->
            <el-descriptions-item label="">
              <el-tag size="large" type="success">观影次数</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="">
              {{ currentUser.viewing }}
            </el-descriptions-item>
            <!-- 第三行 -->
            <el-descriptions-item label="">
              <el-tag size="large" type="warning">地址</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="">
              {{ currentUser.address }}
            </el-descriptions-item>
          </el-descriptions>
        </div>
        <template #footer>
          <div class="dialog-footer">
            <!-- <el-button @click="dialogVisible = false" type="danger">保存修改</el-button> -->
            <el-button type="primary" @click="dialogVisible = false">
              关闭
            </el-button>
          </div>
        </template>
      </el-dialog>

      <!-- 展示头像的弹框组件 -->
       <el-dialog v-model="avatarVisible" style="padding-right: 15px; overflow: hidden;">
        <div>
          <img :src="currentAvatar" alt="avatar" style="width: 100%;">
        </div>
       </el-dialog>
    </div>
  </el-scrollbar>
</template>

<style scoped>
/**描述列表 */
:deep(.el-descriptions__body .el-descriptions__table .el-descriptions__cell) {
  font-size: 16px;
}

:deep(.el-tag__content) {
  font-size: 16px;
}

/**表格中的头像 */
.tableAvatar {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  overflow: hidden;
  /* background-color: pink; */
  cursor: pointer;
}

* {
  user-select: none;
}

.header {
  width: 100%;
  height: 90px;
  /* background-color: aqua; */
  border-radius: 6px;
  display: flex;
  padding-top: 5px;
  /* border: 1px solid red; */
}

.header .queryArea {
  /* background-color: pink; */
  border-radius: inherit;
  flex: 8;
  margin-right: 10px;
  display: flex;
  align-items: center;
  padding-left: 30px;
  /* border: 1px solid red; */
}

.header .btnGroupArea {
  /* background-color: palegreen; */
  border-radius: inherit;
  flex: 1;
  display: flex;
  justify-content: flex-end;
  padding-right: 30px;
  align-items: center;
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

.content {
  position: relative;
  padding-left: 15px;
  padding-right: 15px;
}

.pageNavigation {
  margin-top: 30px;
  float: right;
  margin-bottom: 50px;
}
</style>