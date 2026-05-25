import { createRouter, createWebHistory } from 'vue-router'
import RuleList from '../views/RuleList.vue'
import RuleForm from '../views/RuleForm.vue'
import RuleDetail from '../views/RuleDetail.vue'
import RuleEvaluator from '../views/RuleEvaluator.vue'

const routes = [
  { path: '/', name: 'RuleList', component: RuleList },
  { path: '/create', name: 'RuleCreate', component: RuleForm },
  { path: '/edit/:id', name: 'RuleEdit', component: RuleForm, props: true },
  { path: '/rule/:id', name: 'RuleDetail', component: RuleDetail, props: true },
  { path: '/evaluate', name: 'RuleEvaluator', component: RuleEvaluator }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
