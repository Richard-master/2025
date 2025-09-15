<template>
  <a-card class="survey-templates">
    <div class="header">
      <div class="search-box">
        <input type="text" placeholder="输入关键词检索模板" />
        <button class="search-btn">
          <i class="search-icon">🔍</i>
        </button>
      </div>
    </div>

    <div class="templates-grid">
      <!-- 员工满意度问卷调查 -->
      <div class="template-card" v-for="template in templates" :key="template.id" @click="goToQuestionnaire(template.questionnaireId,template.questionnaireTitle)">
        <div class="template-preview">
          <img :src="template.questionnaireImages" alt="员工满意度问卷调查" style="width:100%; height:auto;" />
        </div>
        <div class="template-footer">
          <h4>{{ template.questionnaireTitle }}</h4>
          <div class="template-stats">
            <span class="template-type">{{ template.publisher }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 问卷弹窗 -->
    <a-modal
      v-model="showSurveyModal"
      :footer="null"
      width="850px"
      :destroyOnClose="true"
      @cancel="handleSurveyClose"
    >
      <Survey v-if="showSurveyModal" :questionnaire-id="selectedTemplateId" :questionnaire-title="selectedTemplateTitle" @openFeedback="openFeedback" @close="handleSurveyClose" />
    </a-modal>

        <!-- 反馈弹窗 -->
        <a-modal
      v-model="showFeedbackModal"
      :footer="null"
      width="850px"
      :destroyOnClose="true"
      @cancel="handleFeedbackClose"
    >
      <Feedback v-if="showFeedbackModal" :questionnaire-id="selectedFeedbackTemplateId" @feedbackClose="handleFeedbackClose"/>
    </a-modal>
  </a-card>
</template>

<script>
import axios from 'axios';
import Survey from './Survey.vue';
import Feedback from './Feedback.vue';
export default {
  name: 'SurveyTemplates',
  components: {
    Survey,
    Feedback
  },
  data() {
    return {
      searchQuery: '',
      templates: [],
      showSurveyModal: false, // 控制弹窗显示
      selectedTemplateId: null, // 当前选中的问卷ID
      selectedTemplateTitle: null, // 当前选中的问卷标题
      showFeedbackModal: false, // 控制反馈弹窗显示
      selectedFeedbackTemplateId: null // 当前选中的反馈问卷ID
    }
  },
  created() {
    this.fetchQuestionnaires();
  },
  methods: {
    searchTemplates() {
      // 实现搜索功能
      console.log('Searching for:', this.searchQuery)
    },
    selectTemplate(templateId) {
      // 实现模板选择功能
      console.log('Selected template:', templateId)
    },
    fetchQuestionnaires() {
      axios.get('http://localhost:9999/questionnaire')
        .then(response => {
          console.log('Questionnaires:', response.data);
          this.templates = response.data;
          // 在这里处理返回的数据
        })
        .catch(error => {
          console.error('Error fetching questionnaires:', error);
        });
    },
    goToQuestionnaire(templateId,templateTitle) {
      // 弹窗显示Survey组件
      this.selectedTemplateId = templateId;
      this.selectedTemplateTitle = templateTitle;
      this.showSurveyModal = true;
      console.log(this.selectedTemplateId);
    },
    handleSurveyClose() {
      this.showSurveyModal = false;
    },
    handleFeedbackClose() {
      this.showFeedbackModal = false;
    },
    openFeedback() {
      this.selectedFeedbackTemplateId = this.selectedTemplateId;
      console.log(this.selectedFeedbackTemplateId);
      this.showFeedbackModal = true;
    }
  }
}
</script>

<style>
.survey-templates {
  font-family: 'PingFang SC', 'Microsoft YaHei', sans-serif;
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  margin-bottom: 30px;
}

.header h1 {
  font-size: 24px;
  font-weight: 500;
  margin-bottom: 8px;
}

.header p {
  /* color: #666; */
  margin-bottom: 20px;
}

.search-box {
  display: flex;
  max-width: 300px;
  margin-left: auto;
  border: 1px solid #ddd;
  border-radius: 4px;
  overflow: hidden;
}

.search-box input {
  flex: 1;
  padding: 8px 12px;
  border: none;
  outline: none;
}

.search-btn {
  background: white;
  border: none;
  padding: 0 12px;
  cursor: pointer;
}

.templates-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.template-card {
  border: 1px solid #eee;
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
}

.template-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.template-preview {
  padding: 20px;
  height: 280px;
  overflow: hidden;
}

.preview-content h3 {
  font-size: 16px;
  font-weight: 500;
  margin-bottom: 10px;
}

.description {
  font-size: 12px;
  color: #666;
  margin-bottom: 15px;
  line-height: 1.5;
}

.question-sample {
  margin-top: 15px;
}

.question-number {
  font-size: 13px;
  font-weight: 500;
  margin-bottom: 8px;
}

.options p {
  font-size: 12px;
  color: #333;
  margin: 5px 0;
}

.template-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
}

.template-footer h4 {
  font-size: 15px;
  font-weight: 500;
  margin-bottom: 8px;
}

.template-stats {
  display: flex;
  font-size: 12px;
  color: #666;
}

.template-type {
  margin-right: 10px;
}

.template-usage {
  color: #999;
}
</style>