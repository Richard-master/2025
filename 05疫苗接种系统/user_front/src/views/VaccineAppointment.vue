<template>
  <div class="vaccine-appointment">
    <h1 class="page-title">疫苗预约</h1>
    
    <div class="appointment-container">
      <a-form :form="form" @submit="handleSubmit">
        <a-form-item label="选择疫苗类型">
          <a-radio-group
            v-decorator="[
              'scheduleAVaccineAppointment',
              { rules: [{ required: true, message: '请选择疫苗类型' }] }
            ]"
          >
            <a-radio v-for="vaccine in vaccines" 
                     :key="vaccine.vaccineId" 
                     :value="vaccine.vaccineId">
              {{ vaccine.vaccineName }}
            </a-radio>
          </a-radio-group>
        </a-form-item>

        <a-form-item label="选择接种日期">
          <a-date-picker
            v-decorator="[
              'timeOfAppointment',
              { rules: [{ required: true, message: '请选择接种日期' }] }
            ]"
            :disabledDate="disabledDate"
            style="width: 100%"
          />
        </a-form-item>

        <!-- <a-form-item label="选择接种时间">
          <a-time-picker
            v-decorator="[
              'appointmentTime',
              { rules: [{ required: true, message: '请选择接种时间' }] }
            ]"
            format="HH:mm"
            :minute-step="30"
            :disabledHours="disabledHours"
            style="width: 100%"
          />
        </a-form-item> -->

        <a-form-item label="选择接种点">
          <a-radio-group
            v-decorator="[
              'reservationSite',
              { rules: [{ required: true, message: '请选择接种点' }] }
            ]"
          >
            <a-radio v-for="site in sites" 
                     :key="site.siteId" 
                     :value="site.siteId">  
              {{ site.siteName }}
            </a-radio>
          </a-radio-group>
        </a-form-item>

        <a-form-item label="姓名">
          <a-input
            v-decorator="[
              'fullName',
              { rules: [{ required: true, message: '请输入姓名' }] }
            ]"
            placeholder="请输入姓名"
          />
        </a-form-item>

        <a-form-item label="身份证号">
          <a-input
            v-decorator="[
              'idCard',
              { rules: [{ required: true, message: '请输入身份证号' }] }
            ]"
            placeholder="请输入身份证号"
          />
        </a-form-item>

        <a-form-item label="手机号">
          <a-input
            v-decorator="[
              'cellphoneNumber',
              { rules: [{ required: true, message: '请输入手机号' }] }
            ]"
            placeholder="请输入手机号"
          />
        </a-form-item>

        <a-form-item label="备注信息">
          <a-textarea
            v-decorator="['notes']"
            :rows="4"
            placeholder="如有特殊情况请在此说明"
          />
        </a-form-item>

        <a-form-item :wrapper-col="{ span: 24 }" style="text-align: center">
          <a-button type="primary" html-type="submit" size="large">
            提交预约
          </a-button>
        </a-form-item>
      </a-form>
    </div>

      <a-modal
        title="模拟支付"
        v-model="showPayModal"
        :confirm-loading="payLoading"
        @ok="handlePayOk"
        @cancel="handlePayCancel"
        ok-text="支付"
        cancel-text="取消"
        :destroy-on-close="true" >
      <div class="pay-content">
        <p>预约费用：<span class="pay-amount">{{ formatAmount(payValues?.scheduleAVaccineAppointment?.price || 10) }}</span></p>
        <!-- <p>疫苗类型：{{ payValues?.scheduleAVaccineAppointment?.vaccineName }}</p> -->
        <p>接种日期：{{ payValues?.timeOfAppointment }}</p>
        <!-- <p>接种点：{{ payValues?.reservationSite?.siteName }}</p> -->

        <!-- 支付方式选择（扩展功能） -->
        <div v-if="payValues" class="payment-method">
          <a-radio-group
            v-model="selectedPaymentMethod"
            @change="handlePaymentMethodChange"
            style="margin: 16px 0;"
          >
            <a-radio value="wechat">
              <img src="@/assets/wechat-pay.jpg" alt="微信支付" class="pay-icon" />
              微信支付
            </a-radio>
            <a-radio value="alipay">
              <img src="@/assets/ali-pay.jpg" alt="支付宝" class="pay-icon" />
              支付宝
            </a-radio>
          </a-radio-group>
        </div>

        <!-- 支付结果反馈（成功/失败状态） -->
        <div v-show="payResult" class="pay-result">
          <span :class="payResult.type === 'success' ? 'anticon anticon-check-circle-o' : 'anticon anticon-cross-circle-o'"></span>
          <p>{{ payResult.message }}</p>
        </div>
      </div>
    </a-modal>
  </div>
