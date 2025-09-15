<template>
  <div class="home">
    <!-- 轮播图部分 -->
    <div class="banner">
      <a-carousel autoplay effect="fade">
        <div v-for="item in carouselItems" :key="item.id">
          <div class="carousel-item">
            <img :src="item.image" :alt="item.title" class="carousel-image">

          </div>
        </div>
      </a-carousel>
    </div>

    <!-- 快捷服务入口 -->
    <div class="quick-services">
      <h2 class="section-title">快捷服务</h2>
      <div class="service-grid">
        <a-card v-for="service in services" 
                :key="service.id" 
                class="service-item"
                :class="{ 'service-item-disabled': needLogin(service) && !isLoggedIn }"
                hoverable 
                @click="handleServiceClick(service)">
          <div class="service-icon-container">
            <a-icon :type="service.icon" class="service-icon" />
          </div>
          <h3>{{ service.title }}</h3>
          <p>{{ service.description }}</p>
        </a-card>
      </div>
    </div>

    <!-- 疫苗资讯 -->
    <div class="vaccine-info">
      <h2 class="section-title">疫苗资讯</h2>
      <div class="news-container">
        <div v-for="info in vaccineInfo" :key="info.id" class="news-item">
          <div class="news-image">
            <img :src="info.newsCover" alt="News Image" class="thumbnail">
          </div>
          <div class="news-content">
            <h2 class="news-title">{{ info.newsTitle }}</h2>
            <p class="news-summary">{{ info.informationContent }}</p>
            <div class="news-meta">
              <span class="news-date">{{ info.createTime }}</span>
              <span v-for="tag in info.tags" :key="tag" class="news-tag">{{ informationTags }}</span>
              <div class="share-icons">
                <span class="icon wechat"><i class="icon-wechat"></i></span>
                <span class="icon weibo"><i class="icon-weibo"></i></span>
                <span class="icon star"><i class="icon-star"></i></span>
                <span class="icon message"><i class="icon-message"></i></span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import axios from 'axios';

export default {
  name: 'Home',
  data() {
    return {
      carouselItems: [
        {
          id: 1,
          image: require('@/assets/banner1.jpg'),
          title: '疫苗接种，守护健康',
          description: '科学预防，从接种开始'
        },
        {
          id: 2,
          image: require('@/assets/banner2.jpg'),
          title: '便捷预约',
          description: '在线预约，轻松接种'
        },
        {
          id: 3,
          image: require('@/assets/banner3.jpg'),
          title: '专业服务',
          description: '专业医护团队，保障您的健康'
        }
      ],
      services: [
        {
          id: 1,
          icon: 'user',
          title: '疫苗站点',
          description: '管理个人信息和设置',
          route: '/sites'
        },
        {
          id: 2,
          icon: 'calendar',
          title: '疫苗预约',
          description: '在线预约疫苗接种服务',
          route: '/vaccine-appointment'
        },
        {
          id: 2,
          icon: 'profile',
          title: '接种记录',
          description: '查询个人接种历史记录',
          route: '/vaccination-history'
        },
        // {
        //   id: 4,
        //   icon: 'read',
        //   title: '疫苗知识',
        //   description: '了解疫苗相关知识',
        //   route: '/vaccine-knowledge'
        // }
        // {
        //   id: 4,
        //   icon: 'read',
        //   title: '疫苗知识',
        //   description: '了解疫苗相关知识',
        //   route: '/vaccine-knowledge'
        // }
      ],
      vaccineInfo: [
        {
          id: 1,
          title: '新冠疫苗接种指南',
          content: '最新新冠疫苗接种流程和注意事项说明'
        },
        {
          id: 2,
          title: '儿童疫苗接种时间表',
          content: '儿童计划免疫程序及接种时间安排'
        },
        {
          id: 3,
          title: '疫苗接种常见问题',
          content: '解答疫苗接种过程中的常见问题'
        }
      ]
    }
  },
  computed: {
    isLoggedIn() {
      return localStorage.getItem('isLoggedIn');
    }
  },
  created() {
    this.isLoggedIn = localStorage.getItem('isLoggedIn');
    console.log(this.isLoggedIn)
  },
  methods: {
    navigateTo(route) {
      this.$router.push(route)
    },
    handleServiceClick(service) {
      // 每次点击都重新判断登录状态
      this.isLoggedIn = localStorage.getItem('isLoggedIn');
      if (this.needLogin(service) && !this.isLoggedIn) {
        this.$message.warning('请先登录');
        return;
      }
      this.navigateTo(service.route);
    },
    needLogin(service) {
      // 这里假设疫苗预约和接种记录的 route 需要登录
      return service.route === '/vaccine-appointment' || service.route === '/vaccination-history';
    },
    readMore(id) {
      this.$router.push(`/news/${id}`)
    },
    getVaccineInfo() {
      axios.get('http://localhost:9999/vaccineinformation',{params:{informationId :this.$route.query.newsId}}).then(response => {
        this.vaccineInfo = response.data
      })
    }
  },
  mounted() {
    this.isLoggedIn = !!localStorage.getItem('token');
    this.getVaccineInfo();
  }
}
</script>

