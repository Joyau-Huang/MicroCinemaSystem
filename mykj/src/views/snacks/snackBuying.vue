<script setup>
import { ref, onMounted, watch, computed } from 'vue'
import { EditPen, DeleteFilled, Plus, ShoppingCart, CloseBold, Select } from '@element-plus/icons-vue'
import snack from '@/img/empty.png'
import { getAllSnackDataService } from '@/api/snackService.js'
import { addSnackOrdersService } from '@/api/orderService.js'
import { useShoppingcartStore, useUserStore } from '@/stores'
const ShoppingCartStore = useShoppingcartStore()
const userStore = useUserStore()
const currentSelectSnackList = ref([]) // 当前加入购物车的零食列表
const totalPrice = ref(0) // 总价格
const allData = ref([])
const snackList = ref([])
const fruitList = ref([])
const waterList = ref([])
const mySnackCount = ref(0)  // 购物车中零食的种类量
const drawer = ref(false) // 抽屉
// 计算总价
const calculateTotalSmallTotal = () => {
    const sum = currentSelectSnackList.value.reduce((acc, item) => {
        return acc + item.smallTotal; // 累加每个商品的 smallTotal
    }, 0);
    // 保留 1 位小数，超过则向下取整
    totalPrice.value = Math.floor(sum * 10) / 10;
};
// 监听零食列表，一旦数据改变，就将新数据持久化到本地
watch(currentSelectSnackList, (n, o) => {
    console.log('监听到改变', n);
    ShoppingCartStore.setShoppingcart(currentSelectSnackList.value)
    calculateTotalSmallTotal()
}, { deep: true })
// 计算当前零食列表的小计
// 计算小计并保留 1 位小数（超过则向下取整）
const calculateSmallTotal = () => {
    currentSelectSnackList.value.forEach(item => {
        // 使用 Vue 的响应式系统动态添加 smallTotal 属性
        // total * 10：将小数点右移一位。
        // Math.floor(...)：向下取整。
        // 10：将小数点左移一位，恢复原来的小数位数。
        item.smallTotal = computed(() => {
            const total = item.price * item.myCount;
            // 保留 1 位小数，超过则向下取整
            return Math.floor(total * 10) / 10;
        });
    });
};

// 拉取列表
const getSnackData = async () => {
    // 拉取全部数据（零食加水果加饮料）
    const res = await getAllSnackDataService()
    if (res.code === 0) {
        allData.value = res.data
    }
    // 分别计算三种数据的值
    snackList.value = allData.value.filter(item => item.category === '零食')
    fruitList.value = allData.value.filter(item => item.category === '水果')
    waterList.value = allData.value.filter(item => item.category === '饮料')
}
onMounted(() => {
    getSnackData()
    mySnackCount.value = ShoppingCartStore.shoppingcart.length  // 拉取之前的购物车数据
    currentSelectSnackList.value = ShoppingCartStore.shoppingcart
    // 计算一下小计
    calculateSmallTotal()
    // 计算总价
    calculateTotalSmallTotal()
})
// 查看购物车
const handleClickShopingCart = () => {
    drawer.value = true
    // 重新计算一下小计和总价
    calculateSmallTotal()
    calculateTotalSmallTotal()
}
// 添加零食到购物车
const handleClickAddToCar = (item) => {
    // 判断该零食在购物车中是否已经存在
    let isExist = currentSelectSnackList.value.some(snack => snack.id === item.id)
    console.log('是否已经存在', isExist);
    if (isExist) {
        // 存在，更新数量
        let index = currentSelectSnackList.value.findIndex(snack => snack.id === item.id)
        console.log('index', index);
        currentSelectSnackList.value[index].myCount++
    } else {
        // 不存在
        item.myCount = 1
        currentSelectSnackList.value.push(item)
        mySnackCount.value++  // 种类加1
    }
}
// 清除一个商品
const deleteItem = (id) => {
    currentSelectSnackList.value = currentSelectSnackList.value.filter(snack => snack.id !== id)
    // 改变徽章中的种类数
    mySnackCount.value = currentSelectSnackList.value.length
}
// 清空购物车
const clearAllSnack = () => {
    currentSelectSnackList.value = []
    mySnackCount.value = 0
}
// 在购物车中改变了数量
const handleCountChange = (id) => {
    console.log('数量改变');
}
// 点击去下单
const params = ref({
    userId: userStore.userInfo.id,
})
const handleClickPay = async (snack) => {
    // 下单一定打开了抽屉，这时候计算属性会重新计算一遍，在这里设置订单总价格和明细,注意，下面两个参数必须在这里设置，否则后端获取不到
    params.value.price = totalPrice.value
    params.value.snackDetail = currentSelectSnackList.value
    // 新增零食订单
    const res = await addSnackOrdersService(params.value)
    if (res.code === 0) {
        drawer.value = false
        // 给出提示
        ElNotification({
            title: '下单成功',
            message: '请前往我的订单进行付款',
            type: 'success',
        })
    }
}
</script>

