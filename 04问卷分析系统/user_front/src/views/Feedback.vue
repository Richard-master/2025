<template>
  <div class="feedback-container">
    <h2 style="text-align:center">用户反馈</h2>
    <a-form @submit.prevent="handleSubmit">
      <a-form-item label="评分：">
        <a-rate v-model="rating" />
      </a-form-item>
      <a-form-item label="反馈内容：">
        <a-textarea
          v-model="content"
          rows="4"
          placeholder="请输入您的反馈内容"
        />
      </a-form-item>
      <a-form-item>
        <a-button type="primary" @click="handleSubmit" block>提交反馈</a-button>
      </a-form-item>
    </a-form>
  </div>
</template>

<script>
import axios from 'axios';
export default {
  name: 'Feedback',
  props: {
    questionnaireId: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      rating: 0,
      content: '',
    };
  },
  created(){
    console.log(this.questionnaireId);
  },
  methods: {
    handleSubmit() {
      if (!this.rating || !this.content.trim()) {
        this.$message.warning('请填写完整反馈内容和评分');
        return;
      }
      const userId = this.$store.state.user.id;
      console.log(this.rating, this.content, this.questionnaireId, userId);
      axios.post('http://localhost:9999/userfeedback', {
        userRating: this.rating,
        userSuggestion: this.content,
        feedbackQuestionnaire: this.questionnaireId,
        feedbackToUsers: userId,
        processingStatus: '处理中'
      }).then(response => {
        console.log(response);
      });
      // 这里可以添加提交逻辑，比如发送到后端
      this.$message.success('感谢您的反馈！');
      this.$emit('feedbackClose');
      setTimeout(() => {
        this.$router.push('/'); // 提交后跳转到首页或其他页面
      }, 1000);
    },
  },
};
</script>

<style scoped>
.feedback-container {
  max-width: 400px;
  margin: 40px auto;
  padding: 24px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px #f0f1f2;
}
</style> 