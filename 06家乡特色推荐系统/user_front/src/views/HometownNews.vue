<template>
    <div class="news-page">
      <!-- 左侧导航栏 -->
      <div class="sidebar">
        <div 
          v-for="(category, index) in categories" 
          :key="index" 
          class="category-item"
          :class="{ active: activeCategory === category.id }"
          @click="handleCategoryChange(category.id)"
        >
          {{ category.name }}
        </div>
      </div>
      
      <!-- 右侧新闻列表 -->
      <div class="news-list">
        <template v-if="articles.length > 0">
          <div v-for="(article, index) in articles" :key="index" class="article-item">
            <div class="article-thumbnail">
              <img :src="article.newsCover" :alt="article.title">
            </div>
            <div class="article-content">
              <h2 class="article-title" @click="goToNewsDetail(article.informationId)">{{ article.newsTitle }}</h2>
              <div class="article-meta">
                <span class="source">{{ article.newsContent }}</span>
                <span class="time">{{ article.newsTime }}</span>
              </div>
            </div>
            <div class="share-icon">
              <i class="icon-share"></i>
            </div>
            <div class="divider" v-if="index < articles.length - 1"></div>
          </div>
        </template>
        <template v-else>
          <div class="empty-tip">
            <div class="empty-icon">📰</div>
            <div class="empty-text">暂无内容</div>
          </div>
        </template>
      </div>
    </div>
  </template>
  
  <script>
  import axios from 'axios'
  import { mapState } from 'vuex';

  export default {
    name: 'NewsPageWithImages',
    data() {
      return {
        activeCategory: '本地新闻',
        categories: [
          { id: '本地新闻', name: '本地新闻' },
          { id: '文化活动', name: '文化活动' },
          { id: '美食推荐', name: '美食推荐' },
          { id: '风景名胜', name: '风景名胜' },
          { id: '近期活动', name: '近期活动' }
        ],
        articles: [],
        newsParams: {
          newsStyle: '本地新闻',
          hometownId: localStorage.getItem('selectedCity')
        }
      }
    },
    computed: {
      ...mapState({
        selectedCity: state => state.selectedCity
      })
    },
    watch: {
      selectedCity(newVal) {
        this.newsParams.hometownId = newVal
        this.fetchNews()
      }
    },
    methods: {
      async fetchNews() {
        try {
          const response = await axios.get('http://localhost:9999/newsinfo', {
            params: this.newsParams
          })
          this.articles = response.data
        } catch (error) {
          console.error('获取新闻数据失败:', error)
        }
      },
      handleCategoryChange(categoryId) {
        this.activeCategory = categoryId
        this.newsParams.newsStyle = categoryId
        this.fetchNews() // 切换分类时重新获取数据
      },
      goToNewsDetail(newsId) {
        this.$router.push(`/news-info?newsId=${newsId}`)
      }
    },
    created() {
      this.fetchNews() // 组件创建时获取数据
    }
  }
  </script>
  
  <style scoped>
  .news-page {
    display: flex;
    max-width: 1200px;
    margin: 0 auto;
    font-family: "PingFang SC", "Microsoft YaHei", sans-serif;
  }
  
  /* 左侧导航栏样式 */
  .sidebar {
    width: 180px;
    background-color: #f5f5f5;
    padding: 20px 0;
  }
  
  .category-item {
    padding: 15px 20px;
    cursor: pointer;
    font-size: 16px;
    color: #333;
    text-align: center;
    transition: background-color 0.3s;
  }
  
  .category-item:hover {
    background-color: #e8f4ff;
  }
  
  .category-item.active {
    background-color: #4bb8ff;
    color: white;
  }
  
  /* 右侧新闻列表样式 */
  .news-list {
    flex: 1;
    padding: 20px;
    /* 保证空状态居中 */
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: flex-start;
    min-height: 300px;
  }
  
  .article-item {
    position: relative;
    padding: 20px 0;
    display: flex;
    align-items: flex-start;
  }
  
  .article-thumbnail {
    width: 120px;
    height: 90px;
    margin-right: 15px;
    overflow: hidden;
    flex-shrink: 0;
  }
  
  .article-thumbnail img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  .article-content {
    flex: 1;
    margin-right: 40px;
  }
  
  .article-title {
    font-size: 18px;
    font-weight: normal;
    margin: 0 0 10px 0;
    color: #333;
    line-height: 1.5;
    cursor: pointer;
    transition: color 0.3s;
  }
  
  .article-title:hover {
    color: #4bb8ff;
  }
  
  .article-meta {
    font-size: 14px;
    color: #999;
  }
  
  .source, .time {
    margin-right: 10px;
  }
  
  .share-icon {
    position: absolute;
    right: 10px;
    top: 20px;
    color: #ccc;
    cursor: pointer;
  }
  
  .icon-share:before {
    content: "\2197"; /* 使用Unicode字符作为分享图标 */
    font-size: 20px;
    opacity: 0.5;
  }
  
  .divider {
    position: absolute;
    bottom: 0;
    left: 0;
    right: 0;
    height: 1px;
    background-color: #eee;
  }
  
  .empty-tip {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 300px;
    width: 100%;
    color: #bbb;
    font-size: 18px;
    letter-spacing: 2px;
    opacity: 0.85;
  }
  .empty-icon {
    font-size: 48px;
    margin-bottom: 16px;
  }
  .empty-text {
    font-size: 20px;
    color: #888;
  }
  
  /* 响应式设计 */
  @media (max-width: 768px) {
    .news-page {
      flex-direction: column;
    }
    
    .sidebar {
      width: 100%;
      display: flex;
      overflow-x: auto;
      padding: 10px 0;
    }
    
    .category-item {
      padding: 10px 15px;
      white-space: nowrap;
    }
    
    .article-item {
      flex-direction: column;
    }
    
    .article-thumbnail {
      width: 100%;
      height: auto;
      margin-right: 0;
      margin-bottom: 10px;
    }
  }
  </style>