<template>
  <div class="login-container">
    <h1>登录</h1>
    <a-form @submit.prevent="handleSubmit" class="login-form">
      <a-form-item>
        <a-input
          v-model="username"
          prefix-icon="user"
          placeholder="用户名"
          class="input-field"
        />
      </a-form-item>
      <a-form-item>
        <a-input
          v-model="password"
          type="password"
          prefix-icon="lock"
          placeholder="密码"
          class="input-field"
        />
      </a-form-item>
      <a-form-item>
        <a-button type="primary" html-type="submit" class="login-form-button">
          登录
        </a-button>
      </a-form-item>
      <a-form-item>
        <a-button type="link" @click="goToRegister" class="register-link">
          前往注册
        </a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script>
import axios from 'axios';
export default {
  name: 'Login',
  data() {
    return {
      username: '',
      password: ''
    };
  },
  methods: {
    async handleSubmit() {
      try {
        const response = await axios.post('http://localhost:9999/users/login', {
          username: this.username,
          password: this.password
        });
        console.log(response.data);
        if (response.data && response.data.status === "success") {
          this.$message.success('登录成功！');
          // 登录成功后的跳转逻辑
          
          this.$store.commit('setUser', response.data.user);
          this.$store.commit('setIsLogin', true);
          localStorage.setItem('questionnaireuser', JSON.stringify(response.data.user));
          localStorage.setItem('isLogin', JSON.stringify(true));
          this.$router.push('/survey-list');
        } else {
          this.$message.error(response.data.msg || '登录失败');
        }
      } catch (error) {
        this.$message.error('请求出错，请稍后重试');
      }
    },
    goToRegister() {
      // 导航到注册页面
      this.$router.push({ name: 'Register' });
    }
  }
}
</script>

<style scoped>
:root {
  --primary-color: #007BFF;
  --button-hover-color: #0056b3;
}

.login-container {
  max-width: 400px;
  margin: 80px auto;
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.login-form-button {
  width: 100%;
  border: none;

  padding: 10px 0;
  text-align: center;
  text-decoration: none;
  display: inline-block;
  font-size: 16px;
  margin-top: 10px;
  cursor: pointer;
  border-radius: 5px;
  transition: background-color 0.3s ease;
}

.register-link {
  display: block;
  text-align: center;
  margin-top: 10px;
}

.input-field {
  border-color: #ccc;
  color: #333;
}
</style> 