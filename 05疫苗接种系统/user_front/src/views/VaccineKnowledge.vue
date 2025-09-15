<template>
  <div class="vaccine-knowledge">
    <h1 class="page-title">疫苗知识</h1>
    
    <div class="knowledge-container">
      <!-- 搜索栏 -->
      <div class="search-bar">
        <a-input-search
          placeholder="搜索疫苗知识"
          enter-button
          @search="onSearch"
          size="large"
        />
      </div>

      <!-- 分类导航 -->
      <div class="category-nav">
        <a-radio-group v-model="currentCategory" button-style="solid">
          <a-radio-button value="all">全部</a-radio-button>
          <a-radio-button value="basic">基础知识</a-radio-button>
          <a-radio-button value="faq">常见问题</a-radio-button>
          <a-radio-button value="notice">注意事项</a-radio-button>
        </a-radio-group>
      </div>

      <!-- 知识列表 -->
      <div class="knowledge-list">
        <a-collapse v-model="activeKeys">
          <a-collapse-panel
            v-for="item in filteredKnowledge"
            :key="item.id"
            :header="item.title"
          >
            <div class="knowledge-content" v-html="item.content"></div>
            <div class="knowledge-footer">
              <span class="knowledge-tags">
                <a-tag v-for="tag in item.tags" :key="tag" color="blue">
                  {{ tag }}
                </a-tag>
              </span>
              <a-button type="link" @click="shareKnowledge(item)">
                分享
              </a-button>
            </div>
          </a-collapse-panel>
        </a-collapse>
      </div>

      <!-- 相关推荐 -->
      <div class="related-articles">
        <h2 class="section-title">相关阅读</h2>
        <a-list :data-source="relatedArticles" item-layout="horizontal">
          <a-list-item slot="renderItem" slot-scope="item">
            <a-list-item-meta>
              <a slot="title" @click="viewArticle(item)">{{ item.title }}</a>
              <span slot="description">{{ item.description }}</span>
            </a-list-item-meta>
            <div class="article-meta">
              <span>
                <a-icon type="eye" /> {{ item.views }}
              </span>
              <span>
                <a-icon type="like" /> {{ item.likes }}
              </span>
            </div>
          </a-list-item>
        </a-list>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'VaccineKnowledge',
  data() {
    return {
      currentCategory: 'all',
      activeKeys: ['1'],
      searchQuery: '',
      knowledgeBase: [
        {
          id: '1',
          title: '什么是疫苗？疫苗如何起作用？',
          content: `
            <p>疫苗是将病原体的毒性降低或消除后，用于预防传染病的生物制品。接种疫苗后，人体会产生抗体，从而获得对特定疾病的免疫力。</p>
            <p>疫苗的主要作用机制：</p>
            <ul>
              <li>激活人体免疫系统</li>
              <li>产生特异性抗体</li>
              <li>形成免疫记忆</li>
              <li>预防特定疾病</li>
            </ul>
          `,
          category: 'basic',
          tags: ['基础知识', '免疫原理']
        },
        {
          id: '2',
          title: '接种疫苗前需要注意什么？',
          content: `
            <p>接种疫苗前的注意事项：</p>
            <ol>
              <li>保持健康状态，无发热等症状</li>
              <li>了解自身过敏史</li>
              <li>携带有效身份证件</li>
              <li>遵医嘱安排接种时间</li>
            </ol>
          `,
          category: 'notice',
          tags: ['注意事项', '接种准备']
        },
        {
          id: '3',
          title: '接种疫苗后可能出现哪些反应？',
          content: `
            <p>常见的接种后反应：</p>
            <ul>
              <li>接种部位红肿、疼痛（常见）</li>
              <li>轻微发热（可能出现）</li>
              <li>乏力、头痛（可能出现）</li>
            </ul>
            <p>这些反应通常是正常的，会在几天内自行消退。如果出现严重不适，请及时就医。</p>
          `,
          category: 'faq',
          tags: ['常见反应', '注意事项']
        }
      ],
      relatedArticles: [
        {
          id: 1,
          title: '儿童疫苗接种时间表详解',
          description: '详细解读儿童各年龄段需要接种的疫苗种类和时间安排',
          views: 1234,
          likes: 88
        },
        {
          id: 2,
          title: '流感疫苗接种指南',
          description: '流感季节来临，如何科学预防流感',
          views: 856,
          likes: 65
        },
        {
          id: 3,
          title: '新冠疫苗最新研究进展',
          description: '新冠疫苗的研究现状和未来发展趋势',
          views: 2341,
          likes: 156
        }
      ]
    }
  },
  computed: {
    filteredKnowledge() {
      let result = this.knowledgeBase
      
      // 按分类筛选
      if (this.currentCategory !== 'all') {
        result = result.filter(item => item.category === this.currentCategory)
      }
      
      // 按搜索关键词筛选
      if (this.searchQuery) {
        const query = this.searchQuery.toLowerCase()
        result = result.filter(item => 
          item.title.toLowerCase().includes(query) || 
          item.content.toLowerCase().includes(query)
        )
      }
      
      return result
    }
  },
  methods: {
    onSearch(value) {
      this.searchQuery = value
    },
    shareKnowledge(item) {
      // TODO: 实现分享功能
      this.$message.info(`分享功能开发中：${item.title}`)
    },
    viewArticle(article) {
      // TODO: 查看文章详情
      console.log('查看文章:', article.title)
    }
  }
}
</script>

<style scoped>
.vaccine-knowledge {
  padding: 24px;
}

.page-title {
  text-align: center;
  margin-bottom: 40px;
  color: #2c3e50;
}

.knowledge-container {
  max-width: 1000px;
  margin: 0 auto;
}

.search-bar {
  margin-bottom: 24px;
}

.category-nav {
  margin-bottom: 24px;
  text-align: center;
}

.knowledge-list {
  margin-bottom: 40px;
}

.knowledge-content {
  color: #666;
  line-height: 1.6;
}

.knowledge-content ul,
.knowledge-content ol {
  padding-left: 20px;
  margin: 10px 0;
}

.knowledge-footer {
  margin-top: 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.knowledge-tags {
  display: flex;
  gap: 8px;
}

.section-title {
  margin: 40px 0 20px;
  color: #2c3e50;
  font-size: 20px;
}

.article-meta {
  display: flex;
  gap: 16px;
  color: #999;
}

.article-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

:deep(.ant-collapse-header) {
  font-weight: bold;
  color: #2c3e50 !important;
}
</style> 