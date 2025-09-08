<script setup>

</script>
<template>
<div style=" width: 100%; height: 100%;" class="color">
  <div class="container" style="transform: translate(500px, 300px);">
    <div class="box">
        <div class="circle"></div>
    </div>
    <p class="content" style="color: black;">Fantasy space</p>  
  </div>  
</div>
</template>

<style scoped>
.color {
    /* background-color: rgb(45, 45, 45); */
    background-color: #fff;
}
.container .content {
    /* display: inline-block; */
    font-size: 16px;
    color: black;
    text-align: center;
    line-height: 50px;
    font-weight: 700;
    font-family: 'LiSu' 'Microsoft YaHei';
    margin-right: 15px;
}
.box .circle {
    position: absolute;
    top: -7px;
    right: -13px;
    width: 36px;
    height: 36px;
    border-radius: 50%;
    background-color: skyblue;
}
.box {
    position: relative;
    width: 40px;
    height: 40px;
    border-radius: 4px;
    border-bottom-left-radius: -4px;
    background-color: rgba(105, 33, 238, .8);
}
.container {
    display: flex;
    justify-content: space-between;
    width: 200px;
    height: 50px;
    /* border: 1px solid red; */
}
* {
    user-select: none;
}
</style>