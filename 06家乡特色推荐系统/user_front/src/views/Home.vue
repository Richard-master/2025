<template>
  <div>
    <div class="agriculture-portal">

      <!-- 主横幅 -->
      <div class="main-banner">
        <el-carousel :interval="5000" arrow="always">
          <el-carousel-item v-for="(banner, index) in banners" :key="index">
            <img :src="banner.imageUrl" alt="Banner Image" class="banner-image">
            <div class="banner-title">{{ banner.title }}</div>
            <div class="banner-description">{{ banner.description }}</div>
          </el-carousel-item>
        </el-carousel>
      </div>

      <!-- 口号横幅 -->
      <div class="slogan-banner">
        <div class="container">
          <div class="slogan">传承 · 创新 · 共赢</div>
        </div>
      </div>

      <!-- 标签部分 -->
      <div class="tabs-section">
        <div class="container">
          <div class="tabs-header">
            <div class="tab" :class="{ active: activeTabIndex === '本地新闻' }" @click="setActiveTab('本地新闻')">本地新闻</div>
            <div class="tab" :class="{ active: activeTabIndex === '文化活动' }" @click="setActiveTab('文化活动')">文化活动</div>
            <div class="tab" :class="{ active: activeTabIndex === '美食推荐' }" @click="setActiveTab('美食推荐')">美食推荐</div>
            <div class="tab" :class="{ active: activeTabIndex === '风景名胜' }" @click="setActiveTab('风景名胜')">风景名胜</div>
            <div class="tab" :class="{ active: activeTabIndex === '近期活动' }" @click="setActiveTab('近期活动')">近期活动</div>
          </div>

          <div class="tabs-content">
            <!-- 新闻列表 -->
            <div class="news-list" v-if="newsItems.length">
              <div class="news-item" style="max-height: 85px;" v-for="(news, index) in newsItems" :key="index" @click="goToNewsDetail(news.informationId)">
                <div class="news-date">
                  <div class="date-day">{{ news.dateDay }}</div>
                  <div class="date-month">{{ news.dateMonth }}</div>
                </div>
                <div class="news-content">
                  <h4 class="news-title">{{ news.newsTitle }}</h4>
                  <p class="news-desc" v-html="news.newsContent"></p>
                </div>
              </div>
            </div>
            <el-empty v-else description="暂无新闻内容" />
          </div>
        </div>
      </div>

    </div>

    <!-- 口号横幅 -->
    <div class="slogan-banner">
      <div class="container">
        <div class="slogan">传承 · 创新 · 共赢</div>
      </div>
    </div>

    <div class="panda-video-container">
      <!-- 头部 -->
      <div class="header">
        <div class="logo-container">
          <h1 class="site-title">
            <span class="title-black">家乡</span>
            <span class="title-green">特色</span>
          </h1>
        </div>
        <div class="more-link">
          <span>更多</span>
          <span class="arrow">›</span>
        </div>
      </div>

      <!-- 特色网格 -->
      <div class="video-grid" v-if="videoItems.length">
        <div class="video-card" v-for="(video, index) in videoItems" :key="index">
          <div class="video-image-container">
            <img :src="video.featuredCover" :alt="video.featuredTitle" class="video-image">
          </div>
          <h3 class="video-title">{{ video.featuredTitle }}</h3>
          <div class="video-tag">{{ featuredclassificationItems.find(item => item.classificationId === video.featuredClassification).classificationName }}</div>
        </div>
      </div>
      <el-empty v-else description="暂无特色内容" />
    </div>
  </div>
</template>

