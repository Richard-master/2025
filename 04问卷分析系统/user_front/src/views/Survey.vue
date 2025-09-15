<template>
  <div class="survey-container">
    <a-card class="survey-card">
      <h2 class="survey-title">{{ questionnaireTitle }}</h2>
      <p class="survey-description">{{ survey.description }}</p>
      
      <a-form :form="form" @submit="handleSubmit">
        <div v-for="(question, index) in survey.questions" :key="index" class="question-item">
          <!-- 单选题 -->
          <template v-if="question.type === '单选'">
            <a-form-item :label="question.title">
              <a-radio-group v-decorator="[`question_${index}`, { rules: [{ required: true, message: '请选择答案' }] }]">
                <a-radio v-for="(option, optIndex) in question.options" 
                        :key="optIndex" 
                        :value="option">
                  {{ option }}
                </a-radio>
              </a-radio-group>
            </a-form-item>
          </template>

          <!-- 多选题 -->
          <template v-if="question.type === '多选'">
            <a-form-item :label="question.title">
              <a-checkbox-group v-decorator="[`question_${index}`, { rules: [{ required: true, message: '请选择答案' }] }]">
                <a-checkbox v-for="(option, optIndex) in question.options" 
                           :key="optIndex" 
                           :value="option">
                  {{ option }}
                </a-checkbox>
              </a-checkbox-group>
            </a-form-item>
          </template>

          <!-- 文本题 -->
          <template v-if="question.type === '问答'">
            <a-form-item :label="question.title">
              <a-textarea v-decorator="[`question_${index}`, { rules: [{ required: true, message: '请填写答案' }] }]"
                         :rows="4"
                         :placeholder="question.placeholder || '请输入您的答案'" />
            </a-form-item>
          </template>

          <!-- 评分题 -->
          <!-- <template v-if="question.type === 'rate'">
            <a-form-item :label="question.title">
              <a-rate v-decorator="[`question_${index}`, { rules: [{ required: true, message: '请评分' }] }]"
                     :count="question.maxScore || 5"
                     allow-half />
            </a-form-item>
          </template> -->
        </div>

        <a-form-item>
          <div class="btn-row">
            <a-button type="primary" html-type="submit" class="submit-btn">
              提交问卷
            </a-button>
            <a-button type="default" class="feedback-btn" @click="handleFeedback">
              用户反馈
            </a-button>
          </div>
        </a-form-item>
      </a-form>
    </a-card>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Survey',
  data() {
    return {
      form: this.$form.createForm(this),
      survey: {
        title: this.questionnaireTitle,
        id: this.questionnaireId,
        questions: []
      },
    }
  },
  created(){
    this.getQuestions()
  },
  props:['questionnaireId','questionnaireTitle'],
  methods: {
    getQuestions() {
      axios.get('http://localhost:9999/questionnairequestions',{params:{questionnaireId:this.questionnaireId}})
        .then(response => {
          console.log('接口响应数据：', response.data);
          this.survey.title = response.data[0].questionnaire.questionnaireTitle;
          this.survey.id = response.data[0].questionnaire.questionnaireId;
          // 清空现有问题列表
          this.survey.questions = [];
          
          // 遍历接口返回的题目列表
          response.data.forEach((item, index) => {
            const question = {
              id: item.problemId,
              type: item.problemType, // 假设接口返回的题目类型字段为 type
              title: item.questionTitle, // 假设接口返回的题目标题字段为 title
              options: JSON.parse(item.answerOptions) || [], // 假设接口返回的选项字段为 options
            };
            this.survey.questions.push(question);
          });

          console.log(this.survey.questions);
          // this.$message.success('提交成功！感谢您的反馈！');
          this.form.resetFields();
        })
        .catch(error => {
          console.error('接口调用失败：', error);
          // this.$message.error('提交失败，请稍后重试');
        });
    },
    handleSubmit(e) {
      e.preventDefault();
      this.form.validateFields((err, values) => {
        if (!err) {
          const userId = this.$store.state.user.id; // 假设用户ID写死为1
          const questionnaireId = this.survey.id;
          const answers = this.survey.questions.map((q, idx) => ({
            questionId: q.id,
            answer: values[`question_${idx}`]
          }));

          // 并发提交每个题目的答案
          const requests = answers.map(ans => {
            return axios.post('http://localhost:9999/userresponse', {
              answerUsers: userId,
              answerTheQuestionnaire: questionnaireId,
              answerQuestions: ans.questionId,
              answerContent: Array.isArray(ans.answer) ? ans.answer.join(',') : ans.answer
            });
          });

          Promise.all(requests)
            .then(() => {
              this.$message.success('提交成功！感谢您的反馈！');
              this.form.resetFields();
              // this.$router.push('/survey-list');
              this.$emit('close');
            })
            .catch(() => {
              this.$message.error('提交失败，请稍后重试');
            });
        }
      });
    },
    handleFeedback() {
      // 这里可以弹出反馈弹窗、跳转页面或自定义逻辑
      this.$message.info('请填写您的反馈，我们非常重视您的意见！');
      this.$emit('openFeedback');
      // this.$emit('close');
      // this.$emit('feedbackClose');
    }
  }
}
</script>

<style scoped>
.survey-container {
  max-width: 800px;
  margin: 20px auto;
  padding: 0 20px;
}

.survey-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  background: white;
}

.survey-title {
  font-size: 24px;
  color: #1890ff;
  text-align: center;
  margin-bottom: 16px;
}

.survey-description {
  color: #666;
  text-align: center;
  margin-bottom: 32px;
  font-size: 16px;
  line-height: 1.5;
}

.question-item {
  margin-bottom: 24px;
  padding: 20px;
  background: #fafafa;
  border-radius: 4px;
  transition: all 0.3s;
}

.question-item:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.09);
}

.submit-btn,
.feedback-btn {
  width: 150px;
  height: 40px;
  font-size: 16px;
}

.btn-row {
  display: flex;
  gap: 16px;
  justify-content: center;
}

:deep(.ant-form-item-label) {
  font-weight: bold;
  margin-bottom: 8px;
}

:deep(.ant-radio-wrapper),
:deep(.ant-checkbox-wrapper) {
  margin-bottom: 8px;
  margin-right: 24px;
}

:deep(.ant-form-item-required::before) {
  display: none !important;
}

:deep(.ant-rate) {
  font-size: 24px;
}

:deep(.ant-input) {
  border-radius: 4px;
}

:deep(.ant-input:focus) {
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}
</style> 