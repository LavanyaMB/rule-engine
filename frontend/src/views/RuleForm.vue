<template>
  <div class="bg-white rounded-lg shadow-lg p-8 max-w-2xl mx-auto">
    <h1 class="text-3xl font-bold text-gray-900 mb-6">{{ id ? 'Edit Rule' : 'Create New Rule' }}</h1>

    <form @submit.prevent="handleSubmit" class="space-y-6">
      <div>
        <label class="block text-sm font-medium text-gray-700 mb-2">Rule Name *</label>
        <input v-model="formData.name" type="text" placeholder="e.g., High Value Order" class="w-full px-4 py-2 border border-gray-300 rounded-lg" required />
      </div>

      <div>
        <label class="block text-sm font-medium text-gray-700 mb-2">Description</label>
        <textarea v-model="formData.description" placeholder="Describe what this rule does..." rows="3" class="w-full px-4 py-2 border border-gray-300 rounded-lg" />
      </div>

      <div>
        <label class="block text-sm font-medium text-gray-700 mb-2">Condition (SpEL) *</label>
        <textarea v-model="formData.condition" placeholder='e.g., #amount > 10000' rows="4" class="w-full px-4 py-2 border border-gray-300 rounded-lg font-mono text-sm" required />
        <p class="mt-2 text-xs text-gray-500">Spring Expression Language (SpEL)</p>
      </div>

      <div>
        <label class="block text-sm font-medium text-gray-700 mb-2">Action (SpEL) *</label>
        <textarea v-model="formData.action" placeholder='e.g., "Apply discount"' rows="4" class="w-full px-4 py-2 border border-gray-300 rounded-lg font-mono text-sm" required />
        <p class="mt-2 text-xs text-gray-500">Executed when condition is true</p>
      </div>

      <div class="grid grid-cols-2 gap-4">
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">Priority</label>
          <input v-model.number="formData.priority" type="number" min="1" max="100" class="w-full px-4 py-2 border border-gray-300 rounded-lg" />
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 mb-2">Status</label>
          <select v-model="formData.status" class="w-full px-4 py-2 border border-gray-300 rounded-lg">
            <option value="ACTIVE">Active</option>
            <option value="INACTIVE">Inactive</option>
            <option value="ARCHIVED">Archived</option>
          </select>
        </div>
      </div>

      <div class="flex gap-4">
        <button type="submit" :disabled="submitting" class="flex-1 px-6 py-3 bg-indigo-600 text-white font-medium rounded-lg hover:bg-indigo-700 disabled:opacity-50">
          {{ submitting ? 'Saving...' : (id ? 'Update' : 'Create') }}
        </button>
        <RouterLink to="/" class="flex-1 px-6 py-3 bg-gray-200 text-gray-900 font-medium rounded-lg hover:bg-gray-300 text-center">Cancel</RouterLink>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { RouterLink } from 'vue-router'
import ruleAPI from '../api/ruleAPI'

const props = defineProps({ id: [String, Number] })
const router = useRouter()
const submitting = ref(false)

const formData = ref({
  name: '',
  description: '',
  condition: '',
  action: '',
  priority: 1,
  status: 'ACTIVE',
})

const isEditMode = computed(() => !!props.id)

const fetchRule = async () => {
  if (!isEditMode.value) return
  try {
    const response = await ruleAPI.getRuleById(Number(props.id))
    Object.assign(formData.value, response.data)
  } catch (error) {
    console.error('Failed to load rule:', error)
    router.push('/')
  }
}

const handleSubmit = async () => {
  if (!formData.value.name || !formData.value.condition || !formData.value.action) {
    alert('Please fill required fields')
    return
  }
  try {
    submitting.value = true
    if (isEditMode.value) {
      await ruleAPI.updateRule(Number(props.id), formData.value)
    } else {
      await ruleAPI.createRule(formData.value)
    }
    router.push('/')
  } catch (error) {
    console.error('Failed to save:', error)
  } finally {
    submitting.value = false
  }
}

fetchRule()
</script>
