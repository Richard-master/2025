<template>
  <div class="vaccination-history">
    <h1 class="page-title">接种历史</h1>
    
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
  </div>
</template>

<script>
import axios from 'axios'
export default {
  name: 'VaccinationHistory',
  data() {
    return {
      vaccinationRecords: [
        {
          id: 1,
          vaccineName: '新冠疫苗（第一针）',
          status: '已完成',
          date: '2025-03-01',
          site: '市第一人民医院',
          batchNumber: 'COVID-2024001',
          doctor: '张医生'
        },
        {
          id: 2,
          vaccineName: '新冠疫苗（第二针）',
          status: '已预约',
          date: '2025-03-15',
          site: '市第一人民医院',
          batchNumber: '待定',
          doctor: '待定'
        },
        {
          id: 3,
          vaccineName: '流感疫苗',
          status: '已完成',
          date: '2025-02-15',
          site: '社区卫生服务中心',
          batchNumber: 'FLU-2024015',
          doctor: '李医生'
        }
      ],
      vaccines: [],
      vaccineStation: [],
    }
  },
  created() {
    this.getVaccinationRegistration()
    this.getVaccines()
    this.getVaccineStation()
  },
  methods: {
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
</style> 