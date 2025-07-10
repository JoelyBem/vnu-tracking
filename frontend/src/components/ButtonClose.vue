<script setup>

</script>

<template>
  <button
      @click="$emit('close')"
      class="absolute top-4 right-4 text-gray-500 hover:text-gray-700 transition-colors"
  >
    <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
    </svg>
  </button>
</template>

<style scoped>

</style>