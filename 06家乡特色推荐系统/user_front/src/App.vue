<template>
  <div id="app">
    <div class="navbar">
      <div class="navbar-container">
        <!-- 标志和网站名称 -->
        <div class="navbar-brand">
          <img src="https://hebbkx1anhila5yf.public.blob.vercel-storage.com/image-uVeMjKsImaNheXCiOEhOu27zQ9c2Xc.png" alt="Panda Logo" class="logo">
          <div class="site-info">
            <div class="site-name">家乡特色</div>
          </div>
        </div>
        
        <!-- 导航链接 -->
        <div class="navbar-menu">
          <div class="nav-item" @click="navigateTo('/')">首页</div>
          <div class="nav-item" @click="navigateTo('/hometown-news')">家乡资讯</div>
          <div class="nav-item" @click="navigateTo('/special-cuisine')">特色美食</div>
          <div class="nav-item" v-if="isLoggedIn" @click="navigateTo('/recommended-products')">推荐产品</div>
          <div class="nav-item" v-if="isLoggedIn" @click="navigateTo('/recommended-travel')">推荐游玩</div>
          <div class="nav-item" v-if="isLoggedIn" @click="navigateTo('/profile')">个人中心</div>
          <div class="nav-item dropdown">
            <select v-model="selectedCity" @change="onCityChange">
              <option v-for="city in cities" :key="city.hometownId" :value="city.hometownId">{{ city.cityName }}</option>
            </select>
          </div>
        </div>
        
        <!-- 右侧控制 -->
        <div class="navbar-controls">
          <div v-if="!isLoggedIn" class="return-button" @click="navigateTo('/login')">登录</div>
          <div v-else class="return-button" @click="logout">退出登录</div>
        </div>
      </div>
    </div>
    <div class="content">
      <router-view/>
    </div>
    <!-- 添加底部 -->
    <footer class="footer">
      <div class="footer-content">
        <div class="footer-section">
          <h4>联系我们</h4>
          <p>邮箱: contact@hometown.com</p>
          <p>电话: +123 456 7890</p>
        </div>
        <div class="footer-section">
          <p>© 2025 家乡特色. 保留所有权利.</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
import { mapState, mapMutations } from 'vuex';
import axios from 'axios';
export default {
  name: 'PandaNavigation',
  data() {
    return {
      cities: [],
      selectedCity: '1'
    };
  },
  computed: {
    ...mapState({
      isLoggedIn: state => state.isLoggedIn
    })
  },
  created() {
    this.getHometown();
    // 在组件创建时检查localStorage中的登录状态
    const storedLoginStatus = JSON.parse(localStorage.getItem('isLoggedIn') || 'false');
    this.setLoginStatus(storedLoginStatus);
    const storedCity = localStorage.getItem('selectedCity');
    console.log('storedCity', storedCity);
    if (storedCity) {
      this.setSelectedCity(storedCity);
      console.log('storedCity', this.selectedCity);
    }
    this.selectedCity = this.$store.state.selectedCity;
    this.userInfo = JSON.parse(localStorage.getItem('characterUserInfo') || '{}');
    console.log('localStorage', localStorage.getItem('characterUserInfo'));
    console.log('characterUserInfo', this.userInfo);
    this.setUserInfo(this.userInfo);
    console.log('characterUserInfo', this.$store.state.userInfo);
  },
  watch: {
    isLoggedIn(newVal, oldVal) {
      if (newVal) {
        console.log('用户已登录');
      } else {
        console.log('用户已退出登录');
      }
    }
  },
  methods: {
    ...mapMutations(['setLoginStatus', 'setSelectedCity', 'setUserInfo']),
    getHometown() {
      axios.get('http://localhost:9999/hometown').then(response => {
        this.cities = response.data;
        console.log('cities', this.cities);
      });
    },
    navigateTo(route) {
      if (this.$route.path !== route) {
        this.$router.push(route).catch((error) => {
          if (error.name !== 'NavigationDuplicated') {
            throw error;
          }
        });
      }
    },
    onCityChange() {
      console.log('选择的城市是:', this.selectedCity);
      this.setSelectedCity(this.selectedCity);
      localStorage.setItem('selectedCity', this.selectedCity);
    },
    loginSuccess() {
      // 用户登录成功后调用此方法
    },
    logout() {
      localStorage.removeItem('userInfo');
      localStorage.removeItem('isLoggedIn');
      console.log('退出登录');
      this.setLoginStatus(false);
      console.log('清除Vuex状态');
      this.$router.push('/login').catch((error) => {
        if (error.name !== 'NavigationDuplicated') {
          throw error;
        }
      });
    }
  }
};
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

.content {
  flex: 1;
}

/* 全局样式重置 */
* {
  padding: 0;
  margin: 0;
}

.navbar {
  background-color: #333;
  background-image: linear-gradient(to right, #2a2a2a, #333);
  color: white;
  height: 60px;
  width: 100%;
  display: flex;
  align-items: center;
}

.navbar-container {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

.navbar-brand {
  display: flex;
  align-items: center;
}

.logo {
  width: 40px;
  height: 40px;
  margin-right: 10px;
}

.site-info {
  display: flex;
  flex-direction: column;
}

.site-name {
  color: #8bc34a;
  font-size: 18px;
  font-weight: bold;
}

.site-url {
  color: #8bc34a;
  font-size: 12px;
}

.navbar-menu {
  display: flex;
  align-items: center;
  height: 100%;
}

.nav-item {
  padding: 0 15px;
  height: 60px;
  display: flex;
  align-items: center;
  cursor: pointer;
  font-size: 16px;
  position: relative;
}

.nav-item:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.dropdown {
  display: flex;
  align-items: center;
}

.dropdown-arrow {
  font-size: 10px;
  margin-left: 5px;
}

.navbar-controls {
  display: flex;
  align-items: center;
}

.user-icon, .search-icon {
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}

.language-selector {
  display: flex;
  align-items: center;
  margin: 0 10px;
  cursor: pointer;
}

.return-button {
  background-color: #4a4a4a;
  padding: 5px 10px;
  border-radius: 3px;
  font-size: 14px;
  cursor: pointer;
  margin-left: 10px;
}

/* 图标占位符 */
.icon-user:before {
  content: "👤";
}

.icon-search:before {
  content: "🔍";
}

.footer {
  background-color: #333;
  color: white;
  text-align: center;
  padding: 20px 0;
  width: 100%;
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-around;
  flex-wrap: wrap;
}

.footer-section {
  margin: 10px;
}

.social-link {
  color: #8bc34a;
  text-decoration: none;
  margin: 0 5px;
}

.social-link:hover {
  text-decoration: underline;
}

@media (max-width: 768px) {
  .navbar-menu {
    display: none;
  }
  
  .site-url {
    display: none;
  }
}
</style>