<script>
import { Carousel, CarouselItem } from 'element-ui';
import axios from 'axios';
import { mapState } from 'vuex';
export default {
  name: 'AgricultureIndustryPortal',
  components: {
    ElCarousel: Carousel,
    ElCarouselItem: CarouselItem
  },
  data() {
    return {
      banners: [
        {
          imageUrl: 'https://img2.baidu.com/it/u=2030287117,2513133778&fm=253&fmt=auto&app=138&f=JPEG?w=894&h=500',
          title: '家乡特色品牌计划',
          description: '推广家乡特色文化 创建家乡示范基地'
        },
        {
          imageUrl: 'https://pic.rmb.bdstatic.com/bjh/cms/240603/cb43756e16ee390ccb7a538192e553fd_1717382963.7304_7.png@h_1280',
          title: '第二个轮播图',
          description: '这是第二个轮播图的描述'
        },
        // 可以添加更多的轮播图
      ],
      activeTabIndex: '本地新闻',
      newsItems: [],
      newsParams: {
        newsStyle: '本地新闻',
        hometownId: localStorage.getItem('selectedCity')
      },
      videoItems: [],
      featuredclassificationItems: []
    }
  },
  computed: {
    ...mapState({
      selectedCity: state => state.selectedCity
    })
  },
  watch: {
    selectedCity(newVal) {
      this.newsParams.hometownId = newVal;
      this.fetchNewsData();
      this.fetchVideoData();
      this.fetchFeaturedclassificationData();
    }
  },
  methods: {
    setActiveTab(index) {
      this.activeTabIndex = index;
      this.newsParams.newsStyle = index;
      this.fetchNewsData();
    },
    goToNewsDetail(newsId) {
      this.$router.push(`/news-info?newsId=${newsId}`);
    },
    fetchNewsData() {
      axios.get('http://localhost:9999/newsinfo',{params:this.newsParams})
        .then(response => {
          this.newsItems = response.data;
          console.log(this.newsItems);
        })
        .catch(error => {
          console.error('获取新闻数据失败:', error);
        });
    },
    fetchVideoData() {
      axios.get('http://localhost:9999/characteristic',{params:{hometownId:localStorage.getItem('selectedCity')}})
        .then(response => {
          this.videoItems = response.data;
        })
        .catch(error => {
          console.error('获取视频数据失败:', error);
        });
    },
    fetchFeaturedclassificationData() {
      axios.get('http://localhost:9999/featuredclassification')
        .then(response => {
          this.featuredclassificationItems = response.data;
        })
        .catch(error => {
          console.error('获取视频数据失败:', error);
        });
    }
  },
  mounted() {
    this.fetchNewsData();
    this.fetchVideoData();
    this.fetchFeaturedclassificationData();
  }
}
</script>

<style scoped>
.agriculture-portal {
  font-family: "Microsoft YaHei", "Hiragino Sans GB", sans-serif;
  color: #333;
  line-height: 1.5;
}

.container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 15px;
}

/* Top Navigation */
.top-nav {
  background-color: #16a951;
  color: white;
  padding: 10px 0;
}

.nav-links {
  display: flex;
  justify-content: center;
}

.nav-link {
  color: white;
  text-decoration: none;
  padding: 0 15px;
  font-size: 14px;
  transition: color 0.3s ease;
}

.nav-link:hover {
  color: #ff6600;
}

/* Main Banner */
.main-banner {
  background-color: #f5f5f5;
  background-size: cover;
  background-position: center;
  padding: 20px 0;
  position: relative;
}

.banner-container {
  display: flex;
  align-items: center;
  position: relative;
  height: 400px; /* 设置默认高度为400px */
  max-height: 400px; /* 限制最大高度 */
  width: 100%; /* 确保宽度为100% */
}

.banner-content {
  width: 100%;
  text-align: center;
  padding: 0 50px;
  height: 300px;
}

.banner-title {
  font-size: 32px;
  font-weight: bold;
  color: #16a951;
  margin-bottom: 20px;
}

.banner-description {
  font-size: 18px;
  color: #333;
  margin-bottom: 15px;
}

.banner-image {
  width: 100%;
  height: 100%;
  max-width: 100%; /* 确保图片不会超出容器宽度 */
  max-height: 100%; /* 确保图片不会超出容器高度 */
  object-fit: cover;
  transition: opacity 0.5s ease;
}

/* 针对竖屏设备的调整 */
@media (orientation: portrait) {
  .banner-container {
    height: 300px; /* 竖屏时高度调整为300px */
  }
}

/* Product Categories */
.product-categories {
  padding: 20px 0;
  background-color: #fff;
}

.category-list {
  display: flex;
  overflow-x: auto;
  gap: 10px;
}

