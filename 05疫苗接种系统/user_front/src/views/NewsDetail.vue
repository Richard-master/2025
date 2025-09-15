<template>
  <div class="news-detail">
    <div class="news-container" v-if="newsData">
      <div class="news-header">
        <h1 class="news-title">{{ newsData.title }}</h1>
        <div class="news-meta">
          <span><a-icon type="calendar" /> {{ newsData.date }}</span>
          <span><a-icon type="user" /> {{ newsData.author }}</span>
          <span><a-icon type="eye" /> {{ newsData.views }} 阅读</span>
        </div>
      </div>

      <a-divider />

      <div class="news-content" v-html="newsData.content"></div>

      <div class="news-tags">
        <a-tag v-for="tag in newsData.tags" :key="tag" color="blue">
          {{ tag }}
        </a-tag>
      </div>

      <a-divider />

      <div class="news-actions">
        <div class="action-buttons">
          <a-button type="link" @click="handleLike">
            <a-icon :type="isLiked ? 'like' : 'like-o'" />
            {{ newsData.likes }} 赞
          </a-button>
          <a-button type="link" @click="handleCollect">
            <a-icon :type="isCollected ? 'star' : 'star-o'" />
            收藏
          </a-button>
          <a-button type="link" @click="handleShare">
            <a-icon type="share-alt" /> 分享
          </a-button>
        </div>
      </div>

      <!-- 相关文章 -->
      <div class="related-news">
        <h3>相关文章</h3>
        <a-list :data-source="relatedNews" size="small">
          <a-list-item slot="renderItem" slot-scope="item">
            <a @click="goToNews(item.id)">{{ item.title }}</a>
            <span class="news-date">{{ item.date }}</span>
          </a-list-item>
        </a-list>
      </div>
    </div>

    <div v-else class="loading-container">
      <a-spin size="large" />
    </div>
  </div>
</template>

<script>
export default {
  name: 'NewsDetail',
  data() {
    return {
      newsData: null,
      isLiked: false,
      isCollected: false,
      relatedNews: [
        {
          id: 1,
          title: '最新疫苗接种指南发布',
          date: '2024-03-08'
        },
        {
          id: 2,
          title: '儿童疫苗接种时间表更新',
          date: '2024-03-07'
        },
        {
          id: 3,
          title: '流感疫苗接种季节来临',
          date: '2024-03-06'
        }
      ]
    }
  },
  created() {
    this.fetchNewsData()
  },
  methods: {
    async fetchNewsData() {
      // 模拟API调用
      setTimeout(() => {
        this.newsData = {
          id: this.$route.params.id,
          title: '新冠疫苗接种注意事项最新指南',
          date: '2024-03-10',
          author: '医疗专家组',
          views: 1234,
          likes: 88,
          content: `
            <h2>接种前准备</h2>
            <p>1. 保持良好的身体状态，避免疲劳。</p>
            <p>2. 接种前应该进行体温检测，体温正常方可接种。</p>
            <p>3. 如有特殊病史，请提前告知医生。</p>

            <h2>接种后注意事项</h2>
            <p>1. 接种后留观30分钟。</p>
            <p>2. 注射部位保持清洁干燥。</p>
            <p>3. 如出现异常反应，及时就医。</p>

            <h2>禁忌人群</h2>
            <p>1. 发热患者（体温≥37.3℃）</p>
            <p>2. 患有严重慢性疾病且病情未控制稳定者</p>
            <p>3. 妊娠期妇女</p>
          `,
          tags: ['新冠疫苗', '接种指南', '健康提示']
        }
      }, 1000)
    },
    handleLike() {
      this.isLiked = !this.isLiked
      if (this.isLiked) {
        this.newsData.likes++
        this.$message.success('点赞成功')
      } else {
        this.newsData.likes--
      }
    },
    handleCollect() {
      this.isCollected = !this.isCollected
      this.$message.success(this.isCollected ? '收藏成功' : '取消收藏')
    },
    handleShare() {
      // TODO: 实现分享功能
      this.$message.info('分享功能开发中')
    },
    goToNews(id) {
      this.$router.push(`/news/${id}`)
    }
  }
}
</script>

<style scoped>
.news-detail {
  padding: 24px;
}

.news-container {
  max-width: 800px;
  margin: 0 auto;
  background: #fff;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.news-header {
  text-align: center;
  margin-bottom: 24px;
}

.news-title {
  color: #2c3e50;
  margin-bottom: 16px;
}

.news-meta {
  color: #666;
  display: flex;
  justify-content: center;
  gap: 24px;
}

.news-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.news-content {
  color: #2c3e50;
  line-height: 1.8;
}

.news-content h2 {
  margin: 24px 0 16px;
  color: #2c3e50;
}

.news-content p {
  margin: 12px 0;
}

.news-tags {
  margin: 24px 0;
}

.news-actions {
  display: flex;
  justify-content: center;
  margin: 24px 0;
}

.action-buttons {
  display: flex;
  gap: 32px;
}

.related-news {
  margin-top: 40px;
}

.related-news h3 {
  margin-bottom: 16px;
  color: #2c3e50;
}

.news-date {
  color: #999;
  font-size: 12px;
}

.loading-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 400px;
}
</style> 