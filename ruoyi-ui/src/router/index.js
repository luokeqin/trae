
import { createRouter, createWebHistory } from 'vue-router'
import Personnel from '@/views/Personnel.vue'

const routes = [
  {
    path: '/',
    name: 'Personnel',
    component: Personnel
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
