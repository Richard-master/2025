import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import { 
  Button, 
  Input, 
  Icon, 
  Card, 
  Tabs, 
  Form,
  List,
  Message,
  DatePicker,
  TimePicker,
  Checkbox,
  Carousel,
  Radio,  
  Modal
} from 'ant-design-vue'
import 'ant-design-vue/dist/antd.css'

Vue.config.productionTip = false

// 注册组件
Vue.use(Button)
Vue.use(Input)
Vue.use(Icon)
Vue.use(Card)
Vue.use(Tabs)
Vue.use(Form)
Vue.use(List)
Vue.use(DatePicker)
Vue.use(TimePicker)
Vue.use(Checkbox)
Vue.use(Carousel)
Vue.use(Radio)
Vue.use(Modal)
// 注册全局方法
Vue.prototype.$message = Message

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
