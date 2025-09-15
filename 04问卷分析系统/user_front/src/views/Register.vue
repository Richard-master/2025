<template>
  <div class="register-container">
    <h1>注册</h1>
    <a-form @submit.prevent="handleRegister" class="register-form">
      <a-form-item>
        <a-input
          v-model="username"
          prefix-icon="user"
          placeholder="用户名"
        />
      </a-form-item>
      <a-form-item>
        <a-input
          v-model="password"
          type="password"
          prefix-icon="lock"
          placeholder="密码"
        />
      </a-form-item>
      <a-form-item>
        <a-input
          v-model="email"
          prefix-icon="mail"
          placeholder="邮箱"
        />
      </a-form-item>
      <a-form-item>
        <a-input
          v-model="age"
          type="number"
          prefix-icon="user"
          placeholder="年龄"
        />
      </a-form-item>
      <a-form-item>
        <a-input
          v-model="phone"
          prefix-icon="phone"
          placeholder="手机号"
        />
      </a-form-item>
      <a-form-item>
        <a-radio-group v-model="sex">
          <a-radio value="男">男</a-radio>
          <a-radio value="女">女</a-radio>
          <a-radio value="其他">其他</a-radio>
        </a-radio-group>
      </a-form-item>
      <a-form-item>
        <a-button type="primary" html-type="submit" class="register-form-button">
          注册
        </a-button>
      </a-form-item>
      <a-form-item>
        <a-button type="link" @click="goToLogin" class="login-link">
          前往登录
        </a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Register',
  data() {
    return {
      username: '',
      email: '',
      password: '',
      age: '',
      phone: '',
      sex: '男'
    };
  },
  methods: {
    async handleRegister() {
      try {
        const res = await axios.post('http://localhost:9999/users/register', {
          username: this.username,
          email: this.email,
          password: this.password,
          age: this.age,
          phone: this.phone,
          sex: this.sex
        });
        // 假设注册成功返回 code 或 status 字段
        if (res.data && (res.data.code === 0 || res.data.status === 'success')) {
          this.$message && this.$message.success ? this.$message.success('注册成功！') : alert('注册成功！');
          // 可选：注册成功后跳转到登录页
          this.$router.push({ name: 'Login' });
        } else {
          this.$message && this.$message.error ? this.$message.error(res.data.message || '注册失败！') : alert(res.data.message || '注册失败！');
        }
      } catch (error) {
        this.$message && this.$message.error ? this.$message.error('注册失败，请检查网络或稍后重试！') : alert('注册失败，请检查网络或稍后重试！');
      }
    },
    goToLogin() {
      // 导航到登录页面
      this.$router.push({ name: 'Login' });
    }
  }
}
</script>

<style scoped>
.register-container {
  max-width: 400px;
  margin: 80px auto;
  padding: 30px;
  background: linear-gradient(135deg, #f5f7fa, #c3cfe2);
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.register-form-button {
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


.login-link {
  display: block;
  text-align: center;
  margin-top: 10px;
  color: #1890ff;
  cursor: pointer;
}
</style> 