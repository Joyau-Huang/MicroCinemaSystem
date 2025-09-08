<script setup>
import { ref } from 'vue'
const props = defineProps({
    number: Number
})
</script>

<template>
    <div class="box">
        <div class="left">
            <div class="leftContent" > 
                <slot name="descriptionIcon"></slot>
            </div>
        </div>
        <div class="right">
            <div class="dataBox">
                {{ props.number }}
            </div>
        </div>
    </div>
</template>

<style scoped>
.box {
    width: 300px;
    height: 90px;
    /* background-color: rgb(249, 218, 160); */
    background-color: rgba(64, 158, 255, .2);
    border-radius: 6px;
    display: flex;
    justify-content: space-between;
    padding: 15px;
    cursor: pointer;
}
.left,
.right {
    /* border: 1px solid black; */
    border-radius: inherit;
}
.left {
    flex: 1;
    position: relative;
}
.right {
    flex: 1;
    position: relative;
}
.left .leftContent {
    /* width: 30px;
    height: 30px;
    background-color: pink;
    position: absolute;
    top: 0;
    left: 0; */
    display: flex;
    align-items: center;
    color: rgb(34, 33, 33);
    font-size: 17px;
    line-height: 11px;
    padding-top: 9px;
}
.right .dataBox {
    position: absolute;
    top: 0;
    right: 0;
    min-width: 40px;
    max-height: 60px;
    /* background-color: purple; */
    text-align: center;
    line-height: 60px;
    font-size: 24px;
    font-weight: 500;
    overflow: hidden;
    margin-right: 10px;
}
</style>