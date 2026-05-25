<template>
  <div class="space-y-6">
    <div class="bg-white rounded-lg shadow-lg p-6">
      <h1 class="text-3xl font-bold text-gray-900 mb-6">Rules Management</h1>

      <div class="flex flex-col md:flex-row gap-4 mb-6">
        <div class="flex-1 relative">
          <Search class="absolute left-3 top-3 w-5 h-5 text-gray-400" />
          <input v-model="searchTerm" type="text" placeholder="Search rules..." class="w-full pl-10 pr-4 py-2 border border-gray-300 rounded-lg focus:ring-indigo-500 focus:border-transparent" />
        </div>
        <select v-model="statusFilter" class="px-4 py-2 border border-gray-300 rounded-lg focus:ring-indigo-500 focus:border-transparent">
          <option value="ALL">All Status</option>
          <option value="ACTIVE">Active</option>
          <option value="INACTIVE">Inactive</option>
        </select>
      </div>

      <div v-if="loading" class="text-center py-10">Loading rules...</div>
      <div v-else-if="filteredRules.length === 0" class="text-center py-10 text-gray-500">
        <p>No rules found. Create your first rule!</p>
      </div>
      <div v-else class="overflow-x-auto">
        <table class="w-full">
          <thead class="bg-gray-50 border-b">
            <tr>
              <th class="px-6 py-3 text-left text-sm font-semibold">Name</th>
              <th class="px-6 py-3 text-left text-sm font-semibold">Priority</th>
              <th class="px-6 py-3 text-left text-sm font-semibold">Status</th>
              <th class="px-6 py-3 text-left text-sm font-semibold">Executions</th>
              <th class="px-6 py-3 text-left text-sm font-semibold">Actions</th>
            </tr>
          </thead>
          <tbody class="divide-y">
            <tr v-for="rule in filteredRules" :key="rule.id" class="hover:bg-gray-50">
              <td class="px-6 py-4 text-sm font-medium">{{ rule.name }}</td>
              <td class="px-6 py-4 text-sm text-gray-500">{{ rule.priority }}</td>
              <td class="px-6 py-4 text-sm">
                <span :class="`px-3 py-1 rounded-full text-xs font-semibold ${rule.status === 'ACTIVE' ? 'bg-green-100 text-green-800' : 'bg-gray-100 text-gray-800'}`">
                  {{ rule.status }}
                </span>
              </td>
              <td class="px-6 py-4 text-sm text-gray-500">{{ rule.executionCount || 0 }}</td>
              <td class="px-6 py-4 text-sm space-x-3 flex">
                <RouterLink :to="`/rule/${rule.id}`" class="text-blue-600 hover:text-blue-900"><Eye class="w-5 h-5" /></RouterLink>
                <RouterLink :to="`/edit/${rule.id}`" class="text-indigo-600 hover:text-indigo-900"><Edit class="w-5 h-5" /></RouterLink>
                <button @click="toggleStatus(rule.id)" class="text-orange-600 hover:text-orange-900"><Power class="w-5 h-5" /></button>
                <button @click="deleteRule(rule.id)" class="text-red-600 hover:text-red-900"><Trash2 class="w-5 h-5" /></button>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import { Trash2, Edit, Eye, Power, Search } from 'lucide-vue-next'
import ruleAPI from '../api/ruleAPI'

const rules = ref([])
const loading = ref(true)
const searchTerm = ref('')
const statusFilter = ref('ALL')

const filteredRules = computed(() => {
  let filtered = rules.value
  if (searchTerm.value) {
    filtered = filtered.filter(r => r.name.toLowerCase().includes(searchTerm.value.toLowerCase()) || (r.description && r.description.toLowerCase().includes(searchTerm.value.toLowerCase())))
  }
  if (statusFilter.value !== 'ALL') {
    filtered = filtered.filter(r => r.status === statusFilter.value)
  }
  return filtered
})

const fetchRules = async () => {
  try {
    loading.value = true
    const response = await ruleAPI.getAllRules()
    rules.value = response.data
  } catch (error) {
    console.error('Failed to load rules:', error)
  } finally {
    loading.value = false
  }
}

const deleteRule = async (id) => {
  if (window.confirm('Delete this rule?')) {
    try {
      await ruleAPI.deleteRule(id)
      rules.value = rules.value.filter(r => r.id !== id)
    } catch (error) {
      console.error('Failed to delete:', error)
    }
  }
}

const toggleStatus = async (id) => {
  try {
    const response = await ruleAPI.toggleRuleStatus(id)
    const index = rules.value.findIndex(r => r.id === id)
    if (index !== -1) rules.value[index] = response.data
  } catch (error) {
    console.error('Failed to toggle:', error)
  }
}

onMounted(() => fetchRules())
</script>
