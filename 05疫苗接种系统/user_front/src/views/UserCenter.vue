<template>
  <div class="user-center">
    <h1 class="page-title">个人中心</h1>
    
    <div class="user-container">
      <a-row :gutter="24">

        <!-- 右侧信息编辑区 -->
        <a-col :span="16">
          <a-card>
            <a-tabs default-active-key="1">
              <!-- 基本信息 -->
              <a-tab-pane key="1" tab="基本信息">
                <a-form :form="form" @submit="handleSubmit">
                  <a-form-item label="姓名">
                    <a-input
                      v-decorator="[
                        'name',
                        {
                          rules: [{ required: true, message: '请输入姓名' }],
                          initialValue: userInfo.name
                        }
                      ]"
                    />
                  </a-form-item>

                  <a-form-item label="身份证号">
                    <a-input
                      v-decorator="[
                        'idCard',
                        {
                          rules: [{ required: true, message: '请输入身份证号' }],
                          initialValue: userInfo.idCard
                        }
                      ]"
                      disabled
                    />
                  </a-form-item>

                  <a-form-item label="手机号码">
                    <a-input
                      v-decorator="[
                        'phone',
                        {
                          rules: [{ required: true, message: '请输入手机号码' }],
                          initialValue: userInfo.phone
                        }
                      ]"
                    />
                  </a-form-item>

                  <a-form-item label="电子邮箱">
                    <a-input
                      v-decorator="[
                        'email',
                        {
                          rules: [
                            { type: 'email', message: '请输入有效的邮箱地址' }
                          ],
                          initialValue: userInfo.email
                        }
                      ]"
                    />
                  </a-form-item>

                  <!-- <a-form-item label="地址">
                    <a-textarea
                      v-decorator="[
                        'address',
                        {
                          initialValue: userInfo.address
                        }
                      ]"
                      :rows="3"
                    />
                  </a-form-item> -->

                  <a-form-item :wrapper-col="{ span: 24 }" style="text-align: center">
                    <a-button type="primary" html-type="submit">
                      保存修改
                    </a-button>
                  </a-form-item>
                </a-form>
              </a-tab-pane>

              <!-- 账号安全 -->
              <!-- <a-tab-pane key="2" tab="账号安全">
                <div class="security-items">
                  <div class="security-item">
                    <div class="security-info">
                      <h3>登录密码</h3>
                      <p>建议您定期更换密码，设置安全性高的密码可以使账号更安全</p>
                    </div>
                    <a-button type="link" @click="showChangePassword">
                      修改密码
                    </a-button>
                  </div>

                  <div class="security-item">
                    <div class="security-info">
                      <h3>手机绑定</h3>
                      <p>已绑定：{{ userInfo.phone }}</p>
                    </div>
                    <a-button type="link" @click="showChangePhone">
                      更换手机号
                    </a-button>
                  </div>
                </div>
              </a-tab-pane> -->

              <!-- 预约记录 -->
              <a-tab-pane key="4" tab="预约记录">
                <div class="appointment-records">
                  <a-list itemLayout="horizontal">
                    <a-list-item v-for="appointment in appointments" :key="appointment.id">
                      <a-list-item-meta
                        :title="appointment.title"
                        :description="`预约时间: ${appointment.timeOfAppointment}, 预约疫苗: ${vaccines.find(vaccine => vaccine.vaccineId === appointment.scheduleAVaccineAppointment)?.vaccineName}, 预约站点: ${vaccineStation.find(station => station.siteId === appointment.reservationSite)?.siteName}`"
                      />
                    </a-list-item>
                  </a-list>
                </div>
              </a-tab-pane>

              <!-- 接种记录 -->
              <a-tab-pane key="5" tab="接种记录">
                <div class="vaccination-records">
                  <div class="vaccination-history">
                      <a-timeline>
                        <a-timeline-item v-for="record in vaccinationRecords" 
                                        :key="record.id"
                                        :color="getStatusColor(record.status)">
                          <div class="history-item">
                            <div class="history-header">
                              <h3>{{ record.vaccineName }}</h3>
                              <!-- <a-tag :color="getStatusColor(record.status)">{{ record.status }}</a-tag> -->
                            </div>
                            <div class="history-content">
                              <p><a-icon type="user" /> 接种人：{{ record.fullName }}</p>
                              <p><a-icon type="user" /> 手机号：{{ record.cellphoneNumber }}</p>
                              <p><a-icon type="calendar" /> 接种时间：{{ record.vaccinationTime }}</p>
                              <p><a-icon type="environment" /> 接种地点：{{ vaccineStation.find(station => station.siteId === record.site)?.siteName }}</p>
                              <p><a-icon type="medicine-box" /> 疫苗批次：{{ vaccines.find(vaccine => vaccine.vaccineId === record.scheduleAVaccineAppointment)?.vaccineName }}</p>
                              <p><a-icon type="user" /> 接种单号：{{ record.vaccinationNumber }}</p>
                            </div>
                          </div>
                        </a-timeline-item>
                      </a-timeline>

                      <div v-if="vaccinationRecords.length === 0" class="empty-state">
                        <a-empty description="暂无接种记录" />
                      </div>
                    </div>
                </div>
              </a-tab-pane>
            </a-tabs>
          </a-card>
        </a-col>
      </a-row>
    </div>
  </div>
