import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    user: null,
    isLogin: false
  },
  getters: {
    user: state => state.user,
    isLogin: state => state.isLogin
  },
  mutations: {
    setUser(state, user) {
      state.user = user
    },
    setIsLogin(state, isLogin) {
      state.isLogin = isLogin
    }
  },
  actions: {
    setUser({ commit }, user) {
      commit('setUser', user)
    },
    setIsLogin({ commit }, isLogin) {
      commit('setIsLogin', isLogin)
    }
  },
  modules: {
  }
})
