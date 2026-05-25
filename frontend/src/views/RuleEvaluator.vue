<template>
  <div class="space-y-6">
    <div class="bg-white rounded-lg shadow-lg p-8">
      <h1 class="text-3xl font-bold text-gray-900 mb-6">Rule Evaluator</h1>

      <div class="space-y-4 mb-6">
        <div class="flex justify-between items-center mb-4">
          <h2 class="text-lg font-semibold text-gray-900">Context Variables</h2>
          <button @click="addVariable" class="flex items-center gap-2 px-3 py-2 bg-green-600 text-white rounded-lg hover:bg-green-700 text-sm">
            <Plus class="w-4 h-4" />Add Variable
          </button>
        </div>

        <div v-for="(variable, index) in contextVariables" :key="index" class="flex gap-3">
          <input v-model="variable.key" type="text" placeholder="Variable name" class="flex-1 px-4 py-2 border border-gray-300 rounded-lg" />
          <input v-model="variable.value" type="text" placeholder="Value" class="flex-1 px-4 py-2 border border-gray-300 rounded-lg" />
          <button v-if="contextVariables.length > 1" @click="removeVariable(index)" class="px-3 py-2 text-red-600 hover:bg-red-50 rounded-lg">
            <X class="w-5 h-5" />
          </button>
        </div>
      </div>

      <button @click="evaluateAll" :disabled="loading" class="w-full flex items-center justify-center gap-2 px-6 py-3 bg-indigo-600 text-white font-medium rounded-lg hover:bg-indigo-700 disabled:opacity-50">
        <Play class="w-5 h-5" />
        {{ loading ? 'Evaluating...' : 'Evaluate All Rules' }}
      </button>
    </div>

    <div v-if="evaluatedAll && results.length > 0" class="bg-white rounded-lg shadow-lg p-8">
      <h2 class="text-2xl font-bold text-gray-900 mb-6">Results ({{ results.length }})</h2>
      <div class="space-y-4">
        <div v-for="result in results" :key="result.ruleId" :class="`p-4 rounded-lg border-l-4 ${result.success ? (result.conditionMet ? 'bg-green-50 border-green-500' : 'bg-blue-50 border-blue-500') : 'bg-red-50 border-red-500'}`">
          <div class="flex justify-between items-start mb-2">
            <h3 class="font-semibold text-gray-900">{{ result.ruleName }}</h3>
            <span class="text-xs text-gray-500">{{ result.executionTimeMs }}ms</span>
          </div>
          <div v-if="result.success">
            <p class="text-sm text-gray-700 mb-2">Condition Met: <span :class="result.conditionMet ? 'text-green-600 font-semibold' : 'text-gray-600'">{{ result.conditionMet ? 'Yes' : 'No' }}</span></p>
            <p v-if="result.conditionMet && result.actionResult" class="text-sm text-gray-700">Action Result: <span class="font-mono text-indigo-600">{{ result.actionResult }}</span></p>
          </div>
          <p v-else class="text-sm text-red-600">Error: {{ result.errorMessage }}</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Play, Plus, X } from 'lucide-vue-next'
import ruleAPI from '../api/ruleAPI'

const contextVariables = ref([{ key: '', value: '' }])
const results = ref([])
const loading = ref(false)
const evaluatedAll = ref(false)

const addVariable = () => {
  contextVariables.value.push({ key: '', value: '' })
}

const removeVariable = (index) => {
  contextVariables.value.splice(index, 1)
}

const buildContext = () => {
  const context = {}
  contextVariables.value.forEach(variable => {
    if (variable.key.trim()) {
      let value = variable.value
      if (variable.value === 'true') value = true
      else if (variable.value === 'false') value = false
      else if (!isNaN(Number(variable.value))) value = Number(variable.value)
      context[variable.key] = value
    }
  })
  return context
}

const evaluateAll = async () => {
  if (contextVariables.value.every(v => !v.key.trim())) {
    alert('Please add at least one variable')
    return
  }

  try {
    loading.value = true
    const context = buildContext()
    const response = await ruleAPI.evaluateAllRules(context)
    results.value = response.data
    evaluatedAll.value = true
  } catch (error) {
    console.error('Failed to evaluate:', error)
  } finally {
    loading.value = false
  }
}
</script>
