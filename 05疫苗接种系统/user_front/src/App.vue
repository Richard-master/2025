<template>
  <div id="app">
    <nav class="nav-menu">
      <router-link to="/">首页</router-link>
      <router-link v-if="isLoggedIn" to="/vaccine-appointment">疫苗预约</router-link>
      <router-link to="/sites">疫苗站点</router-link>
      <!-- <router-link to="/vaccination-history">接种历史</router-link> -->
      <router-link to="/user-center" v-if="isLoggedIn">个人中心</router-link>
      <router-link to="/login" v-if="!isLoggedIn">登录</router-link>
      <router-link to="/login" v-else @click.native.prevent="toggleLogin"><div>退出登录</div></router-link>
    </nav>
    <div class="main-content">
      <router-view/>
    </div>
    <footer class="footer">
      <p>© 2025 疫苗接种系统.</p>
      <p>联系我们: contact@疫苗接种.com</p>
    </footer>
  </div>
</template>
<script>
import { mapState, mapActions } from 'vuex'

export default {
  computed: {
    ...mapState(['isLoggedIn'])
  },
  mounted() {
    const isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';
    const user = localStorage.getItem('vaccinationUserInfo');
    console.log('用户信息:', user);
    console.log('登录状态:', isLoggedIn);
    this.$store.commit('setIsLoggedIn', isLoggedIn);
    this.$store.commit('setUser', user);
  },
  watch: {
    isLoggedIn(newVal) {
      if (newVal) {
        console.log('用户已登录');
      } else {
        console.log('用户已退出登录');
      }
    }
  },
  methods: {
    ...mapActions(['setIsLoggedIn', 'setUser', 'logout']),
    toggleLogin() {
      console.log('退出登录');
      this.logout();
    }
  }
}
</script>
<style>
#app {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  /* text-align: center; */
  color: #2c3e50;
}

.nav-menu {
  background-color: #fff;
  padding: 1rem;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 100;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.main-content {
  flex: 1;
  padding-top: 90px; /* 导航栏的高度(60px)加上一些额外空间 */
}

.nav-menu a {
  font-weight: bold;
  color: #2c3e50;
  text-decoration: none;
  margin: 0 1rem;
  padding: 0.5rem 1rem;
  border-radius: 4px;
  transition: all 0.3s ease;
}

.nav-menu a:hover {
  background-color: #f5f5f5;
}

.nav-menu a.router-link-exact-active {
  color: #42b983;
  background-color: #e8f5e9;
}

/* 为了防止导航栏遮挡内容，给主内容区域添加上边距 */
.router-view {
  margin-top: 70px;
}

.footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 1rem;
  text-align: center;
  box-shadow: 0 -2px 4px rgba(0, 0, 0, 0.1);
}

.footer-links {
  margin: 0.5rem 0;
}

.footer-links a {
  color: #fff;
  text-decoration: none;
  margin: 0 0.5rem;
}

.footer-links a:hover {
  text-decoration: underline;
}
</style>
