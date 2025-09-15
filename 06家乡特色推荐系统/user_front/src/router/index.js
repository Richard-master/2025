import Vue from 'vue'
import Router from 'vue-router'
import Home from '@/views/Home.vue'
import SpecialCuisine from '@/views/SpecialCuisine.vue'
import HometownNews from '../views/HometownNews.vue'
import NewsInfo from '../views/NewsInfo.vue'
import Login from '@/views/Login.vue'
import Register from '@/views/Register.vue'
import RecommendedTravel from '@/views/recommendedTravel.vue'
import RecommendedProducts from '@/views/recommendedProducts.vue'
import Profile from '@/views/Profile.vue'
import Character from '@/views/Character.vue'
Vue.use(Router)

export default new Router({
  mode: 'history',
  base: process.env.BASE_URL,
  routes: [
    {
      path: '/',
      name: 'Home',
      component: Home
    },
    {
      path: '/special-cuisine',
      name: 'SpecialCuisine',
      component: SpecialCuisine
    },
    {
      path: '/hometown-news',
      name: 'HometownNews',
      component: HometownNews
    },
    {
      path: '/news-info',
      name: 'NewsInfo',
      component: NewsInfo
    },
    {
      path: '/login',
      name: 'Login',
      component: Login
    },
    {
      path: '/register',
      name: 'Register',
      component: Register
    },
    {
      path: '/recommended-travel',
      name: 'RecommendedTravel',
      component: RecommendedTravel
    },
    {
      path: '/recommended-products',
      name: 'RecommendedProducts',
      component: RecommendedProducts
    },
    {
      path: '/profile',
      name: 'Profile',
      component: Profile
    },
    {
      path: '/character',
      name: 'Character',
      component: Character
    }
    // 在这里添加其他路由
  ]
})
