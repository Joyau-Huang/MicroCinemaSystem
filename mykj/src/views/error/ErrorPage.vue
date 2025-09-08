<script setup>
import { useRouter } from 'vue-router';
const router = useRouter()
</script>
<template>
    <div class="body">
        <div class="centerBox">
            <div class="mainUpperBox">
                <!--提示信息-->
                <span class="info">This page cannot
                    <br>
                    be accessed
                </span>
                <div class="circleBox">
                    <div class="pointer"></div>
                </div>
                <div class="firstBook">
                    <a href="#">HOME &nbsp;&nbsp; PAGE</a>
                </div>
                <div class="secondBook">
                    <a href="#">ABOUT &nbsp;&nbsp; CHINA</a>
                </div>
                <div class="thirdBook">4 0 4</div>
                <div class="fourBook"><a href="#">空间🌏</a></div>
                <div class="fiveBook"><a href="#">梦影</a></div>
            </div>
            <div class="leftDoor"></div>
            <div class="rightDoor"></div>
        </div>
        <!--给下面加个震动特效-->
        <!--加个回首页的按钮-->
        <div class="footer">
            <p class="title">Error &nbsp;&nbsp;&nbsp; 404</p>
            <span style="color: black">哦哦， 资源不见了...</span>
            <br>
            <button class="btn" @click="router.push('/')">返回</button>
        </div>
    </div>
</template>

<style scoped>
* {
    margin: 0;
    padding: 0;
}

.body {
    /* background: #446072; */
    /* background-color: rgb(55, 204, 192); */
    perspective: 1000px;
}

a {
    text-decoration: none;
}

.centerBox {
    position: relative;
    margin: 140px auto;
    width: 508px;
    height: 270px;
    background-color: #374d5b;
    border: 8px solid #374d5b;
    border-radius: 5px;
    transform-style: preserve-3d;
}

.centerBox .mainUpperBox {
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
    background-color: #577080;
}

.mainUpperBox .info {
    position: absolute;
    top: 31px;
    left: 282px;
    width: 200px;
    height: 70px;
    font-size: 22px;
    /* background-color: wheat; */
    color: white;
}

/*箭头的圆弧*/
.circleBox {
    position: absolute;
    width: 67px;
    height: 64px;
    top: 55px;
    left: 211px;
    /* background-color: wheat; */
    border-top: 2px solid white;
    border-radius: 50%;
    transform: rotateZ(-25deg);
}

.circleBox .pointer {
    position: absolute;
    top: 0;
    left: 0;
    width: 20px;
    height: 20px;
    /* background-color: white; */
    border-left: 1px solid white;
    border-bottom: 1px solid white;
    border-radius: 2px;
    transform: translateX(-2px) translateY(3px) rotateZ(-5deg);
}

.firstBook,
.secondBook,
.fourBook,
.fiveBook {
    /*hover过渡*/
    transition: all .5s;
}

.firstBook {
    position: absolute;
    /* bottom: 5px; */
    left: 60px;
    width: 220px;
    height: 40px;
    text-align: center;
    /* color: white; */
    line-height: 37px;
    background-color: #687f8d;
    border-radius: 5px;
    transform-origin: left bottom;
    transform: rotateZ(-90deg);
    animation: firstBookDrop 1s linear 0s forwards;
}

.firstBook a {
    color: white;
}

@keyframes firstBookDrop {
    to {
        bottom: 5px;
    }

    from {
        bottom: 30px;
    }
}

.secondBook {
    position: absolute;
    bottom: -35px;
    left: 123px;
    width: 210px;
    height: 40px;
    text-align: center;
    line-height: 37px;
    /* color: antiquewhite; */
    background-color: #687f8d;
    border-radius: 5px;
    transform-origin: left top;
    /* transform: rotateZ(-105deg); */
    animation: secondBookRotate 1s ease-out 0s forwards;
}

.secondBook a {
    color: antiquewhite;
}

@keyframes secondBookRotate {
    to {
        transform: rotateZ(-105deg);
    }

    from {
        transform: rotateZ(-95deg);

    }
}

.thirdBook {
    position: absolute;
    bottom: 5px;
    left: 235px;
    width: 230px;
    height: 50px;
    text-align: center;
    color: white;
    font-size: 25px;
    font-weight: 700px;
    font-style: initial;
    line-height: 50px;
    /* background-color: #fff; */
    border: 1px solid white;
    border-radius: 6px;
    transform-origin: left bottom;
    transform: rotateZ(-90deg);
}

.centerBox div[class$="Door"] {
    position: absolute;
    width: 188px;
    height: 100%;
    border-radius: 5px;
    text-align: center;
    line-height: 270px;
    color: white;
    /* background-color: #374d5b; */
}

