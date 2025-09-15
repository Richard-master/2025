<template>
  <div class="register-container">
    <a-card class="register-card" title="用户注册">
      <a-form :form="registerForm" @submit="handleRegisterSubmit">
        <a-form-item label="用户名">
          <a-input
            v-decorator="[
              'username',
              {
                rules: [
                  { required: true, message: '请输入用户名' },
                  { min: 4, message: '用户名至少4个字符' }
                ]
              }
            ]"
            placeholder="请输入用户名"
          />
        </a-form-item>
        
        <a-form-item label="密码">
          <a-input-password
            v-decorator="[
              'password',
              {
                rules: [
                  { required: true, message: '请输入密码' },
                  { min: 6, message: '密码至少6个字符' }
                ]
              }
            ]"
            placeholder="请输入密码"
          />
        </a-form-item>

        <a-form-item label="确认密码">
          <a-input-password
            v-decorator="[
              'confirmPassword',
              {
                rules: [
                  { required: true, message: '请确认密码' },
                  { validator: validateConfirmPassword }
                ]
              }
            ]"
            placeholder="请再次输入密码"
          />
        </a-form-item>

        <a-form-item label="姓名">
          <a-input
            v-decorator="[
              'realName',
              { rules: [{ required: true, message: '请输入真实姓名' }] }
            ]"
            placeholder="请输入真实姓名"
          />
        </a-form-item>

        <a-form-item label="身份证号">
          <a-input
            v-decorator="[
              'idCard',
              {
                rules: [
                  { required: true, message: '请输入身份证号' },
                  { pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/, message: '请输入正确的身份证号' }
                ]
              }
            ]"
            placeholder="请输入身份证号"
          />
        </a-form-item>

        <a-form-item label="手机号">
          <a-input
            v-decorator="[
              'phone',
              {
                rules: [
                  { required: true, message: '请输入手机号' },
                  { pattern: /^1[3456789]\d{9}$/, message: '请输入正确的手机号' }
                ]
              }
            ]"
            placeholder="请输入手机号"
          />
        </a-form-item>

        <a-form-item>
          <a-button type="primary" html-type="submit" block>注册</a-button>
        </a-form-item>

        <a-form-item>
          <a @click="$router.push('/login')">已有账号？返回登录</a>
        </a-form-item>
      </a-form>
    </a-card>
  </div>
</template>

<script>
import { Form, message } from 'ant-design-vue'
import axios from 'axios'

export default {
  name: 'Register',
  components: {
    'a-form': Form,
    'a-form-item': Form.Item
  },
  beforeCreate() {
    this.registerForm = this.$form.createForm(this)
  },
  methods: {
    validateConfirmPassword(rule, value, callback) {
      const form = this.registerForm
      if (value && value !== form.getFieldValue('password')) {
        callback('两次输入的密码不一致')
      } else {
        callback()
      }
    },
    handleRegisterSubmit(e) {
      e.preventDefault()
      this.registerForm.validateFields((err, values) => {
        if (!err) {
          axios.post('http://localhost:9999/auth/register', values)
            .then(response => {
              console.log('注册成功:', response.data)
              message.success('注册成功！')
              this.$router.push('/login')
              // 可以在这里添加注册成功后的逻辑，比如跳转到登录页面
            })
            .catch(error => {
              console.error('注册失败:', error)
              message.error('注册失败，请重试！')
              // 可以在这里处理错误，比如显示错误信息
            })
        }
      })
    }
  }
}
</script>

<style scoped>
.register-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: #f0f2f5;
  padding: 24px;
}
.register-card {
  width: 400px;
}
</style> 