import Vue from 'vue';
import Vuex from 'vuex';

Vue.use(Vuex);

export default new Vuex.Store({
  state: {
    userInfo: null,
    isLoggedIn: false,
    selectedCity: 1,
  },
  getters: {
  },
  mutations: {
    setUserInfo(state, userInfo) {
      state.userInfo = userInfo;
    },
    setLoginStatus(state, status) {
      state.isLoggedIn = status;
    },
    updateUserInfo(state, userInfo) {
      state.userInfo = { ...state.userInfo, ...userInfo };
      localStorage.setItem('userInfo', JSON.stringify(state.userInfo));
    },
    setSelectedCity(state, city) {
      console.log('setSelectedCity', city);
      state.selectedCity = city;
      localStorage.setItem('selectedCity', city);
    }
  },
  actions: {
    login({ commit }, userInfo) {
      // 假设登录成功后获取到用户信息
      commit('setUserInfo', userInfo);
      commit('setLoginStatus', true);
    },
    logout({ commit }) {
      // 退出登录，清除用户信息并更新登录状态
      commit('setUserInfo', null);
      commit('setLoginStatus', false);
    },
    updateProfile({ commit }, userInfo) {
      commit('updateUserInfo', userInfo);
    }
  },
  modules: {
  }
});