.fourBook {
    position: absolute;
    bottom: 5px;
    /* right: 30px; */
    width: 210px;
    height: 55px;
    background-color: #677d8b;
    text-align: center;
    color: white;
    line-height: 55px;
    border-radius: 7px;
    animation: fourBookMove 5s linear 0s infinite alternate;
}

.fourBook a {
    font-size: 18px;
    color: skyblue;
}

@keyframes fourBookMove {
    to {
        right: 30px;
    }

    33% {
        right: 35px;
    }

    66% {
        right: 25px;
    }

    from {
        right: 30px;
    }
}

.fiveBook {
    position: absolute;
    /* bottom: 64px; */
    right: 7px;
    width: 210px;
    height: 55px;
    background-color: #677d8b;
    text-align: center;
    color: white;
    line-height: 55px;
    border-radius: 7px;
    animation: fiveBookMove 5s linear 5s infinite alternate, fiveBookDrop 1s linear 0s forwards;
}

.fiveBook a {
    font-size: 16px;
    color: orange;
}

@keyframes fiveBookMove {
    to {
        right: 7px;
    }

    33% {
        right: 12px;
    }

    66% {
        right: 5px;
    }

    from {
        right: 7px;
    }
}

@keyframes fiveBookDrop {
    to {
        bottom: 64px;
    }

    from {
        bottom: 150px;
    }
}

/*鼠标经过的样式*/
.firstBook:hover,
.secondBook:hover,
.fourBook:hover,
.fiveBook:hover {
    background-color: #374d5b;
    /* color: #fff; */
    /*加上虚线边框*/
    /* border: 1px dashed #30414c; */
    /* border: 1px dashed rgb(97, 127, 138); */
}

.centerBox .leftDoor {
    top: 0;
    left: 0;
    background-color: #374d5b;
    transform-origin: left center;
    /* transform: rotateY(-150deg); */
    animation: leftRotate 8s linear 0s infinite alternate;
}

@keyframes leftRotate {
    to {
        transform: rotateY(-140deg);
    }

    30% {
        transform: rotateY(-150deg);
    }

    75% {
        transform: rotateY(-135deg);
    }

    from {
        transform: rotateY(-130deg);
    }
}

/*左边门的把手*/
.centerBox .leftDoor::after {
    content: '';
    position: absolute;
    top: 48%;
    right: 11px;
    width: 10px;
    height: 24px;
    background-color: #30414c;
    border-radius: 50%;
}

.centerBox .rightDoor {
    top: 0;
    right: 0;
    background-color: #374d5b;
    transform-origin: right center;
    /* transform: rotateY(150deg); */
    animation: rightRotate 8s linear 0.1s infinite alternate;
}

@keyframes rightRotate {
    to {
        transform: rotateY(143deg);
    }

    30% {
        transform: rotateY(148deg);
    }

    75% {
        transform: rotateY(137deg);
    }

    from {
        transform: rotateY(128deg);
    }
}

/*右边门的把手*/
.centerBox .rightDoor::after {
    content: '';
    position: absolute;
    top: 48%;
    left: 11px;
    width: 10px;
    height: 24px;
    background-color: #30414c;
    border-radius: 50%;
}

.footer {
    margin-top: -90px;
    width: 100%;
    height: 200px;
    /* background-color: orange; */
    text-align: center;
}

.footer p {
    margin-bottom: 50px;
    font-size: 45px;
    font-style: italic;
    color: white;
    /* background-color: pink; */
    animation: footerMove .3s linear 0s forwards;
}

@keyframes footerMove {
    to {
        transform: translateX(0px);
    }

    15% {
        transform: translateX(30px) translateY(-8px);
    }

    20% {
        transform: translateX(20px) translateY(-5px);
    }

    35% {
        transform: translateX(0px) translateY(0px);
    }

    50% {
        transform: translateX(-20px) translateY(5px);
    }

    60% {
        transform: translateX(-10px) translateY(10px);
    }

    70% {
        transform: translateX(0px) translateY(3px);
    }

    80% {
        transform: translateX(15px) translateY(-5px);
    }

    85% {
        transform: translateX(0px) translateY(0px);
    }

    90% {
        transform: translateX(-3px) translateY(6px);
    }

    95% {
        transform: translateX(-7px) translateY(2px);
    }

    from {
        transform: translateX(0px);
    }
}

.footer span {
    font-size: 25px;
    color: wheat;
}

.footer .btn {
    margin-top: 40px;
    /* outline: none; */
    width: 100px;
    height: 45px;
    text-align: center;
    line-height: 45px;
    color: white;
    border-radius: 10px;
    font-size: 18px;
    background-color: #30414c;
    cursor: pointer;
    transition: all .3s;
}

.footer .btn:hover {
    transform: scale(1.1);
    color: #374d5b;
    background-color: #fff;
}
</style>