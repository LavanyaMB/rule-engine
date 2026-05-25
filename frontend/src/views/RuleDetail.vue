<template>
  <div class="space-y-6">
    <RouterLink to="/" class="flex items-center gap-2 text-indigo-600 hover:text-indigo-900"><ArrowLeft class="w-5 h-5" />Back to Rules</RouterLink>

    <div v-if="loading" class="text-center py-10">Loading...</div>
    <div v-else-if="!rule" class="text-center py-10 text-red-600">Rule not found</div>
    <div v-else class="bg-white rounded-lg shadow-lg p-8">
      <div class="flex justify-between items-start mb-6">
        <div>
          <h1 class="text-3xl font-bold text-gray-900">{{ rule.name }}</h1>
          <p class="text-gray-600 mt-2">{{ rule.description }}</p>
        </div>
        <div class="flex gap-2">
          <RouterLink :to="`/edit/${rule.id}`" class="p-2 text-indigo-600 hover:bg-indigo-50 rounded-lg"><Edit class="w-6 h-6" /></RouterLink>
          <button @click="deleteRule" class="p-2 text-red-600 hover:bg-red-50 rounded-lg"><Trash2 class="w-6 h-6" /></button>
        </div>
      </div>

      <div class="grid grid-cols-2 gap-6 mb-8">
        <div>
          <p class="text-sm text-gray-600 mb-2">Priority</p>
          <p class="text-2xl font-semibold text-indigo-600">{{ rule.priority }}</p>
        </div>
        <div>
          <p class="text-sm text-gray-600 mb-2">Status</p>
          <span :class="`inline-block px-3 py-1 rounded-full text-sm font-semibold ${rule.status === 'ACTIVE' ? 'bg-green-100 text-green-800' : 'bg-gray-100 text-gray-800'}`">{{ rule.status }}</span>
        </div>
        <div>
          <p class="text-sm text-gray-600 mb-2">Execution Count</p>
          <p class="text-2xl font-semibold">{{ rule.executionCount || 0 }}</p>
        </div>
      </div>

      <div class="space-y-6">
        <div>
          <h2 class="text-lg font-semibold text-gray-900 mb-3">Condition</h2>
          <div class="bg-gray-50 p-4 rounded-lg border border-gray-200">
            <pre class="text-sm text-gray-900 font-mono whitespace-pre-wrap break-words">{{ rule.condition }}</pre>
          </div>
        </div>

        <div>
          <h2 class="text-lg font-semibold text-gray-900 mb-3">Action</h2>
          <div class="bg-gray-50 p-4 rounded-lg border border-gray-200">
            <pre class="text-sm text-gray-900 font-mono whitespace-pre-wrap break-words">{{ rule.action }}</pre>
          </div>
        </div>
      </div>

      <div class="mt-8 pt-8 border-t border-gray-200">
        <p class="text-sm text-gray-600 mb-1">Created: {{ rule.createdAt ? new Date(rule.createdAt).toLocaleString() : 'N/A' }}</p>
        <p class="text-sm text-gray-600">Updated: {{ rule.updatedAt ? new Date(rule.updatedAt).toLocaleString() : 'N/A' }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { RouterLink } from 'vue-router'
import { ArrowLeft, Edit, Trash2 } from 'lucide-vue-next'
import ruleAPI from '../api/ruleAPI'

const props = defineProps({ id: [String, Number] })
const router = useRouter()
const rule = ref(null)
const loading = ref(true)

const fetchRule = async () => {
  try {
    loading.value = true
    const response = await ruleAPI.getRuleById(Number(props.id))
    rule.value = response.data
  } catch (error) {
    console.error('Failed to load rule:', error)
    router.push('/')
  } finally {
    loading.value = false
  }
}

const deleteRule = async () => {
  if (window.confirm('Delete this rule?')) {
    try {
      await ruleAPI.deleteRule(Number(props.id))
      router.push('/')
    } catch (error) {
      console.error('Failed to delete:', error)
    }
  }
}

onMounted(() => fetchRule())
</script>
