<template>
  <div class="home">
    <img alt="Vue logo" src="../assets/logo.png">
    <HelloWorld msg="Welcome to Your Vue.js App"/>
  </div>
</template>

<script>
// @ is an alias to /src
import HelloWorld from '@/components/HelloWorld.vue'

export default {
  name: 'HomeView',
  components: {
    HelloWorld
  }
}
</script>

<style scoped>
/* 现有代码... */
.header {
    background-color: #004085; /* 示例头部背景颜色 */
    color: #fff; /* 头部文字颜色 */
}
/* 其他样式... */
</style>