<template>
    <div style="width: 100%; height: 100%; padding: 30px 15px; background-color: #fff; overflow: hidden;">
        <el-scrollbar height="780">
            <header class="globalOperator">
                <div style="min-width: 1000px; margin-right: 600px;">
                    <el-alert title="该店零食不支持外送，购买零食前，请确保您在该店预定了包厢，我们将在您观影前，将零食备好" type="warning" />
                </div>
                <div style="margin-right: 30px;">
                    <el-badge :value="mySnackCount" v-if="mySnackCount > 0">
                        <el-button :icon="ShoppingCart" type="primary" size="large"
                            @click="handleClickShopingCart">查看购物车</el-button>
                    </el-badge>
                    <el-button v-else :icon="ShoppingCart" type="primary" size="large"
                        @click="handleClickShopingCart">查看购物车</el-button>
                </div>
            </header>
            <el-tabs tab-position="left" style="height: 100%" class="demo-tabs">
                <el-tab-pane label="零食">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 85px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in snackList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">销量：{{ item.count }}</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status"></div>
                                    <div>
                                        <el-button type="primary" circle :icon="Plus"
                                            @click="handleClickAddToCar(item)"></el-button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 水果 -->
                <el-tab-pane label="水果">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 85px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in fruitList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">销量：{{ item.count }}</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status"></div>
                                    <div>
                                        <el-button type="primary" circle :icon="Plus"
                                            @click="handleClickAddToCar(item)"></el-button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
                <!-- 饮料 -->
                <el-tab-pane label="酒水饮料">
                    <el-scrollbar height="780">
                        <div
                            style="width: 1480px; border-radius: 5px; padding-top: 10px; padding-left: 85px; overflow: hidden;">
                            <div class="snackItemBox" v-for="item in waterList" :key="item.id">
                                <div class="imgBox">
                                    <img :src="item.pic || snack" alt="item">
                                </div>
                                <div class="snackName">{{ item.name }}</div>
                                <div class="snackPrice">
                                    <div class="price">￥{{ item.price }}</div>
                                    <div class="count">销量：{{ item.count }}</div>
                                </div>
                                <div class="snackOperator">
                                    <div class="status"></div>
                                    <div>
                                        <el-button type="primary" circle :icon="Plus"
                                            @click="handleClickAddToCar(item)"></el-button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </el-scrollbar>
                </el-tab-pane>
            </el-tabs>

        </el-scrollbar>

        <!-- 抽屉组件，购物车 -->
        <el-drawer v-model="drawer" direction="ltr" title="我的购物车" size="60%">
            <div class="drawerMain">
                <div class="row" v-for="item in ShoppingCartStore.shoppingcart" :key="item.id"
                    v-if="ShoppingCartStore.shoppingcart.length > 0">
                    <div class="pic">
                        <img :src="item.pic || snack" alt="snack">
                    </div>
                    <div class="info">
                        <p class="info-goodsName">{{ item.name }}</p>
                        <p class="info-price">￥ {{ item.price }}</p>
                    </div>
                    <div class="priceSmallTotal">
                        <p class="priceSmallTotalHeader">小计
                            <el-tag type="primary" size="large">￥ {{ item.smallTotal }}</el-tag>
                        </p>
                    </div>
                    <div class="operationBox">
                        <div class="remove">
                            <div style="padding-top: 20px; margin-right: 20px;">
                                <el-button type="danger" :icon="DeleteFilled" @click="deleteItem(item.id)"></el-button>
                            </div>
                        </div>
                        <div class="countBox">
                            <div style="padding-left: 8px;">
                                <el-input-number size="large" v-model="item.myCount" :min="1"
                                    @change="handleCountChange(item.id)" />
                            </div>
                        </div>
                    </div>
                </div>
                <el-empty description="您的购物车空空如也" v-else></el-empty>
            </div>
            <div class="drawerFooter" v-if="ShoppingCartStore.shoppingcart.length > 0">
                <div style="display: flex; justify-content: flex-end; margin-right: 20px;">
                    <div style="margin-right: 200px; line-height: 40px;">合计： {{ totalPrice }} 元</div>
                    <el-button type="success" :icon="Select" @click="handleClickPay(item)">去下单</el-button>
                    <el-button type="danger" :icon="CloseBold" @click="clearAllSnack">清空购物车</el-button>
                </div>
            </div>
        </el-drawer>
    </div>
</template>

<style scoped>
.row {
    width: 100%;
    height: 200px;
    padding-left: 15px;
    padding-top: 25px;
    /* background-color: rgba(218, 241, 243, 0.5); */
    border-radius: 5px;
    margin-bottom: 10px;
    transition: all .5s;
    display: flex;
    justify-content: space-between;
}

.row:hover {
    /* background-color: rgba(214, 232, 240, 0.8); */
    box-shadow: rgba(60, 64, 67, 0.3) 0px 1px 2px 0px, rgba(60, 64, 67, 0.15) 0px 2px 6px 2px;
}

