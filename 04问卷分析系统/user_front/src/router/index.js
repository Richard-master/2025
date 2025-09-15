import Vue from 'vue'
import VueRouter from 'vue-router'
import Survey from '../views/Survey.vue'
import Analysis from '../views/Analysis.vue'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import SurveyList from '../views/SurveyList.vue'
import Profile from '../views/Profile.vue'
import Feedback from '../views/Feedback.vue'
import FeedbackHistory from '../views/FeedbackHistory.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    redirect: '/survey-list'
  },
  {
    path: '/survey',
    name: 'Survey',
    component: Survey
  },
  {
    path: '/analysis',
    name: 'Analysis',
    component: Analysis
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
    path: '/survey-list',
    name: 'SurveyList',
    component: SurveyList
  },
  {
    path: '/feedback',
    name: 'Feedback',
    component: Feedback
  },
  {
    path: '/profile',
    name: 'Profile',
    component: Profile
  },
  {
    path: '/feedback-history',
    name: 'FeedbackHistory',
    component: FeedbackHistory
  }
]

const router = new VueRouter({
  routes,
  mode: 'history'
})

export default router