.category-item {
  flex: 0 0 auto;
  width: 150px;
  text-align: center;
  position: relative;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.category-item:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

.category-image {
  width: 100%;
  height: 80px;
  object-fit: cover;
  border-radius: 5px;
}

.category-name {
  font-size: 16px;
  font-weight: bold;
  margin-top: 5px;
}

.category-desc {
  font-size: 12px;
  color: #666;
}

/* Tabs Section */
.tabs-section {
  padding: 20px 0;
  background-color: #fff;
}

.tabs-header {
  display: flex;
  border-bottom: 2px solid #eee;
  margin-bottom: 20px;
}

.tab {
  padding: 10px 20px;
  cursor: pointer;
  font-size: 16px;
  position: relative;
}

.tab.active {
  color: #16a951;
  font-weight: bold;
}

.tab.active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 100%;
  height: 2px;
  background-color: #16a951;
}

.tabs-content {
  display: flex;
  flex-wrap: wrap;
}

.featured-news {
  width: 100%;
  display: flex;
  margin-bottom: 20px;
}

.featured-news-image {
  flex: 0 0 300px;
  margin-right: 20px;
}

.featured-news-image img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.featured-news-content {
  flex: 1;
}

.featured-news-title {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 10px;
}

.featured-news-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.news-list {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.news-item {
  width: calc(50% - 10px);
  display: flex;
  background-color: #f9f9f9;
  border-radius: 5px;
  overflow: hidden;
  transition: transform 0.3s ease, background-color 0.3s ease;
  cursor: pointer;
}

.news-item:hover {
  transform: scale(1.02);
  background-color: #f0f0f0;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.news-date {
  flex: 0 0 60px;
  background-color: #999;
  color: white;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 10px 0;
}

.date-day {
  font-size: 24px;
  font-weight: bold;
}

.date-month {
  font-size: 12px;
}

.news-content {
  flex: 1;
  padding: 10px;
}

.news-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 5px;
}

