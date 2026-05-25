<template>
  <nav class="bg-white shadow-lg sticky top-0 z-50">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex justify-between h-16">
        <div class="flex items-center">
          <RouterLink to="/" class="flex items-center space-x-2">
            <Zap class="w-8 h-8 text-indigo-600" />
            <span class="text-2xl font-bold text-indigo-600">RuleEngine</span>
          </RouterLink>
        </div>
        
        <div class="flex items-center space-x-4">
          <RouterLink to="/" class="px-3 py-2 rounded-md text-sm font-medium text-gray-700 hover:text-indigo-600 transition">Rules</RouterLink>
          <RouterLink to="/evaluate" class="px-3 py-2 rounded-md text-sm font-medium text-gray-700 hover:text-indigo-600 transition flex items-center space-x-1">
            <Play class="w-4 h-4" />
            <span>Evaluate</span>
          </RouterLink>
          <RouterLink to="/create" class="px-4 py-2 rounded-lg bg-indigo-600 text-white text-sm font-medium hover:bg-indigo-700 transition flex items-center space-x-1">
            <Plus class="w-4 h-4" />
            <span>Create</span>
          </RouterLink>
        </div>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { RouterLink } from 'vue-router'
import { Zap, Plus, Play } from 'lucide-vue-next'
</script>