</template>

<script>
import moment from 'moment'
import { message } from 'ant-design-vue'
export default {
  name: 'VaccineAppointment',
  data() {
    return {
      form: this.$form.createForm(this),
      vaccines: [],
      sites: [
        { id: 1, name: '市第一人民医院' },
        { id: 2, name: '市第二人民医院' },
        { id: 3, name: '社区卫生服务中心' }
      ],
      fullName: '',
      idCard: '',
      cellphoneNumber: '',
      showPayModal: false,
      payLoading: false,
      payValues: null,
      selectedPaymentMethod: 'wechat', // 默认支付方式
      payResult: {
        type: 'success',
        message: '支付成功！即将为您提交预约',
      }, // 支付结果状态（success/error）
      payAmount: 10, // 动态计算的支付金额
      // 支付方式对应的图标和描述（可配置化）
      paymentMethods: [
        { value: 'wechat', label: '微信支付', icon: '@/assets/wechat-pay.png' },
        { value: 'alipay', label: '支付宝', icon: '@/assets/alipay.png' },
        { value: 'bankCard', label: '银行卡支付', icon: '@/assets/bank-card.png' },
      ],
    }
  },
  computed: {
    // 格式化金额（保留两位小数）
    formatAmount() {
      return (amount) => `¥ ${parseFloat(amount).toFixed(2)}`;
    },
  },
  mounted() {
    this.form.setFieldsValue({
      reservationSite: this.$route.query.site
    });
    this.fetchVaccines();
    this.fetchSites();
    console.log(this.$route.query.site);

  },
  methods: {
    handleSubmit(e) {
      e.preventDefault();
      if (!this.$store.state.user) {
        message.warning('请先登录后再预约');
        this.$router.push('/login');
        return;
      }
      this.form.validateFields((err, values) => {
        console.log('validateFields err:', err, 'values:', values);
        if (!err) {
          this.payValues = values;
          this.showPayModal = true;
          console.log('showPayModal set to true');
        }
      });
    },
    handlePayOk() {
      this.payLoading = true;
      setTimeout(() => {
        this.payLoading = false;
        this.showPayModal = false;
        const values = this.payValues;
        values.appointmentUser = JSON.parse(this.$store.state.user).id;
        fetch('http://localhost:9999/vaccineappointment', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify(values)
        })
        .then(data => {
          console.log('预约结果:', data);
          if (data.status === 200) {
            message.success('预约成功')
          } else {
            message.error('预约失败')
          }
        })
        .catch(error => {
          console.error('预约提交失败:', error);
        });
      }, 1500);
    },
    handlePayCancel() {
      this.showPayModal = false;
      this.payValues = null;
    },
    disabledDate(current) {
      // 禁用今天之前的日期
      return current && current < moment().startOf('day')
    },
    disabledHours() {
      // 只允许9:00-11:30和14:00-16:30的时间段
      const hours = []
      for (let i = 0; i < 24; i++) {
        if (i < 9 || (i > 11 && i < 14) || i > 16) {
          hours.push(i)
        }
      }
      return hours
    },
    fetchVaccines() {
      fetch('http://localhost:9999/vaccines')
        .then(response => response.json())
        .then(data => {
          this.vaccines = data;
        })
        .catch(error => {
          console.error('获取疫苗数据失败:', error);
          this.$message.error('获取疫苗数据失败，请稍后重试');
        });
    },
    fetchSites() {
      fetch('http://localhost:9999/vaccinestation')
        .then(response => response.json())
        .then(data => {
          this.sites = data;
        })
        .catch(error => {
          console.error('获取接种点数据失败:', error);
          this.$message.error('获取接种点数据失败，请稍后重试');
        });
    },
    // 优化后的支付确认逻辑
    handlePayOk() {
      if (!this.payValues) {
        message.error('请先完成预约信息填写');
        return;
      }

      this.payLoading = true;
      this.payResult = null; // 清空历史结果

      // 模拟支付逻辑（可替换为真实API）
      this.mockPayProcess()
        .then((result) => {
          if (result.success) {
            this.payResult = {
              type: 'success',
              message: '支付成功！即将为您提交预约',
            };
            // 延迟提交预约，模拟支付回调
            return this.submitAppointment();
          } else {
            throw new Error(result.message || '支付失败，请重试');
          }
        })
        .then(() => {
          // 支付与预约提交均成功
          message.success('预约已提交!');
          this.resetPayState(); // 重置支付状态
          this.$router.push('/vaccine-appointment'); // 跳转成功页
        })
        .catch((error) => {
          this.payResult = {
            type: 'error',
            message: error.message || '支付失败，请联系客服',
          };
          console.error('支付异常:', error);
        })
        .finally(() => {
          this.payLoading = false;
        });
    },

    // 模拟支付过程（可扩展为真实API调用）
    mockPayProcess() {
      return new Promise((resolve, reject) => {
        setTimeout(() => {
          // 模拟随机支付结果（可根据需求调整）
          const isSuccess = Math.random() > 0.1; // 90%成功率
          if (isSuccess) {
            resolve({
              success: true,
              transactionId: `PAY_${Date.now().toString().slice(-6)}`, // 模拟交易号
              paymentTime: moment().format('YYYY-MM-DD HH:mm:ss'),
            });
          } else {
            reject({
              success: false,
              message: '支付时发生网络异常',
            });
          }
        }, 1500); // 模拟接口延迟
      });
    },

    // 提交预约到后端（优化错误处理）
    submitAppointment() {
      const payload = {
        ...this.payValues,
        appointmentUser: JSON.parse(this.$store.state.user).id,
        paymentMethod: this.selectedPaymentMethod, // 新增支付方式字段
        transactionId: this.mockPayProcess().then(res => res.transactionId), // 模拟获取交易号
        appointmentTime: moment(this.payValues.timeOfAppointment).format('YYYY-MM-DD HH:mm:ss'), // 统一时间格式
      };

      return fetch('http://localhost:9999/vaccineappointment', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${this.$store.state.token}`, // 新增请求头认证
        },
        body: JSON.stringify(payload),
      })
      .then(response => {
        if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`);
        return response.json();
      });
    },

    // 取消支付时的重置逻辑
    handlePayCancel() {
      this.resetPayState();
      this.$emit('cancel-pay'); // 向外抛出取消事件
    },

    // 重置支付状态
    resetPayState() {
      this.showPayModal = false;
      this.payValues = null;
      this.selectedPaymentMethod = 'wechat';
      this.payResult = null;
    },

    // 支付方式变更处理
    handlePaymentMethodChange(method) {
      // 可在此处添加支付方式对应的逻辑（如显示银行选择、优惠活动等）
      console.log('选择的支付方式:', method);
    },
    
  }

}
</script>

<style scoped>
.vaccine-appointment {
  padding: 24px;
  max-width: 800px;
  margin: 0 auto;
}

.page-title {
  text-align: center;
  margin-bottom: 40px;
  color: #2c3e50;
}

.appointment-container {
  background: #fff;
  padding: 24px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

:deep(.ant-form-item-label) {
  text-align: left;
}

.pay-content {
  padding: 24px;
  line-height: 1.8;
}

.pay-amount {
  color: #f5222d;
  font-size: 1.2em;
  font-weight: 600;
}

.payment-method {
  border-top: 1px solid #e8e8e8;
  padding-top: 16px;
}

.pay-icon {
  width: 24px;
  height: 24px;
  margin-right: 8px;
  vertical-align: middle;
}

.pay-result {
  margin-top: 24px;
  padding: 16px;
  border-radius: 4px;
}

.pay-result .anticon {
  font-size: 24px;
  margin-right: 8px;
  vertical-align: middle;
}

.pay-result.success {
  color: #52c41a;
  background: #f6ffed;
}

.pay-result.error {
  color: #ff4d4f;
  background: #fff5f5;
}
</style> 