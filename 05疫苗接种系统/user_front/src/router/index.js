import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import VaccineSites from '../views/VaccineSites.vue'
import Home from '../views/Home.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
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
    path: '/sites',
    name: 'VaccineSites',
    component: VaccineSites,
    meta: { requiresAuth: true }
  },
  {
    path: '/vaccine-appointment',
    name: 'VaccineAppointment',
    component: () => import('../views/VaccineAppointment.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/vaccination-history',
    name: 'VaccinationHistory',
    component: () => import('../views/VaccinationHistory.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/user-center',
    name: 'UserCenter',
    component: () => import('../views/UserCenter.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/vaccine-knowledge',
    name: 'VaccineKnowledge',
    component: () => import('../views/VaccineKnowledge.vue')
  },
  {
    path: '/news/:id',
    name: 'NewsDetail',
    component: () => import('../views/NewsDetail.vue')
  }
]

const router = new VueRouter({
  routes
})

export default router
