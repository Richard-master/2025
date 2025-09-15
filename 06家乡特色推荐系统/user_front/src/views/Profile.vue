<template>
  <div class="profile-container">
    <div class="sidebar">
      <ul>
        <li @click="selectOption('profile')">个人信息</li>
        <li @click="selectOption('favorites')">个人收藏</li>
      </ul>
    </div>
    <div class="profile">
      <h1 v-if="selectedOption === 'profile'">个人信息</h1>
      <h1 v-if="selectedOption === 'favorites'">个人收藏</h1>
      <form v-if="selectedOption === 'profile'" @submit.prevent="updateProfile">
        <div class="form-group">
          <label for="username">账号:</label>
          <input type="text" id="username" v-model="userInfo.username" required />
        </div>
        <div class="form-group">
          <label for="password">密码:</label>
          <input type="password" id="password" v-model="userInfo.password" required />
        </div>
        <div class="form-group">
          <label for="gender">性别:</label>
          <select id="gender" v-model="userInfo.gender">
            <option value="male">男</option>
            <option value="female">女</option>
            <option value="other">其他</option>
          </select>
        </div>
        <div class="form-group">
          <label for="age">年龄:</label>
          <input type="number" id="age" v-model="userInfo.age" required />
        </div>
        <div class="form-group">
          <label for="phone">手机号:</label>
          <input type="tel" id="phone" v-model="userInfo.phone" required />
        </div>
        <button type="submit">更新信息</button>
      </form>
      <div v-if="selectedOption === 'favorites'" style="display: flex; flex-wrap: wrap;">
        <div v-for="favorite in favorites" :key="favorite.id" class="favorite-item">
          <img :src="favorite.characteristicList.featuredCover" alt="收藏图片" class="favorite-image" />
          <p class="favorite-name">{{ favorite.characteristicList.featuredTitle }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';
import { mapMutations } from 'vuex';

export default {
  name: 'Profile',
  data() {
    return {
      userInfo: {},
      selectedOption: 'profile', // 默认选择个人信息
      favorites: [] // 添加收藏信息数组
    };
  },
  created() {
    this.userInfo = JSON.parse(localStorage.getItem('characterUserInfo') || '{}');
    this.setUserInfo(this.userInfo);
    console.log(this.userInfo)

    // 获取收藏信息
    axios.get('http://localhost:9999/collect',{params:{user:this.userInfo.id}})
      .then(response => {
        this.favorites = response.data;
      })
      .catch(error => {
        console.error('获取收藏信息失败:', error);
      });
  },
  methods: {
    ...mapMutations(['setUserInfo']),
    updateProfile() {
      console.log('更新个人信息:', this.userInfo);
      // 使用 axios 发送 POST 请求到用户更新接口
      axios.put('http://localhost:9999/user', this.userInfo)
        .then(response => {
          console.log('更新成功:', response.data);
          alert('更新成功！');
          // 可以在这里处理更新成功后的逻辑，比如显示提示信息
        })
        .catch(error => {
          console.error('更新失败:', error);
          // 可以在这里处理更新失败的逻辑，比如显示错误信息
        });
      // 在这里添加更新个人信息的逻辑
      this.$store.dispatch('updateProfile', this.userInfo);
    },
    selectOption(option) {
      this.selectedOption = option;
    }
  }
};
</script>

<style scoped>
.profile-container {
  display: flex;
}

.sidebar {
  width: 200px;
  background-color: #f0f0f0;
  padding: 20px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.sidebar ul {
  list-style-type: none;
  padding: 0;
}

.sidebar li {
  padding: 10px;
  cursor: pointer;
  border-bottom: 1px solid #ddd;
}

.sidebar li:hover {
  background-color: #ddd;
}

.profile {
  flex-grow: 1;
  max-width: 600px;
  margin: 20px;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

.form-group {
  margin-bottom: 15px;
}

label {
  display: block;
  margin-bottom: 5px;
  font-weight: bold;
}

input, select {
  width: 100%;
  padding: 8px;
  box-sizing: border-box;
}

button {
  background-color: #4CAF50;
  color: white;
  padding: 10px 15px;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

button:hover {
  background-color: #45a049;
}

.favorite-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-right: 20px;
  transition: transform 0.3s ease;
}

.favorite-item:hover {
  transform: scale(1.05);
}

.favorite-image {
  width: 100px;
  height: 100px;
  margin-bottom: 10px;
}

.favorite-name {
  font-size: 18px;
}
</style>