<template>
  <div id="app">
    <a-layout style="min-height: 100vh; display: flex; flex-direction: column;">
      <a-layout-header class="header">
        <div class="logo">问卷调查系统</div>
        <a-menu
          theme="dark"
          mode="horizontal"
          :selectedKeys="[$route.path]"
          :style="{ lineHeight: '64px' }"
        >
          <a-menu-item key="/survey-list">
              <router-link to="/survey-list">
                <a-icon type="form" />问卷列表
              </router-link>
            </a-menu-item>
          <!-- <a-menu-item key="/survey">
            <router-link to="/survey">
              <a-icon type="form" />问卷填写
            </router-link>
          </a-menu-item> -->
          <!-- <a-menu-item key="/analysis">
            <router-link to="/analysis">
              <a-icon type="bar-chart" />数据分析
            </router-link>
          </a-menu-item> -->
          <a-menu-item key="/feedback-history" v-if="isLogin">
            <router-link to="/feedback-history">
              <a-icon type="history" />反馈历史
            </router-link>
          </a-menu-item>
          <a-menu-item key="/profile" v-if="isLogin">
            <router-link to="/profile">
              <a-icon type="user" />个人中心
            </router-link>
          </a-menu-item>
          <a-menu-item v-if="!isLogin" key="/login" style="margin-left: auto;">
            <router-link to="/login">
              <a-icon type="login" />登录
            </router-link>
          </a-menu-item>
          <a-menu-item v-else key="/logout" style="margin-left: auto;" @click="logout">
            <a-icon type="logout" />退出登录
          </a-menu-item>
        </a-menu>
      </a-layout-header>
      <a-layout-content class="content" style="flex: 1;">
        <router-view></router-view>
      </a-layout-content>
      <a-layout-footer style="text-align: center">
        问卷调查系统 ©2025 Created
        <br />
        联系我们: xxxxxxxx.com | 电话: 123-456-7890
        <br />
        <a href="/privacy-policy" style="color: #1890ff;">隐私政策</a> | 
        <a href="/terms-of-service" style="color: #1890ff;">使用条款</a>
      </a-layout-footer>
    </a-layout>
  </div>
</template>

<script>
import { mapState } from 'vuex';
export default {
  name: 'App',
  created() {
    this.$store.commit('setIsLogin', !!localStorage.getItem('isLogin'));
    this.$store.commit('setUser', JSON.parse(localStorage.getItem('questionnaireuser')));
  },
  computed: {
    ...mapState(['isLogin'])
  },
  methods: {
    logout() {
      this.$store.commit('setIsLogin', false);
      localStorage.removeItem('questionnaireuser');
      localStorage.removeItem('isLogin');
      if (this.$route.path !== '/login') {
        this.$router.push('/login');
      }
    }
  }
}
</script>

<style scoped>
#app {
  height: 100vh;
}

.header {
  display: flex;
  align-items: center;
  padding: 0 50px;
  background: #001529;
}

.logo {
  color: white;
  font-size: 20px;
  font-weight: bold;
  margin-right: 48px;
}

.content {
  background: #f0f2f5;
}

.ant-menu-item a {
  color: rgba(255, 255, 255, 0.65);
}

.ant-menu-item-selected a {
  color: white;
}

/* 全局样式 */
body {
  margin: 0;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'PingFang SC',
    'Hiragino Sans GB', 'Microsoft YaHei', 'Helvetica Neue', Helvetica, Arial,
    sans-serif, 'Apple Color Emoji', 'Segoe UI Emoji', 'Segoe UI Symbol';
  background-color: #f0f0f0;
  color: #333;
}
</style>
