<template>
  <div class="profile-container">
    <h2>个人中心</h2>
    <a-form :model="form" label-col="{ span: 6 }" wrapper-col="{ span: 18 }" class="profile-form">
      <a-form-item label="用户名">
        <a-input v-model:value="user.username" :disabled="!isEditing" />
      </a-form-item>
      <a-form-item label="密码">
        <a-input
          v-model:value="user.password"
          :type="showPassword ? 'text' : 'password'"
          :disabled="!isEditing"
        >
          <template #suffix>
            <EyeInvisibleOutlined v-if="showPassword" style="cursor:pointer;" @click="showPassword = false" />
            <EyeOutlined v-else style="cursor:pointer;" @click="showPassword = true" />
          </template>
        </a-input>
      </a-form-item>
      <a-form-item label="性别">
        <a-select v-model:value="user.sex" :disabled="!isEditing">
          <a-select-option value="男">男</a-select-option>
          <a-select-option value="女">女</a-select-option>
          <a-select-option value="其他">其他</a-select-option>
        </a-select>
      </a-form-item>
      <a-form-item label="年龄">
        <a-input-number v-model:value="user.age" :min="0" :max="120" :disabled="!isEditing" style="width: 100%;" />
      </a-form-item>
      <a-form-item label="邮箱">
        <a-input v-model:value="user.email" :disabled="!isEditing" />
      </a-form-item>
      <a-form-item label="手机号">
        <a-input v-model:value="user.phone" :disabled="!isEditing" />
      </a-form-item>
      <a-form-item>
        <a-button v-if="!isEditing" type="primary" @click="isEditing = true">编辑</a-button>
        <a-button v-else type="primary" @click="save">保存</a-button>
        <a-button v-if="isEditing" style="margin-left: 8px;" @click="cancel">取消</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script>
import { EyeOutlined, EyeInvisibleOutlined } from '@ant-design/icons-vue'
import axios from 'axios'

export default {
  components: {
    EyeOutlined,
    EyeInvisibleOutlined,
  },
  data() {
    return {
      user: {},
      isEditing: false,
      showPassword: false,
      backup: {
        username: '张三',
        password: '123456',
        sex: '男',
        age: 25,
        email: 'test@example.com',
        phone: '12345678901',
      },
    }
  },
  created() {
    this.user = this.$store.state.user
  },
  methods: {
    save() {
      this.isEditing = false
      this.backup = { ...this.user }
      axios.put('http://localhost:9999/users', this.backup)
      // 这里可以添加保存到后端的逻辑
    },
    cancel() {
      this.user = { ...this.backup }
      this.isEditing = false
    },
  },
}
</script>

<style scoped>
.profile-container {
  max-width: 400px;
  margin: 40px auto;
  background: #fff;
  padding: 32px 24px 24px 24px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.08);
}
.profile-form {
  margin-top: 24px;
}
</style> 