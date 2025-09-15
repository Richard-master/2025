<template>
  <div class="sites-container">
    <a-card class="main-card" title="疫苗接种站点" :bordered="false">
      <div class="search-container">
        <a-input-search
          v-model="searchText"
          placeholder="输入站点名称或地址搜索"
          class="search-input"
          size="large"
          @search="onSearch"
        >
          <a-icon slot="prefix" type="search" />
        </a-input-search>
      </div>
      
      <a-list
        :grid="{ gutter: 24, xs: 1, sm: 1, md: 2, lg: 3, xl: 3 }"
        :data-source="siteList"
        :loading="loading"
      >
        <a-list-item slot="renderItem" slot-scope="item">
          <a-card :hoverable="true" class="site-card">
            <div class="site-header">
              <a-icon type="medicine-box" class="site-icon" />
              <span class="site-name">{{ item.siteName }}</span>
            </div>
            <a-divider class="divider" />
            <a-card-meta>
              <template slot="description">
                <div class="info-item">
                  <a-icon type="environment" theme="filled" />
                  <span>{{ item.siteLocation }}</span>
                </div>
                <div class="info-item">
                  <a-icon type="phone" theme="filled" />
                  <span>{{ item.contactNumber }}</span>
                </div>
                <div class="info-item">
                  <a-icon type="clock-circle" theme="filled" />
                  <span>{{ item.businessHours }}</span>
                </div>
                <div class="info-item vaccines">
                  <a-icon type="medicine-box" theme="filled" />
                  <div class="vaccine-tags">
                    <a-tag>
                      {{ vaccines.find(v => v.siteName == item.siteId)!= null ? vaccines.find(v => v.siteName == item.siteId).vaccineName : '暂无疫苗' }}
                    </a-tag>
                  </div>
                </div>
              </template>
            </a-card-meta>
            <template slot="actions">
              <a-button type="primary" shape="round" size="large" @click="handleReserve(item)">
                <a-icon type="calendar" />预约接种
              </a-button>
              <a-button type="default" shape="round" size="large" @click="openMap(item)">
                <a-icon type="environment" />地图搜索
              </a-button>
            </template>
          </a-card>
        </a-list-item>
      </a-list>
    </a-card>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'VaccineSites',
  data() {
    return {
      loading: false,
      searchText: '',
      siteList: [],
      vaccines: []
    }
  },
  mounted() {
    this.fetchVaccineSites();
    this.fetchVaccine();
  },
  methods: {
    fetchVaccineSites() {
      this.loading = true;
      axios.get('http://localhost:9999/vaccinestation')
        .then(response => {
          this.siteList = response.data;
        })
        .catch(error => {
          console.error('获取站点数据失败:', error);
          this.$message.error('获取站点数据失败');
        })
        .finally(() => {
          this.loading = false;
        });
    },
    fetchVaccine() {
      this.loading = true;
      axios.get('http://localhost:9999/vaccines')
        .then(response => {
          this.vaccines = response.data;
          console.log(this.vaccines);
        })
        .catch(error => {
          console.error('获取疫苗数据失败:', error);
          this.$message.error('获取疫苗数据失败');
        })
        .finally(() => {
          this.loading = false;
        });
    },
    onSearch(value) {
      // TODO: 实现搜索功能
      console.log('搜索关键词:', value)
    },
    handleReserve(site) {
      // TODO: 实现预约功能
      console.log('预约站点:', site)
      this.$router.push(`/vaccine-appointment?site=${site.siteId}`)
      this.$message.info(`即将为您导航到${site.name}的预约页面`)
    },
    openMap(item) {
      const mapUrl = `https://map.baidu.com/?q=${encodeURIComponent(item.siteLocation)}`;
      window.open(mapUrl, '_blank');
    }
  }
}
</script>

<style scoped>
.sites-container {
  padding: 24px;
  background: #f5f7fa;
  min-height: 100vh;
}

.main-card {
  border-radius: 8px;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.03), 
              0 2px 4px rgba(0, 0, 0, 0.03), 
              0 4px 8px rgba(0, 0, 0, 0.03);
}

.search-container {
  margin-bottom: 24px;
  display: flex;
  justify-content: center;
}

.search-input {
  max-width: 500px;
  width: 100%;
}

.site-card {
  border-radius: 8px;
  transition: all 0.3s ease;
}

.site-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.site-header {
  display: flex;
  align-items: center;
  margin-bottom: 16px;
}

.site-icon {
  font-size: 24px;
  color: #1890ff;
  margin-right: 12px;
}

.site-name {
  font-size: 18px;
  font-weight: 600;
  color: #262626;
}

.divider {
  margin: 16px 0;
}

.info-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 12px;
  color: #595959;
}

.info-item .anticon {
  margin-right: 8px;
  margin-top: 4px;
  color: #1890ff;
}

.vaccines {
  align-items: flex-start;
}

.vaccine-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

:deep(.ant-tag) {
  margin: 0;
  padding: 4px 8px;
  border-radius: 4px;
}

:deep(.ant-card-actions) {
  background: #fafafa;
  border-bottom-left-radius: 8px;
  border-bottom-right-radius: 8px;
}

:deep(.ant-btn-primary) {
  height: 40px;
  padding: 0 32px;
  font-size: 16px;
}

@media (max-width: 576px) {
  .sites-container {
    padding: 12px;
  }
  
  .site-card {
    margin-bottom: 16px;
  }
}
</style> 