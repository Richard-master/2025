<template>
  <div class="login-container">
    <a-card class="login-card" title="疫苗接种系统">
      <a-tabs default-active-key="login">
        <a-tab-pane key="login" tab="登录">
          <a-form :form="loginForm" @submit="handleLoginSubmit">
            <a-form-item>
              <a-input
                v-decorator="[
                  'username',
                  { rules: [{ required: true, message: '请输入用户名' }] }
                ]"
                placeholder="用户名"
              >
                <a-icon slot="prefix" type="user" />
              </a-input>
            </a-form-item>
            <a-form-item>
              <a-input-password
                v-decorator="[
                  'password',
                  { rules: [{ required: true, message: '请输入密码' }] }
                ]"
                placeholder="密码"
              >
                <a-icon slot="prefix" type="lock" />
              </a-input-password>
            </a-form-item>
            <a-form-item>
              <a-button type="primary" html-type="submit" block>登录</a-button>
            </a-form-item>
            <a-form-item>
              <a @click="$router.push('/register')">还没有账号？立即注册</a>
            </a-form-item>
          </a-form>
        </a-tab-pane>
      </a-tabs>
    </a-card>
  </div>
</template>

<script>
import { Form, message } from 'ant-design-vue'
import axios from 'axios'
import { mapActions } from 'vuex'
export default {
  name: 'Login',
  components: {
    'a-form': Form,
    'a-form-item': Form.Item
  },
  beforeCreate() {
    this.loginForm = this.$form.createForm(this)
  },
  methods: {
    ...mapActions(['login']),
    handleLoginSubmit(e) {
      e.preventDefault()
      this.loginForm.validateFields((err, values) => {
        if (!err) {
          axios.post('http://localhost:9999/auth/login', values)
            .then(response => {
              const userInfo = response.data
              this.login(userInfo)
              localStorage.setItem('isLoggedIn', 'true')
              localStorage.setItem('vaccinationUserInfo', JSON.stringify(userInfo))
              message.success('登录成功')
              console.log('登录成功:', userInfo)
              console.log('登录状态:', this.$store.state.isLoggedIn)
              this.$router.push('/')
            })
            .catch(error => {
              message.error('登录失败')
              console.error('登录失败:', error)
            })
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: #f0f2f5;
}
.login-card {
  width: 400px;
}
</style> 