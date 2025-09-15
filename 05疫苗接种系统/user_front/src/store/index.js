import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    user: null,
    isLoggedIn: false,
  },
  getters: {
    user: state => state.user,
    isLoggedIn: state => state.isLoggedIn,
  },
  mutations: {
    setUser(state, user) {
      console.log('设置用户信息:', user)
      state.user = user
    },
    setIsLoggedIn(state, isLoggedIn) {
      state.isLoggedIn = isLoggedIn
    },
  },
  actions: {
    login({ commit }, userInfo) {
      console.log('登录信息:', userInfo)
      commit('setUser', userInfo)
      commit('setIsLoggedIn', true)
    },
    logout({ commit }) {
      commit('setUser', null)
      commit('setIsLoggedIn', false)
      localStorage.removeItem('isLoggedIn')
      localStorage.removeItem('vaccinationUserInfo')
    },
  },
  modules: {
  }
})
