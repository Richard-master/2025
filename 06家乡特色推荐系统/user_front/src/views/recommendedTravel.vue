<template>
    <div class="food-showcase">
      <div v-if="foodItems.length === 0" class="empty-content">
        <img src="https://img.icons8.com/ios-filled/100/cccccc/box-important--v1.png" alt="暂无内容" class="empty-icon" />
        <div class="empty-text">暂无推荐内容</div>
      </div>
      <div v-else>
        <div class="food-container" v-for="(food, index) in foodItems" :key="index">
          <div class="food-card">
            <div class="food-image">
              <img :src="food.featuredCover" :alt="food.featuredTitle">
            </div>
            <div class="food-info">
              <h2 class="food-title">{{ food.featuredTitle }}</h2>
              <div class="rating">
                <span>推荐指数：</span>
                <span class="stars">
                  <span v-for="n in 5" :key="n" class="star" :class="{ 'active': n <= 4 }">★</span>
                </span>
              </div>
              <p class="food-description" v-html="food.featuredContent"></p>
              <button class="details-button" @click="goToCharacterPage(food)">查看详情</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </template>
  
  <script>
  import axios from 'axios'
  import { mapState } from 'vuex';
  export default {
    name: 'FoodShowcase',
    data() {
      return {
        foodItems: []
      }
    },
    computed: {
      ...mapState({
        selectedCity: state => state.selectedCity
      })
    },
    watch: {
      selectedCity(newVal) {
        this.getCharacteristics()
      }
    },
    created() {
      this.getCharacteristics()
    },
    methods: {
      async getCharacteristics() {
        try {
          const response = await axios.get('http://localhost:9999/characteristic/recommend/'+this.$store.state.userInfo.id+"/2",{params:{featuredClassification:2,hometownId:localStorage.getItem('selectedCity')}})
          this.foodItems = response.data
        } catch (error) {
          console.error('获取特色数据失败:', error)
        }
      },
      goToCharacterPage(food) {
        // 假设character页面需要food的id作为参数
        this.$router.push('/character?featuredId=' + food.featuredId + '&featuredClassification=2')
      }
    }
  }
  </script>
  
  <style scoped>
  .food-showcase {
    max-width: 1200px;
    margin: 0 auto;
    padding: 20px;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
  }
  
  .food-container {
    width: 48%;
    margin-bottom: 30px;
  }
  
  .food-card {
    display: flex;
    background-color: #fff;
    border-radius: 4px;
    overflow: hidden;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  }
  
  .food-image {
    width: 40%;
    overflow: hidden;
  }
  
  .food-image img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
  
  .food-info {
    width: 60%;
    padding: 15px;
    display: flex;
    flex-direction: column;
  }
  
  .food-title {
    font-size: 20px;
    font-weight: bold;
    margin: 0 0 10px 0;
    color: #333;
  }
  
  .rating {
    display: flex;
    align-items: center;
    margin-bottom: 10px;
    font-size: 14px;
  }
  
  .stars {
    display: inline-flex;
    margin-left: 5px;
  }
  
  .star {
    color: #ccc;
    margin-right: 2px;
  }
  
  .star.active {
    color: #f0ad4e;
  }
  
  .food-description {
    flex-grow: 1;
    margin: 0 0 15px 0;
    font-size: 14px;
    line-height: 1.5;
    color: #666;
    display: -webkit-box;
    -webkit-line-clamp: 5;
    -webkit-box-orient: vertical;
    overflow: hidden;
    text-overflow: ellipsis;
  }
  
  .details-button {
    align-self: flex-start;
    background-color: #a67c52;
    color: white;
    border: none;
    padding: 8px 15px;
    border-radius: 4px;
    cursor: pointer;
    font-size: 14px;
  }
  
  .details-button:hover {
    background-color: #8c6644;
  }
  
  @media (max-width: 768px) {
    .food-container {
      width: 100%;
    }
  }
  
  .empty-content {
    width: 100%;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 80px 0;
    color: #bbb;
    font-size: 18px;
    background: #faf9f7;
    border-radius: 8px;
    min-height: 300px;
  }
  .empty-icon {
    width: 80px;
    height: 80px;
    margin-bottom: 16px;
    opacity: 0.7;
  }
  .empty-text {
    font-size: 20px;
    color: #999;
    letter-spacing: 2px;
  }
  </style>