</template>

<script>
import axios from 'axios'
import { message } from 'ant-design-vue';
export default {
  name: 'UserCenter',
  data() {
    return {
      vaccines: [],
      vaccineStation: [],
      vaccinationRecords: [],
      form: this.$form.createForm(this),
      userInfo: {
        name: '张三',
        idCard: '310000199001011234',
        phone: '13800138000',
        email: 'zhangsan@example.com',
        address: '上海市浦东新区张江高科技园区'
      },
      notifications: {
        appointment: true,
        system: true,
        marketing: false
      },
      passwordModal: {
        visible: false,
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      appointments: [],
      vaccinations: [
        { id: 1, vaccine: '疫苗A', date: '2023-09-01' },
        { id: 2, vaccine: '疫苗B', date: '2023-09-15' }
      ]
    }
  },
  created() {
    this.getAppointments()
    this.getVaccines()
    this.getVaccineStation()
    this.getVaccinationRegistration()
    this.getUserInfo()
  },
  methods: {
    getUserInfo() {
      this.userInfo = JSON.parse(this.$store.state.user);
      console.log(this.userInfo)
    },
    getAppointments() {
      console.log('获取预约记录')
      axios.get('http://localhost:9999/vaccineappointment').then(response => {
        this.appointments = response.data
      })
    },
    getVaccines() {
      axios.get('http://localhost:9999/vaccines').then(response => {
        this.vaccines = response.data
      })
    },
    getVaccineStation() {
      axios.get('http://localhost:9999/vaccinestation').then(response => {
        this.vaccineStation = response.data
      })
    },
    getVaccinationRegistration() {
      axios.get('http://localhost:9999/vaccinationregistration').then(response => {
        this.vaccinationRecords = response.data
      })
    },
    getStatusColor(status) {
      const colors = {
        '已完成': 'green',
        '已预约': 'blue',
        '已取消': 'red'
      }
      return colors[status] || 'default'
    },
    viewDetail(id) {
      // TODO: 查看详情逻辑
      console.log('查看详情:', id)
    },
    downloadCertificate(id) {
      // TODO: 下载证明逻辑
      console.log('下载证明:', id)
      this.$message.success('证明下载中...')
    },
    handleSubmit(e) {
      e.preventDefault();
      this.form.validateFields((err, values) => {
        if (!err) {
          console.log(values)
          values.id = this.userInfo.id;
          axios.put('http://localhost:9999/users', values)
            .then(() => {
              message.success('个人信息更新成功');
              this.$store.commit('setUser', JSON.stringify(values));
              localStorage.setItem('vaccinationUserInfo', JSON.stringify(values));
            })
            .catch(() => {
              message.error('更新失败，请重试');
            });
        }
      });
    },
    handleAvatarChange(info) {
      if (info.file.status === 'done') {
        this.$message.success('头像上传成功')
      } else if (info.file.status === 'error') {
        this.$message.error('头像上传失败')
      }
    },
    showChangePassword() {
      this.passwordModal.visible = true
    },
    showChangePhone() {
      // TODO: 实现更换手机号逻辑
      this.$message.info('更换手机号功能开发中')
    },
    handlePasswordChange() {
      if (this.passwordModal.newPassword !== this.passwordModal.confirmPassword) {
        this.$message.error('两次输入的密码不一致')
        return
      }
      // TODO: 实现密码修改逻辑
      this.$message.success('密码修改成功')
      this.passwordModal.visible = false
    }
  }
}
</script>

<style scoped>
.vaccination-history {
  padding: 24px;
  max-width: 800px;
  margin: 0 auto;
}

.page-title {
  text-align: center;
  margin-bottom: 40px;
  color: #2c3e50;
}

.history-container {
  background: #fff;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.history-item {
  margin-bottom: 16px;
}

.history-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.history-header h3 {
  margin: 0;
  color: #2c3e50;
}

.history-content {
  margin-bottom: 12px;
}

.history-content p {
  margin: 8px 0;
  color: #666;
}

.history-content .anticon {
  margin-right: 8px;
}

.history-footer {
  display: flex;
  justify-content: flex-end;
  gap: 16px;
}

.empty-state {
  padding: 40px 0;
  text-align: center;
}
.user-center {
  padding: 24px;
}

.page-title {
  text-align: center;
  margin-bottom: 40px;
  color: #2c3e50;
}

.user-container {
  max-width: 1200px;
  margin: 0 auto;
}

.user-card {
  text-align: center;
}

.user-avatar {
  margin-bottom: 20px;
}

.upload-avatar {
  margin-top: 12px;
}

.user-info h2 {
  margin: 12px 0;
  color: #2c3e50;
}

.user-info p {
  color: #666;
}

.security-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 0;
  border-bottom: 1px solid #f0f0f0;
}

.security-info h3 {
  margin: 0 0 8px 0;
  color: #2c3e50;
}

.security-info p {
  margin: 0;
  color: #666;
}

.notification-settings {
  padding: 16px 0;
}

:deep(.ant-form-item-label) {
  text-align: left;
}
</style> 