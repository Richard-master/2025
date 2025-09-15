<template>
  <div class="content">
    <div class="detail-content l-section">
      <div class="l-container">
        <div class="l-content">
          <div class="t-content">
            <h1 class="title-with-button">
              {{ article.title }}
              <button @click="toggleFavorite" :class="{'favorited': isFavorited}" class="favorite-button">
                {{ isFavorited ? '取消收藏' : '收藏' }}
              </button>
            </h1>
            <p class="time">{{ article.time }}</p>
            <div class="info-box" v-html="article.content">
            </div>
            <div class="comment-section">
              <h2>发表评论</h2>
              <textarea v-model="newComment" placeholder="输入评论"></textarea>
              <div class="star-rating">
                <span v-for="star in 5" :key="star" @click="newRating = star" :class="{'active': star <= newRating}">★</span>
              </div>
              <button @click="submitComment">提交</button>
            </div>
            <div class="comments">
              <h2>评论</h2>
              <div v-for="(comment, index) in comments" :key="index" class="comment">
                <div class="comment-header">
                  <p class="comment-time">{{ comment.createTime }}</p>
                </div>
                <div class="comment-body">
                  <img src="https://img0.baidu.com/it/u=306649616,2230355986&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=500" alt="头像" class="comment-avatar">
                  <div class="comment-content">
                    <p>用户：<strong>{{ comment.user.username }}</strong></p>
                    <p>评论内容：{{ comment.commentContent }}</p>
                    <div class="star-rating">
                      <span v-for="star in 5" :key="star" :class="{'active': star <= comment.score}">★</span>
                    </div>
                  </div>
                </div>
              </div>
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
      article: this.article,
      comments: [],
      newComment: '',
      newRating: 0,
      newUsername: '',
      isFavorited: false,
      collect: null
    }
  },
  methods: {
    getArticle() {
      axios.get('http://localhost:9999/characteristic',{params:{featuredId :this.$route.query.featuredId,hometownId:this.$store.state.selectedCity,featuredClassification:this.$route.query.featuredClassification}}).then(response => {
        this.article = response.data[0]
        this.article = {
            id: response.data[0].featuredId,
            img: response.data[0].featuredCover,
            title: response.data[0].featuredTitle,
            time: response.data[0].createTime,
            content: response.data[0].featuredContent
        }
        console.log(this.article)
      })
    },
    getComments() {
      axios.get('http://localhost:9999/comment',{params:{commentObjective :this.$route.query.featuredId}}).then(response => {
        this.comments = response.data
        console.log(this.comments)
      })
    },
    submitComment() {
      console.log(this.$store.state.userInfo)
      if (this.newComment && this.newRating) {
        const currentTime = new Date().toLocaleString();
        const defaultAvatar = 'https://img0.baidu.com/it/u=306649616,2230355986&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=500'; // 默认头像
        const commentData = {
          commentUser: this.$store.state.userInfo.id, // 假设用户名即为用户ID
          commentObjective: parseInt(this.$route.query.featuredId), // 文章ID
          commentContent: this.newComment,
          score: this.newRating.toString() // 将评分转换为字符串
        };
        axios.post('http://localhost:9999/comment', commentData)
          .then(response => {
            console.log('评论提交成功', response);
            alert('评论提交成功')
            this.comments.push({
              content: this.newComment,
              rating: this.newRating,
              time: currentTime,
              avatar: defaultAvatar,
              username: this.newUsername
            });
            this.newComment = '';
            this.newRating = 0;
            this.newUsername = '';
            this.getComments()
          })
          .catch(error => {
            console.error('评论提交失败', error);
            alert('评论提交失败，请重试');
          });
          
      } else {
        alert('请填写用户名、评论和评分');
      }
    },
    toggleFavorite() {
      this.isFavorited = !this.isFavorited;
      const url = 'http://localhost:9999/collect';
      const data = {
        user: this.$store.state.userInfo.id, // 假设用户ID存储在store中
        characteristic: parseInt(this.$route.query.featuredId),
        category: parseInt(this.$route.query.featuredClassification)
      };
      if (this.isFavorited) {
        axios.post(url, data)
        .then(response => {
          alert('收藏成功')
          console.log('收藏状态更新成功', response);
        })
        .catch(error => {
          console.error('收藏状态更新失败', error);
          // 如果请求失败，恢复原来的收藏状态
          this.isFavorited = !this.isFavorited;
        });
      } else {
        console.log(data)
        axios.delete(url+"/"+this.collect.favoriteId)
        .then(response => {
          alert('取消收藏成功')
          console.log('收藏状态更新成功', response);
        })
        .catch(error => {
          console.error('收藏状态更新失败', error);
          // 如果请求失败，恢复原来的收藏状态
          this.isFavorited = !this.isFavorited;
        });
      }
      
      console.log('收藏状态:', this.isFavorited);
    },
    getCollect() {
      axios.get('http://localhost:9999/collect',{params:{user:this.$store.state.userInfo.id,characteristic:parseInt(this.$route.query.featuredId)}}).then(response => {
        this.isFavorited = response.data.length > 0
        this.collect = response.data[0]
      })
    }
  },
  created() {
    console.log(this.$route.query.newsId)
    this.getArticle()
    this.getComments()
    this.getCollect()
  }
}
</script>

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
.comment-section {
  margin-top: 20px;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}
.comment-section h2 {
  font-size: 20px;
  margin-bottom: 10px;
}
.comment-section textarea {
  width: 100%;
  height: 80px;
  margin-bottom: 10px;
  padding: 10px;
  border-radius: 4px;
  border: 1px solid #ccc;
  resize: none;
}
.comment-section input {
  width: 100%;
  margin-bottom: 10px;
  padding: 10px;
  border-radius: 4px;
  border: 1px solid #ccc;
}
.comment-section button {
  padding: 10px 20px;
  background-color: #007bff;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.comment-section button:hover {
  background-color: #0056b3;
}
.comments {
  margin-top: 20px;
}
.comment {
  /* display: flex; */
  align-items: flex-start;
  padding: 10px;
  border-bottom: 1px solid #eee;
  font-size: 14px;
}
.comment-header {
  width: 100%;
  text-align: right;
  font-size: 12px;
  color: #999;
}
.comment-body {
  display: flex;
  align-items: center;
}
.comment-content {
  margin-left: 10px;
}
.comment-avatar {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  /* margin-right: 10px; */
}
.star-rating {
  display: flex;
  margin-bottom: 10px;
}
.star-rating span {
  font-size: 24px;
  color: #ccc;
  cursor: pointer;
  transition: color 0.2s;
}
.star-rating span.active {
  color: #ffcc00;
}
.favorite-button {
  margin-left: auto;
  padding: 5px 10px;
  background-color: #007bff;
  color: #fff;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}
.favorite-button:hover {
  background-color: #0056b3;
}
.favorited {
  background-color: red;
}
.title-with-button {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>