.row .pic {
    width: 150px;
    height: 150px;
    border-radius: 3px;
    /* background-color: palegreen; */
    overflow: hidden;
}

.row .info {
    width: 500px;
    margin-right: 20px;
}

.row .info .info-goodsName {
    padding-left: 20px;
    padding-top: 40px;
    height: 80px;
    font-size: 18px;
    color: #3a3a3a;
    overflow: hidden;
    white-space: nowrap;
}

.row .info .info-price {
    height: 60px;
    padding-left: 20px;
    padding-top: 30px;
    font-size: 17px;
    color: #3a3a3a;
}

.row .priceSmallTotal {
    width: 200px;
    margin-right: 20px;
}

.priceSmallTotalHeader {
    font-size: 18px;
    color: #3a3a3a;
    margin: 60px auto;
    line-height: 60px;
}

:deep(.el-tag) {
    font-size: 18px;
}

.priceSmallTotalTag {
    padding-left: 20px;
    padding-top: 30px;
}

.row .operationBox {
    width: 200px;
}

.operationBox .remove {
    height: 50%;
    display: flex;
    justify-content: flex-end;
}

.operationBox .countBox {
    height: 50%;
}

.drawerMain {
    width: 100%;
    margin-bottom: 30px;
}

.row .pic img {
    width: 100%;
    border-radius: inherit;
}

.drawerFooter {
    width: 100%;
    height: 40px;
}

/**文件上传 */
:deep(.avatar-uploader .avatar) {
    width: 178px;
    height: 178px;
    display: block;
}

:deep(.avatar-uploader .el-upload) {
    border: 1px dashed var(--el-border-color);
    /* border: 1px dashed #ccc; */
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    transition: var(--el-transition-duration-fast);
}

:deep(.avatar-uploader .el-upload:hover) {
    border-color: var(--el-color-primary);
}

:deep(.el-icon.avatar-uploader-icon) {
    font-size: 28px;
    color: #8c939d;
    width: 178px;
    height: 178px;
    text-align: center;
}

* {
    user-select: none;
}

.globalOperator {
    width: 100%;
    height: 60px;
    /* background-color: pink; */
    margin-bottom: 30px;
    display: flex;
    justify-content: flex-end;
    padding: 10px 20px;
}

.snackItemBox {
    float: left;
    /* background-color: rgb(67, 67, 66); */
    margin-right: 50px;
    margin-bottom: 50px;
    width: 310px;
    /* height: 270px; */
    height: 390px;
    /* background-color: pink; */
    border-radius: 8px;
    transition: all .3s;
    box-shadow: rgba(60, 64, 67, 0.3) 0px 1px 2px 0px, rgba(60, 64, 67, 0.15) 0px 1px 3px 1px;
}

.imgBox {
    width: 100%;
    height: 260px;
    /* background-color: aquamarine; */
    border-radius: inherit;
    border-bottom-right-radius: 0;
    border-bottom-left-radius: 0;
    overflow: hidden;
}

.imgBox img {
    width: 100%;
    border-radius: inherit;
    /**稍微偏上一些 */
    transform: translateY(-20px);
}

.snackItemBox:nth-of-type(4n) {
    margin-right: 0px;
}

.snackItemBox:hover {
    cursor: pointer;
    transform: translate(2px, -2px);
}

.snackName {
    width: 100%;
    height: 40px;
    /* background-color: aqua; */
    border-radius: inherit;
    text-align: left;
    padding-left: 5px;
    line-height: 50px;
    color: #3a3a3a;
    font-size: 16px;
    white-space: nowrap;
    overflow: hidden;
}

.snackPrice {
    width: 100%;
    border-radius: inherit;
    /* background-color: papayawhip; */
    height: 40px;
    display: flex;
    line-height: 40px;
    justify-content: space-between;
}

.snackItemBox .price {
    flex: 1;
    padding-left: 5px;
    color: orangered;
    font-weight: 600;
    font-size: 17px;
    /* border: 1px solid black; */
}

.snackItemBox .count {
    flex: 1;
    padding-left: 70px;
    font-size: 15px;
    color: #747474;
    /* border: 1px solid black; */
}

.snackOperator {
    width: 100%;
    height: 38px;
    border-radius: inherit;
    border-top-left-radius: 0px;
    border-top-right-radius: 0px;
    /* background-color: #ccc; */
    padding-top: 8px;
    display: flex;
    justify-content: space-between;
    padding-right: 20px;
}

.snackOperator .status {
    display: flex;
    justify-content: flex-end;
    /* border: 1px solid black; */
    padding-left: 10px;
    /* transform: translateY(-5px); */
}

.demo-tabs>.el-tabs__content {
    padding: 32px;
    color: #6b778c;
    font-size: 32px;
    font-weight: 600;
}

/* .el-tabs--right .el-tabs__content,
.el-tabs--left .el-tabs__content {
  height: 100%;
} */
:deep(.el-tabs__item) {
    font-size: 20px;
    margin-bottom: 25px;
}
</style>