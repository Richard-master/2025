<template>
  <div class="news-detail">
    <div v-if="newsInfo" class="news-content">
      <h1>{{ newsInfo.newsTitle }}</h1>
      <div class="news-meta">
        <span>发布时间：{{ formatDate(newsInfo.createTime) }}</span>
        <span>发布者：{{ newsInfo.publisher }}</span>
      </div>
      <div class="news-cover" v-if="newsInfo.newsCover">
        <img :src="newsInfo.newsCover" :alt="newsInfo.newsTitle">
      </div>
      <div class="news-text" v-html="newsInfo.newsContent"></div>
    </div>
    <div v-else class="loading">
      加载中...
    </div>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'NewsDetail',
  data() {
    return {
      newsInfo: null
    }
  },
  created() {
    this.fetchNewsDetail()
  },
  methods: {
    async fetchNewsDetail() {
      try {
        const id = this.$route.params.id
        const response = await axios.get(`http://localhost:9999/newsinfo/${id}`)
        this.newsInfo = response.data
      } catch (error) {
        console.error('获取新闻详情失败:', error)
      }
    },
    formatDate(date) {
      if (!date) return ''
      const d = new Date(date)
      return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')} ${String(d.getHours()).padStart(2, '0')}:${String(d.getMinutes()).padStart(2, '0')}`
    }
  }
}
</script>

<style scoped>
.news-detail {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.news-content {
  background: #fff;
  padding: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.news-meta {
  color: #666;
  margin: 10px 0;
  font-size: 14px;
}

.news-meta span {
  margin-right: 20px;
}

.news-cover {
  margin: 20px 0;
}

.news-cover img {
  max-width: 100%;
  height: auto;
  border-radius: 4px;
}

.news-text {
  line-height: 1.8;
  color: #333;
}

.loading {
  text-align: center;
  padding: 40px;
  color: #666;
}
</style> 