<template>
  <div class="feedback-history-container">
    <h2>反馈历史</h2>
    <a-table
      :columns="columns"
      :data-source="feedbackList"
      :pagination="{ pageSize: 5 }"
      row-key="feedbackId"
      bordered
    >
    </a-table>
  </div>
</template>

<script>
import axios from 'axios';
export default {
  data() {
    return {
      columns: [
        {
          title: '反馈问卷',
          dataIndex: ['questionnaire', 'questionnaireTitle'],
          key: 'questionnaire.questionnaireTitle',
          scopedSlots: { customRender: 'questionnaire.questionnaireTitle' },
        },
        {
          title: '反馈内容',
          dataIndex: 'userSuggestion',
          key: 'userSuggestion',
        },
        {
          title: '评分',
          dataIndex: 'userRating',
          key: 'userRating',
        },
        {
          title: '提交时间',
          dataIndex: 'createTime',
          key: 'createTime',
          customRender: (text) => this.formatDate(text),
        },
        {
          title: '处理状态',
          dataIndex: 'processingStatus',
          key: 'processingStatus',
          scopedSlots: { customRender: 'processingStatus' },
        },
      ],
      feedbackList: [],
    };
  },
  created() {
    this.getFeedbackList();
  },
  methods: {
    getFeedbackList() {
      axios.get('http://localhost:9999/userfeedback',{params:{feedbackToUsers:this.$store.state.user.id}}).then((res) => {
        this.feedbackList = res.data;
      });
    },
    statusColor(status) {
      switch (status) {
        case '已处理':
          return 'green';
        case '处理中':
          return 'orange';
        case '未处理':
        default:
          return 'red';
      }
    },
    formatDate(dateStr) {
      if (!dateStr) return '';
      const date = new Date(dateStr);
      return date.toLocaleString();
    },
  },
};
</script>

<style scoped>
.feedback-history-container {
  max-width: 800px;
  margin: 40px auto;
  background: #fff;
  padding: 32px 24px 24px 24px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}
</style>
    