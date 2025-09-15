<template>
  <div class="login">
    <h2>登录</h2>
    <form @submit.prevent="handleLogin">
      <div>
        <label for="username">用户名:</label>
        <input type="text" id="username" v-model="username" required />
      </div>
      <div>
        <label for="password">密码:</label>
        <input type="password" id="password" v-model="password" required />
      </div>
      <button type="submit">登录</button>
    </form>
    <p>还没有账号？<router-link to="/register">注册</router-link></p>
  </div>
</template>

<script>
import axios from 'axios';
import { mapMutations } from 'vuex';

export default {
  data() {
    return {
      username: '',
      password: ''
    };
  },
  methods: {
    ...mapMutations('user', ['setUserInfo']),
    handleLogin() {
      axios.post('http://localhost:9999/user/login', {
        username: this.username,
        password: this.password
      })
      .then(response => {
        if(response.data !== ''){
        console.log('登录成功:', response.data);
        alert('登录成功！');
        // 将用户信息和登录状态存储到localStorage
        localStorage.setItem('isLoggedIn', JSON.stringify(true));
        localStorage.setItem('characterUserInfo', JSON.stringify(response.data));
        // 更新 Vuex 状态
        this.setUserInfo(response.data);
        this.$store.commit('setLoginStatus', true);
        // 登录成功后跳转到首页
        this.$router.push('/');
        }else{
          alert('登录失败！');
        }
      })
      .catch(error => {
        console.error('登录失败:', error);
        // 可以在这里处理登录失败的逻辑，比如显示错误信息
      });
    }
  }
};
</script>

<style scoped>
.login {
  max-width: 300px;
  margin: 50px auto;
  padding: 1em;
  border: 1px solid #ccc;
  border-radius: 5px;
  background-color: #f9f9f9;
  font-family: Arial, sans-serif;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.login h2 {
  text-align: center;
  color: #333;
}

.login form {
  display: flex;
  flex-direction: column;
}

.login div {
  margin-bottom: 1em;
}

.login label {
  margin-bottom: 0.5em;
  color: #555;
}

.login input {
  padding: 0.5em;
  border: 1px solid #ddd;
  border-radius: 4px;
  width: 100%;
  box-sizing: border-box;
}

.login button {
  padding: 0.7em;
  color: #fff;
  background-color: #007BFF;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.login button:hover {
  background-color: #0056b3;
}

.login p {
  text-align: center;
  color: #777;
}
</style>