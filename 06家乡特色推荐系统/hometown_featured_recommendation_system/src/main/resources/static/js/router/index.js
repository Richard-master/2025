import { createRouter, createWebHistory } from 'vue-router'
import NewsDetail from '../components/NewsDetail.vue'

const routes = [
  {
    path: '/news/:id',
    name: 'NewsDetail',
    component: NewsDetail
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router 