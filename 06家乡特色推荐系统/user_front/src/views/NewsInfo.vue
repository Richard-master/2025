<script lang="js">
import axios from 'axios'
export default {
  props: {
    article: {
      type: Object,
      default: () => {
        return {
          id: 1,
          img: '',
          title: '',
          time: '',
          content: ''
        }
      }
    }
  },
  data() {
    return {
      article: this.article
    }
  },
  methods: {
    getArticle() {
      axios.get('http://localhost:9999/newsinfo',{params:{informationId :this.$route.query.newsId}}).then(response => {
        this.article = response.data[0]
        this.article = {
            id: response.data[0].informationId,
            img: response.data[0].newsCover,
            title: response.data[0].newsTitle,
            time: response.data[0].createTime,
            content: response.data[0].newsContent
        }
        console.log(this.article)
      })
    }
  },
  created() {
    console.log(this.$route.query.newsId)
    this.getArticle()
  }
}
</script>

<template>
  <div class="content">
    <div class="detail-content l-section">
      <div class="l-container">
        <div class="l-content">
          <div class="t-content">
            <h1>{{ article.title }}</h1>
            <p class="time">{{ article.time }}</p>
            <div class="info-box" v-html="article.content">
            </div>
          </div>
        </div>
        <!-- <div class="r-content">
          <div class="list_2">
            <a href="Javascript:void(0);">
              <img src="https://www.beisen.com/public/files/special/20230330/dd06d3a48e1f52cd60a9582417ff3ec5.jpg" alt="">
            </a>
          </div>
        </div> -->
      </div>
    </div>
  </div>
</template>

<style scoped>
.content {
  background: #f4f5fa url("https://www.beisen.com/public/mobile/about/about_detail/src/images/banner-bg.jpg") center 0px no-repeat;
  background-size: 1920px auto;
}
.l-section {
  padding-top: 60px;
  padding-bottom: 60px;
  background-color: #fff;
}
.detail-content {
  background: transparent;
  /* padding-top: 32px; */
}
.l-container {
  max-width: 1180px;
  display: flex;
  margin-left: auto;
  margin-right: auto;
}
.detail-content .l-content {
  width: calc( 100% );
  margin-right: 20px;
}
.detail-content .l-content .t-content {
  padding: 30px;
  background: #ffffff;
  border-radius: 8px;
  position: relative;
}
.detail-content .l-content .t-content > h1 {
  font-size: 28px;
  color: #1a1a1a;
  letter-spacing: 0;
  line-height: 36px;
  font-weight: 500;
  margin-bottom: 10px;
}
.detail-content .l-content .t-content .time {
  font-size: 14px;
  color: #999999;
  letter-spacing: 0;
  line-height: 20px;
  font-weight: 400;
  margin-bottom: 30px;
}
p, ul, li, h1, h2, h3, h4, h5, h6, dl, dd, a {
  margin: 0;
  padding: 0;
  color: inherit;
  font-size: inherit;
  font-weight: inherit;
}
.detail-content .r-content {
  width: 320px;
  padding-top: 30px;
}
.detail-content .r-content .list_2 {
  margin-bottom: 20px;
  position: fixed;
}
a {
  text-decoration: none;
}
.detail-content .r-content .list_2 a img {
  display: inline-block;
  width: 100%;
  border-radius: 10px;
  overflow: hidden;
}
</style>