.news-desc {
  font-size: 12px;
  color: #666;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* Slogan Banner */
.slogan-banner {
  background-color: #f0f9f0;
  padding: 15px 0;
  text-align: center;
  margin: 20px 0;
}

.slogan {
  font-size: 24px;
  color: #16a951;
  font-weight: bold;
}

/* Industry News */
.industry-news {
  padding: 20px 0;
  background-color: #fff;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  border-bottom: 2px solid #eee;
  padding-bottom: 10px;
}

.section-title {
  font-size: 18px;
  font-weight: bold;
  color: #16a951;
  display: flex;
  align-items: center;
  transition: color 0.3s ease;
}

.section-title:hover {
  color: #ff6600;
}

.icon-news {
  display: inline-block;
  width: 20px;
  height: 20px;
  background-color: #16a951;
  margin-right: 5px;
}

.section-links a {
  margin-left: 15px;
  font-size: 14px;
  color: #666;
  text-decoration: none;
}

.news-content-wrapper {
  display: flex;
  flex-wrap: wrap;
  gap: 20px;
}

.news-featured {
  flex: 0 0 300px;
}

.news-featured-image img {
  width: 100%;
  height: 200px;
  object-fit: cover;
  margin-bottom: 10px;
}

.news-featured-list {
  border: 1px solid #eee;
  padding: 10px;
}

.news-featured-item {
  display: flex;
  margin-bottom: 10px;
  font-size: 14px;
  transition: transform 0.3s ease, background-color 0.3s ease;
}

.news-featured-item:hover {
  transform: scale(1.02);
  background-color: #f0f0f0;
}

.news-number {
  color: #ff6600;
  margin-right: 5px;
}

.news-title {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.news-date {
  color: #999;
  font-size: 12px;
}

.news-highlight {
  flex: 1;
}

.news-highlight-item {
  margin-bottom: 10px;
  transition: transform 0.3s ease, background-color 0.3s ease;
}

.news-highlight-item:hover {
  transform: scale(1.02);
  background-color: #f0f0f0;
}

.highlight-tag {
  display: inline-block;
  background-color: #ff6600;
  color: white;
  padding: 2px 5px;
  font-size: 12px;
  margin-right: 5px;
}

.highlight-title {
  font-size: 16px;
  font-weight: bold;
  display: inline;
}

.news-highlight-list {
  border: 1px solid #eee;
  padding: 10px;
}

.news-list-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10px;
  font-size: 14px;
}

.news-list-title {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  margin-right: 10px;
}

.news-list-date {
  color: #999;
  font-size: 12px;
}

.news-announcement {
  flex: 0 0 300px;
}

.announcement-header {
  background-color: #16a951;
  color: white;
  padding: 10px;
  font-size: 16px;
  font-weight: bold;
  display: flex;
  align-items: center;
}

.icon-announcement {
  display: inline-block;
  width: 20px;
  height: 20px;
  background-color: white;
  margin-right: 5px;
  border-radius: 50%;
}

.announcement-list {
  border: 1px solid #eee;
  border-top: none;
  padding: 10px;
}

.announcement-item {
  display: flex;
  margin-bottom: 10px;
  font-size: 14px;
  transition: transform 0.3s ease, background-color 0.3s ease;
}

.announcement-item:hover {
  transform: scale(1.02);
  background-color: #f0f0f0;
}

.announcement-number {
  color: #ff6600;
  margin-right: 5px;
}

.announcement-title {
  flex: 1;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* Responsive Styles */
@media (max-width: 992px) {
  .news-item {
    width: 100%;
  }

  .news-content-wrapper {
    flex-direction: column;
  }

  .news-featured,
  .news-highlight,
  .news-announcement {
    flex: 0 0 100%;
  }
}

@media (max-width: 768px) {
  .featured-news {
    flex-direction: column;
  }

  .featured-news-image {
    flex: 0 0 100%;
    margin-right: 0;
    margin-bottom: 10px;
  }

  .tabs-header {
    overflow-x: auto;
    white-space: nowrap;
  }
}

.panda-video-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  background-color: #e8f5f0;
  font-family: "Microsoft YaHei", "Hiragino Sans GB", sans-serif;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.logo-container {
  display: flex;
  align-items: center;
}

.panda-logo {
  width: 50px;
  height: 50px;
  margin-right: 10px;
}

.site-title {
  font-size: 24px;
  font-weight: bold;
  margin: 0;
}

.title-black {
  color: #333;
}

.title-green {
  color: #4caf50;
}

.more-link {
  color: #999;
  cursor: pointer;
  display: flex;
  align-items: center;
}

.arrow {
  font-size: 20px;
  margin-left: 5px;
}

.video-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.video-card {
  background-color: #fff;
  border-radius: 15px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  cursor: pointer;
}

.video-card:hover {
  transform: translateY(-5px) scale(1.05);
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
}

.video-image-container {
  width: 100%;
  height: 0;
  padding-bottom: 75%;
  position: relative;
  overflow: hidden;
  border-radius: 15px 15px 0 0;
}

.video-image {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.video-title {
  padding: 10px 15px;
  margin: 0;
  font-size: 16px;
  font-weight: normal;
  color: #333;
  height: 40px;
  display: flex;
  align-items: center;
}

.video-tag {
  display: inline-block;
  margin: 0 15px 15px 15px;
  padding: 4px 10px;
  background-color: #e8f5f0;
  color: #4caf50;
  border-radius: 15px;
  font-size: 12px;
}

/* Responsive design */
@media (max-width: 1024px) {
  .video-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 768px) {
  .video-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 480px) {
  .video-grid {
    grid-template-columns: 1fr;
  }

  .header {
    flex-direction: column;
    align-items: flex-start;
  }

  .more-link {
    margin-top: 10px;
    align-self: flex-end;
  }
}

/* News Item */
.news-item {
  transition: transform 0.3s ease, background-color 0.3s ease;
}

.news-item:hover {
  transform: scale(1.02);
  background-color: #f0f0f0;
}

/* News Image */
.featured-news-image img,
.news-featured-image img {
  transition: transform 0.3s ease;
}

.featured-news-image img:hover,
.news-featured-image img:hover {
  transform: scale(1.05);
}
</style>