<script setup>
import { ref, onMounted } from 'vue'
import { Delete, Plus, RefreshLeft, Promotion } from '@element-plus/icons-vue';
import {
  getEmpListService,
  deleteSingleEmpService,
  ModifyAdminService,
  modifyEmployeeInfoService,
  toggleEmpStatusService,
  judgeIsAnminService
} from '@/api/employeeService.js'
import { getAllHallAddress } from '@/api/movieHallService'
import { useUserStore, useTokenStore } from '@/stores';
const userStore = useUserStore()
const tokenStore = useTokenStore()
import { useRouter } from 'vue-router';
const router = useRouter()
import ikun from '@/img/ikun.jpg'
// 高度控制
import { useHeightStore } from '@/stores';
const heightStore = useHeightStore()
// 表格数据
const empListTotal = ref(0)
const empList = ref([])
// 查询条件
const queryData = ref({
  name: '',
  role: '',
  movieHallName: '',
  currentPage: 1,
  pageSize: 20
})
// 影厅搜索栏自动提示功能
const hall_list = ref([])  // 里面装对象，且必须具有value属性，如{id: 1, value: xxx}
const getHall_list = async () => {
  const res = await getAllHallAddress()
  if (res.code === 0) {
    for (let i = 0; i < res.data.length; i++) {
      hall_list.value[i] = {
        id: i + 1,
        value: res.data[i]
      }
    }
  }
}
// 处理影厅地址搜索框的自动提示功能
const hallAutocomplete = (word, cb) => {
  // 必须保证result不为空
  let result = hall_list.value ? hall_list.value.filter(item => item.value.includes(word)) : hall_list.value
  cb(result)
}
// 拉取数据
const getEmpList = async () => {
  const res = await getEmpListService(queryData.value)
  if (res.code === 0) {
    empListTotal.value = res.data.total
    empList.value = res.data.data
  }
}
// 页码变化
const currentChange = () => {
  getEmpList()
}
// 页面加载
onMounted(() => {
  getEmpList()
  getHall_list()
})
// 模拟点击刷新按钮
const refreshLoading = ref(false)
const handleClickRefresh = () => {
  refreshLoading.value = true
  getEmpList()
  getHall_list()   // 刷新数据的同时，也更新一下影厅地址信息
  // 模拟加载
  setTimeout(() => {
    refreshLoading.value = false
  }, 500)
}
// 点击查询按钮
const onSearch = () => {
  getEmpList()
}
// 点击查看详情按钮，直接复用表格数据
const drawerVisible = ref(false)
const detailData = ref({})
// 修改表单的校验规则
const rules = ref({})
// 查看详情，详情中设计对角色的修改，也只能是高管或本影厅的管理员才有权查看
const handleClickDetail = async (row) => {
  // 鉴权
  if (userStore.userInfo.role != 1) {
    // 不是高管，判断是否是本影厅的管理员
    const res = await judgeIsAnminService(row.movieHall)  // 查询该影厅的管理员的id
    if (res.code == 0) {
      if (userStore.userInfo.id != res.data) {
        ElMessage.error('你不是该影厅的管理员，没有权限')
        return;
      }
    } else {
      // 服务异常，也认为没有权限
      ElMessage.error('没有权限')
      return;
    }
  }
  drawerVisible.value = true
  detailData.value.gender_str = detailData.value.gender === 1 ? '男' : '女'
  console.log(detailData.value.gender_str);
  detailData.value = row
}
// 员工请假，或销假,只有高管或该影厅的管理员有权限操作
const handleClickLeave = async (row) => {
  // 先判断当前用户是否为高管
  if (userStore.userInfo.role != 1) {
    // 不是高管，判断是否是本影厅的管理员
    const res = await judgeIsAnminService(row.movieHall)  // 查询该影厅的管理员的id
    if (res.code == 0) {
      if (userStore.userInfo.id != res.data) {
        ElMessage.error('你不是该影厅的管理员，没有权限')
        return;
      }
    } else {
      // 服务异常，也认为没有权限
      ElMessage.error('没有权限')
      return;
    }
  }
  // 是高管或对应的管理员
  if (row.status == 1) {
    // 当前在工作状态，点击请假
    ElMessageBox.confirm(
      '当前员工状态正常，请假后系统会自动停止为该用户分配订单，你确定要执行此操作吗',
      '提示',
      {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(async () => {
      const res = await toggleEmpStatusService(row.id)
      if (res.code === 0) {
        ElMessage.success('操作成功')
        getEmpList() // 刷新数据
      }
    }).catch(() => { })
  } else {
    // 当前在请假状态，点击销假
    ElMessageBox.confirm(
      '当前员工正在请假中，你确定要将其恢复工作状态吗',
      '提示',
      {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }
    ).then(async () => {
      const res = await toggleEmpStatusService(row.id)
      if (res.code === 0) {
        ElMessage.success('操作成功')
        getEmpList()
      }
    }).catch(() => { })
  }
}
// 删除单个记录，注意，只有高级管理员有删除的权限
const handleDeleteSingle = (id) => {
  if (userStore.userInfo.role != 1) {
    ElMessage.error('暂无权限')
    return;
  }
  ElMessageBox.confirm(
    '你确定要删除该员工吗,如果当前员工是管理员，那么该影厅将会暂停营业,且该影厅的订单将面临无人审核的情况，请及时补充员工，并手动恢复营业状态',
    '危险操作',
    {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'error',
    }
  ).then(async () => {
    const res = await deleteSingleEmpService(id)
    if (res.code === 0) {
      ElMessage.success('删除成功')
      getEmpList()
    }
  }).catch(() => { })
}
// 设置管理员
const modifyAdmin = async () => {
  let id = detailData.value.id  // 获取当前选择员工的工号
  let movieHall = detailData.value.movieHall  // 当前员工所属影厅
  let name = detailData.value.name  // 当前员工的名字
  let obj = {   // 构造请求参数
    id: id,
    movieHall: movieHall,
    name: name
  }
  // 判断当前选择的员工的角色
  if (detailData.value.role === 2) {
    ElMessage.info('当前员工已经是管理员了')
    return;
  }
  // 当前员工不是管理员
  const res = await ModifyAdminService(obj)
  if (res.code === 0) {
    // 关闭弹层
    drawerVisible.value = false
     // 刷新列表
     getEmpList()
    ElMessage.success('设置成功')
    // 当前操作角色直接强制退出登录（如果是影厅管理员的话，高管不能强制退出）
    // 因为一个影厅管理员只能同时存在一个，而如果是管理员操作将另一个人设置为管理员的话，表示主动放弃管理员这个角色，直接强制退出就可以用新身份进行登录
    if (userStore.userInfo.role == 2) {
      ElNotification({
        title: '通知消息',
        message: "你的管理员权限已被移除，请重新登录",
        position: 'top-right',
      })
      // 清空token以退出
      tokenStore.removeToken()
      setTimeout(() => {
        router.push('/login')
      }, 3000)
    }
  }
}
// 修改员工基本信息,可以修改姓名，年龄，邮箱，手机号
const handleModifyEmployeeInfo = async () => {
  const res = await modifyEmployeeInfoService({
    id: detailData.value.id,
    name: detailData.value.name,
    age: detailData.value.age,
    email: detailData.value.email,
    phone: detailData.value.phone
  })
  if (res.code === 0) {
    ElMessage.success('修改成功')
    drawerVisible.value = false
    getEmpList()
  }
}
// 点击新增员工，需要鉴权，只有高管可以新增员工
const handleClickAddEmp = () => {
  if (userStore.userInfo.role != 1) {
    ElMessage.error('暂无权限')
    return;
  }
  router.push('/employee/add')
}
</script>

<template>
  <el-scrollbar :height="heightStore.height.employeeContentHeight">
    <div style="width: 100%;background-color: #fff;overflow: hidden;">
      <div class="header">
        <div class="queryArea">
          <el-form :inline="true" :model="queryData" class="demo-form-inline" style="padding-top: 15px;">
            <el-form-item label="名称">
              <el-input v-model="queryData.name" placeholder="" clearable />
            </el-form-item>
            <el-form-item label="角色">
              <el-select v-model="queryData.role" placeholder="" clearable>
                <el-option label="影厅管理员" value="2" />
                <el-option label="普通员工" value="3" />
              </el-select>
            </el-form-item>
            <el-form-item label="所属影厅">
              <!-- 自动提示功能 -->
              <el-autocomplete style="width: 350px;" v-model="queryData.movieHallName"
                :fetch-suggestions="hallAutocomplete" clearable></el-autocomplete>
            </el-form-item>
            <!-- <el-form-item label="员工分数">
              <el-input v-model="queryData.score" placeholder="" clearable />
            </el-form-item> -->
            <el-button type="primary" @click="onSearch" style="transform: translateY(-10px);">查询</el-button>
          </el-form>
        </div>
        <div class="btnGroupArea">
          <el-button size="large" type="success" circle :icon="RefreshLeft" :loading="refreshLoading"
            @click="handleClickRefresh"></el-button>
          <el-tooltip content="新增员工" effect="dark" placement="top-end">
            <el-button size="large" type="primary" :icon="Plus" circle @click="handleClickAddEmp"></el-button>
          </el-tooltip>
        </div>
      </div>
      <!-- 表格部分 -->
      <div class="content">
        <div class="tableArea">
          <el-table :data="empList" v-if="empList.length > 0" style="font-size: 17px;">
            <el-table-column label="姓名" prop="name"></el-table-column>
            <el-table-column label="工号" prop="jobNumber"></el-table-column>
            <el-table-column label="头像" prop="avatar">
              <template #default="scope">
                <div style="width: 50px; height: 50px; border-radius: 50%; background-color: #fff; overflow: hidden;">
                  <img :src="scope.row.avatar" alt="" style="width: 100%; height: 100%; border-radius: inherit;">
                </div>
              </template>
            </el-table-column>
            <el-table-column label="角色" prop="role" width="120">
              <template #default="scope">
                <span v-if="scope.row.role === 2" style="color: green;">管理员</span>
                <span v-else>员工</span>
                <!-- <el-tag type="warning" >管理员</el-tag>
                <el-tag type="primary" v-else>员工</el-tag> -->
              </template>
            </el-table-column>
            <el-table-column label="性别" prop="gender" width="80">
              <template #default="scope">
                {{ scope.row.gender === 1 ? '男' : '女' }}
              </template>
            </el-table-column>
            <el-table-column label="年龄" prop="age" width="80"></el-table-column>
            <el-table-column label="手机号" prop="phone"></el-table-column>
            <el-table-column label="所属影厅" prop="movieHallName" width="350" show-overflow-tooltip></el-table-column>
            <!-- <el-table-column label="顾客评分" prop="score"></el-table-column> -->
            <el-table-column label="状态" prop="status">
              <template #default="scope">
                <el-tag type="warning" v-if="scope.row.status === 0">请假中</el-tag>
                <el-tag type="success" v-else>正常</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" align="center" width="260">
              <template #default="scope">
                <div style="display: flex; justify-content: space-between;">
                  <!-- 把这个发消息移动到详情页面 -->
                  <!-- <el-button type="success" :icon="Promotion"></el-button> -->
                  <!-- <el-divider direction="vertical" /> -->
                  <el-button type="primary" @click="handleClickDetail(scope.row)">详情</el-button>
                  <el-divider direction="vertical" />
                  <el-button type="success" @click="handleClickLeave(scope.row)">请假</el-button>
                  <el-divider direction="vertical" />
                  <el-button type="danger" @click="handleDeleteSingle(scope.row.id)">删除</el-button>
                </div>
              </template>
            </el-table-column>
          </el-table>
          <el-empty :image-size="200" descriptin="暂无数据" v-else />
        </div>
        <!-- <div>注意新增员工要指定角色，然后自动生成工号，管理端的登录都是使用工号进行登录</div> -->
        <div class="pageNavigation">
          <!-- 这个分页条不能设置每页的数据 -->
          <el-pagination background layout="total, prev, pager, next, jumper" size="large" :total="empListTotal"
            @current-change="currentChange" v-model:currentPage="queryData.currentPage" v-model:page-size="queryData.pageSize" :pager-count="11" />
        </div>
      </div>


      <!-- 抽屉组件 -->
      <el-drawer v-model="drawerVisible" direction="ltr" class="drawer">
        <template #header>
          <h4>
            员工详情
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
            <span style="color: red;" v-if="detailData.role === 2">{{ detailData.role === 2 ? '影厅管理员' : '员工' }}</span>
            <span style="color: green;" v-else>{{ detailData.role === 2 ? '影厅管理员' : '员工' }}</span>
          </h4>
        </template>
        <template #default>
          <!-- 主体 -->
          <div style="width: 100%; padding: 10px 15px 10px 15px;">
            <el-form :model="detailData" :rules="rules" class="demo-form-inline">
              <!-- 头像 -->
              <div style="width: 100%; height: 270px; margin-bottom: 30px;">
                <div
                  style="width: 50%; height: 100%; margin-left: 50%; transform: translateX(-50%); background-color: pink; overflow: hidden;border-radius: 5px;">
                  <img :src="ikun" alt="avatar" style="width: 100%;">
                </div>
              </div>
              <div>
                <el-form-item label="工号">
                  <el-input v-model="detailData.jobNumber" disabled></el-input>
                </el-form-item>
              </div>
              <div style="display: flex; justify-content: space-between; margin-top: 30px;">
                <el-form-item label="姓名" style="margin-right: 50px;">
                  <el-input v-model="detailData.name"></el-input>
                </el-form-item>
                <el-form-item label="年龄" style="margin-right: 50px;">
                  <el-input-number v-model="detailData.age" :min="18" :max="65" />
                </el-form-item>
                <div style="width: 130px;">
                  <el-form-item label="性别: ">
                    <span style="font-size: 17px; line-height: 40px; color: brown;">{{ detailData.gender === 1 ? '男' :
                      '女' }}</span>
                    <!-- <el-input v-model="detailData.gender_str" type="text" clearable></el-input> -->
                  </el-form-item>
                </div>
              </div>
              <!-- 第三行 -->
              <div style="margin-top: 30px; display: flex; justify-content: space-between;">
                <el-form-item label="邮箱">
                  <el-input type="text" v-model="detailData.email"></el-input>
                </el-form-item>
                <el-form-item label="手机号">
                  <el-input type="text" v-model="detailData.phone"></el-input>
                </el-form-item>
              </div>
              <!-- 第四行 -->
              <div style="font-size: 16px; margin-top: 30px;">
                <el-form-item label="所属影厅id"> <el-tag type="primary" style="margin-left: 30px;">{{ detailData.movieHall
                    }}</el-tag> </el-form-item>
              </div>
              <!-- 影厅地址 -->
              <div>
                <el-form-item label="影厅地址">
                  <span style="font-size: 16px; padding-left: 30px; line-height: 40px;color: plum;">{{
                    detailData.movieHallName }}</span>
                </el-form-item>
              </div>
              <!-- 评分，已取消该逻辑，只有电影能够进行评分 -->
              <!-- <div style="margin-top: 30px;">
                <el-form-item lable="用户评分">
                  <el-rate v-model="detailData.score" disabled show-score text-color="#ff9900"
                    score-template="{value} 分" />
                </el-form-item>
              </div> -->
            </el-form>
          </div>
        </template>
        <template #footer>
          <div style="flex: auto">
            <el-button size="large" @click="drawerVisible = false">取消</el-button>
            <el-button size="large" type="primary" @click="handleModifyEmployeeInfo">确认</el-button>
            <el-button size="large" type="success" @click="modifyAdmin">设为管理员</el-button>
          </div>
        </template>
      </el-drawer>

    </div>
  </el-scrollbar>
</template>

<style scoped>
:deep(.el-rate .el-rate__icon) {
  font-size: 36px;
}

:deep(.el-rate__text) {
  font-size: 24px;
}

:deep(.el-tag) {
  width: 60px;
  height: 40px;
  font-size: 16px;
}

:deep(.el-input-number) {
  width: 130px;
  height: 40px;
}

:deep(.el-form-item__label) {
  font-size: 17px;
  line-height: 40px;
}

:deep(.el-drawer) {
  width: 40% !important;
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
  flex: 9;
  margin-right: 10px;
  display: flex;
  align-items: center;
  padding-left: 30px;
  margin-top: 10px;
  margin-bottom: 20px;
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
/* .demo-form-inline .el-input {
  --el-input-width: 250px;
  --el-input-height: 40px;
  font-size: 16px;
  line-height: 40px;
} */

:deep(.genderIpt .el-input) {
  --el-input-width: 40px;
  --el-input-height: 40px;
  font-size: 16px;
  line-height: 40px;
}

.demo-form-inline .el-select {
  --el-select-width: 220px;
  --el-select-height: 40px;
  line-height: 40px;
}

.content {
  margin-top: 20px;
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