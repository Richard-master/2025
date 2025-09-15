<template>
  <div class="analysis-container">
    <a-row :gutter="16">
      <a-col :span="24">
        <a-card class="analysis-card">
          <h2 class="section-title">问卷统计分析</h2>
          <a-row :gutter="16">
            <a-col :span="8">
              <a-statistic
                title="总提交数"
                :value="statistics.totalSubmissions"
                style="margin-right: 50px"
              >
                <template #suffix>
                  <a-icon type="form" />
                </template>
              </a-statistic>
            </a-col>
            <a-col :span="8">
              <a-statistic
                title="今日提交"
                :value="statistics.todaySubmissions"
                style="margin-right: 50px"
              >
                <template #suffix>
                  <a-icon type="rise" />
                </template>
              </a-statistic>
            </a-col>
            <a-col :span="8">
              <a-statistic
                title="平均满意度评分"
                :value="statistics.avgSatisfactionScore"
                :precision="1"
                suffix="分"
              >
                <template #suffix>
                  <a-icon type="star" theme="filled" style="color: #faad14" />
                </template>
              </a-statistic>
            </a-col>
          </a-row>
        </a-card>
      </a-col>
    </a-row>

    <a-row :gutter="16" style="margin-top: 16px">
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>年龄分布</h3>
          <div ref="ageChart" style="height: 300px"></div>
        </a-card>
      </a-col>
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>推荐意愿分布</h3>
          <div ref="recommendChart" style="height: 300px"></div>
        </a-card>
      </a-col>
    </a-row>

    <a-row :gutter="16" style="margin-top: 16px">
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>关注点分析</h3>
          <div ref="concernChart" style="height: 300px"></div>
        </a-card>
      </a-col>
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>满意度趋势</h3>
          <div ref="trendChart" style="height: 300px"></div>
        </a-card>
      </a-col>
    </a-row>

    <a-row :gutter="16" style="margin-top: 16px">
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>满意度分布</h3>
          <div ref="satisfactionChart" style="height: 300px"></div>
        </a-card>
      </a-col>
      <a-col :span="12">
        <a-card class="analysis-card">
          <h3>产品特性偏好</h3>
          <div ref="preferenceChart" style="height: 300px"></div>
        </a-card>
      </a-col>
    </a-row>

    <a-row style="margin-top: 16px">
      <a-col :span="24">
        <a-card class="analysis-card">
          <h3>用户反馈词云</h3>
          <div ref="wordCloudChart" style="height: 400px"></div>
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import 'echarts-wordcloud'