<style scoped>
.home {
  padding-top: 70px;
  background: linear-gradient(to bottom, #f0f9ff, #ffffff);
}

.banner {
  margin-bottom: 40px;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.carousel-item {
  height: 400px;
  position: relative;
}

.carousel-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.carousel-content {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  color: #ffffff;
  text-align: center;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.5);
  background: rgba(0, 0, 0, 0.3);
  padding: 20px;
  border-radius: 10px;
}

.section-title {
  text-align: center;
  margin: 40px 0;
  color: #2c3e50;
  font-size: 28px;
  font-weight: bold;
  text-transform: uppercase;
  letter-spacing: 1.5px;
}

.service-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 30px;
  padding: 0 40px;
  margin-bottom: 40px;
}

.service-item {
  text-align: center;
  cursor: pointer;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  border-radius: 8px;
  transition: box-shadow 0.3s ease, transform 0.3s ease;
  background: #ffffff;
}

.service-item:hover {
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
  transform: translateY(-5px);
}

.service-icon-container {
  background-color: #e6f7ff;
  border-radius: 50%;
  width: 80px;
  height: 80px;
  margin: 20px auto;
  display: flex;
  justify-content: center;
  align-items: center;
}

.service-icon {
  font-size: 40px;
  color: #1890ff;
}

.service-item h3 {
  margin: 10px 0;
  color: #2c3e50;
  font-weight: bold;
}

.info-list {
  list-style: none;
  padding: 0;
  margin: 0 40px 40px;
}

.info-list-item {
  display: flex;
  flex-direction: column;
  padding: 15px;
  margin-bottom: 10px;
  background: #ffffff;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  border-radius: 5px;
  transition: box-shadow 0.2s ease, transform 0.2s ease;
}

.info-list-item:hover {
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.15);
  transform: translateY(-3px);
}

.info-list-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.info-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  margin-right: 10px;
}

.info-list-item h3 {
  color: #2c3e50;
  font-size: 16px;
  font-weight: bold;
  margin: 0;
}

.info-list-item p {
  color: #666;
  font-size: 14px;
  margin: 5px 0 10px;
}

.info-link {
  align-self: flex-end;
  font-size: 14px;
  color: #1890ff;
}

/* 适配 Ant Design 轮播图样式 */
::v-deep .ant-carousel .slick-slide {
  text-align: center;
  height: 400px;
  line-height: 400px;
  background: #364d79;
  overflow: hidden;
}

.news-container {
  max-width: 1200px;
  margin: 0 auto;
  font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
}

.news-item {
  display: flex;
  padding: 20px 0;
  border-bottom: 1px solid #eee;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.news-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
}

.news-image {
  flex: 0 0 300px;
  margin-right: 20px;
}

.thumbnail {
  width: 100%;
  height: 180px;
  object-fit: cover;
  border-radius: 4px;
}

.news-content {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.news-title {
  font-size: 20px;
  font-weight: bold;
  margin: 0 0 10px 0;
  color: #333;
}

.news-summary {
  font-size: 14px;
  line-height: 1.6;
  color: #666;
  margin: 0 0 auto 0;
}

.news-meta {
  display: flex;
  align-items: center;
  margin-top: 15px;
  font-size: 13px;
  color: #999;
}

.news-date {
  margin-right: 15px;
}

.news-tag {
  margin-right: 10px;
  color: #999;
}

.share-icons {
  margin-left: auto;
  display: flex;
}

.icon {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-left: 5px;
  cursor: pointer;
}

.wechat {
  background-color: #f0f0f0;
  color: #7bc549;
}

.weibo {
  background-color: #f0f0f0;
  color: #e73955;
}

.star {
  background-color: #f0f0f0;
  color: #f8c31c;
}

.message {
  background-color: #f0f0f0;
  color: #29a7e1;
}

/* Font icons placeholders */
.icon-wechat:before {
  content: "微";
}

.icon-weibo:before {
  content: "博";
}

.icon-star:before {
  content: "★";
}

.icon-message:before {
  content: "信";
}

@media (max-width: 768px) {
  .news-item {
    flex-direction: column;
  }
  
  .news-image {
    flex: none;
    margin-right: 0;
    margin-bottom: 15px;
  }
  
  .thumbnail {
    height: auto;
  }
}

.service-item-disabled {
  pointer-events: none;
  opacity: 0.5;
  filter: grayscale(0.5);
}
</style> 