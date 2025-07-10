<script setup>


</script>

<template>
  <button
      @click="$emit('open')"
      class="bg-green-01 text-white px-10 py-0.5 rounded"
  >
    <slot />
  </button>
</template>

<style scoped>

</style>