export default {
  name: 'Analysis',
  data() {
    return {
      statistics: {
        totalSubmissions: 0,
        todaySubmissions: 0,
        avgSatisfactionScore: 0
      },
      charts: {
        age: null,
        recommend: null,
        concern: null,
        trend: null,
        satisfaction: null,
        preference: null,
        wordCloud: null
      }
    }
  },
  mounted() {
    this.loadData()
    this.initCharts()
    
    // 添加窗口大小改变时的图表自适应
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    // 移除事件监听
    window.removeEventListener('resize', this.handleResize)
    // 销毁图表实例
    Object.values(this.charts).forEach(chart => {
      if (chart) {
        chart.dispose()
      }
    })
  },
  methods: {
    loadData() {
      // 从localStorage获取数据
      const surveys = JSON.parse(localStorage.getItem('surveys') || '[]')
      
      // 计算基础统计数据
      this.statistics.totalSubmissions = surveys.length
      this.statistics.todaySubmissions = surveys.filter(s => {
        const today = new Date().toISOString().split('T')[0]
        return s.submitTime.startsWith(today)
      }).length
      
      // 计算平均满意度评分
      const satisfactionScores = surveys.map(s => Number(s.question_1))
      this.statistics.avgSatisfactionScore = satisfactionScores.length > 0
        ? (satisfactionScores.reduce((a, b) => a + b, 0) / satisfactionScores.length).toFixed(1)
        : 0
    },
    handleResize() {
      Object.values(this.charts).forEach(chart => {
        if (chart) {
          chart.resize()
        }
      })
    },
    initCharts() {
      this.initAgeChart()
      this.initRecommendChart()
      this.initConcernChart()
      this.initTrendChart()
      this.initSatisfactionChart()
      this.initPreferenceChart()
      this.initWordCloudChart()
    },
    initAgeChart() {
      this.charts.age = echarts.init(this.$refs.ageChart)
      this.charts.age.setOption({
        title: {
          text: '用户年龄分布',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          data: ['18岁以下', '18-25岁', '26-35岁', '36-45岁', '45岁以上']
        },
        series: [
          {
            type: 'pie',
            radius: '50%',
            data: [
              { value: 15, name: '18岁以下' },
              { value: 45, name: '18-25岁' },
              { value: 65, name: '26-35岁' },
              { value: 35, name: '36-45岁' },
              { value: 20, name: '45岁以上' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      })
    },
    initRecommendChart() {
      this.charts.recommend = echarts.init(this.$refs.recommendChart)
      this.charts.recommend.setOption({
        title: {
          text: '推荐意愿分布',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: ['一定会推荐', '可能会推荐', '不确定', '可能不会推荐', '一定不会推荐']
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: [120, 200, 150, 80, 70],
            type: 'bar',
            showBackground: true,
            backgroundStyle: {
              color: 'rgba(180, 180, 180, 0.2)'
            }
          }
        ]
      })
    },
    initConcernChart() {
      this.charts.concern = echarts.init(this.$refs.concernChart)
      this.charts.concern.setOption({
        title: {
          text: '用户关注点分析',
          left: 'center'
        },
        tooltip: {
          trigger: 'item'
        },
        radar: {
          indicator: [
            { name: '功能完整性', max: 100 },
            { name: '使用便捷性', max: 100 },
            { name: '界面设计', max: 100 },
            { name: '性能速度', max: 100 },
            { name: '安全性', max: 100 },
            { name: '售后服务', max: 100 }
          ]
        },
        series: [
          {
            type: 'radar',
            data: [
              {
                value: [85, 90, 88, 82, 95, 86],
                name: '用户关注度'
              }
            ]
          }
        ]
      })
    },
    initTrendChart() {
      this.charts.trend = echarts.init(this.$refs.trendChart)
      this.charts.trend.setOption({
        title: {
          text: '满意度趋势',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis'
        },
        xAxis: {
          type: 'category',
          data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
        },
        yAxis: {
          type: 'value',
          max: 5,
          min: 0
        },
        series: [
          {
            data: [4.2, 4.3, 4.1, 4.4, 4.5, 4.3, 4.6],
            type: 'line',
            smooth: true
          }
        ]
      })
    },
    initSatisfactionChart() {
      this.charts.satisfaction = echarts.init(this.$refs.satisfactionChart)
      this.charts.satisfaction.setOption({
        title: {
          text: '用户满意度分布',
          left: 'center'
        },
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '满意度',
            type: 'pie',
            radius: '50%',
            data: [
              { value: 235, name: '非常满意' },
              { value: 274, name: '满意' },
              { value: 310, name: '一般' },
              { value: 135, name: '不满意' },
              { value: 48, name: '非常不满意' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      })
    },
    initPreferenceChart() {
      this.charts.preference = echarts.init(this.$refs.preferenceChart)
      this.charts.preference.setOption({
        title: {
          text: '产品特性偏好分析',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        xAxis: {
          type: 'category',
          data: ['界面设计', '功能完善', '使用便捷', '客户服务']
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: [820, 932, 901, 934],
            type: 'bar',
            showBackground: true,
            backgroundStyle: {
              color: 'rgba(180, 180, 180, 0.2)'
            }
          }
        ]
      })
    },
    initWordCloudChart() {
      this.charts.wordCloud = echarts.init(this.$refs.wordCloudChart)
      this.charts.wordCloud.setOption({
        title: {
          text: '用户反馈关键词',
          left: 'center'
        },
        tooltip: {},
        series: [{
          type: 'wordCloud',
          shape: 'circle',
          left: 'center',
          top: 'center',
          width: '70%',
          height: '80%',
          right: null,
          bottom: null,
          sizeRange: [12, 60],
          rotationRange: [-90, 90],
          rotationStep: 45,
          gridSize: 8,
          drawOutOfBound: false,
          textStyle: {
            fontFamily: 'sans-serif',
            fontWeight: 'bold',
            color: function () {
              return 'rgb(' + [
                Math.round(Math.random() * 160),
                Math.round(Math.random() * 160),
                Math.round(Math.random() * 160)
              ].join(',') + ')'
            }
          },
          emphasis: {
            focus: 'self',
            textStyle: {
              shadowBlur: 10,
              shadowColor: '#333'
            }
          },
          data: [
            { name: '界面', value: 867 },
            { name: '功能', value: 785 },
            { name: '体验', value: 734 },
            { name: '速度', value: 632 },
            { name: '设计', value: 590 },
            { name: '服务', value: 532 },
            { name: '响应', value: 432 },
            { name: '简单', value: 382 },
            { name: '便捷', value: 312 },
            { name: '创新', value: 235 }
          ]
        }]
      })
    }
  }
}
</script>

<style scoped>
.analysis-container {
  padding: 24px;
}

.analysis-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  background: white;
  transition: all 0.3s;
}

.analysis-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
}

.section-title {
  font-size: 24px;
  color: #1890ff;
  text-align: center;
  margin-bottom: 24px;
}

h3 {
  color: #001529;
  margin-bottom: 16px;
  text-align: center;
  font-size: 18px;
}

:deep(.ant-statistic-title) {
  font-size: 16px;
  color: #666;
}

:deep(.ant-statistic-content) {
  font-size: 24px;
  color: #1890ff;
}

:deep(.ant-card-body) {
  padding: 24px;
}
</style> 