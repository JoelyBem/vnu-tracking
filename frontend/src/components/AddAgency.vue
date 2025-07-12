<script setup lang="ts">

import ButtonClose from '@/components/ButtonClose.vue'
import {useAdminApi} from '@/composables/AdminApi'
import {toast} from 'vue3-toastify'
import {ref} from 'vue'

const name = ref(null)

const { addAgency } = useAdminApi()

const submit = () => {
  addAgency(name.value).then(r => {
    toast.success("Agency add with success.")
  }).catch((e => {
    toast.error(e.message)
  }))
}

</script>

<template>
  <div class="max-w-5xl mx-auto bg-white rounded-lg shadow-md p-8 relative h-fit">
    <ButtonClose @click="$emit('close')" />

    <h1 class="mb-8 text-center">Add new agency</h1>

    <div class="flex flex-column">
      <div class="space-y-4">
        <div>
          <label for="" class="block text-sm-font-medium text-gray-600 mb-1">Name</label>
          <input v-model="name" type="text" class="w-full p-2 border-b border-gray-300" />
        </div>
      </div>
    </div>

    <div class="flex justify-center mt-8">
      <button @click="submit"
              class="bg-black text-white py-3 px-12 rounded-lg hover:bg-blue-700 transition-colors font-medium">
        Submit
      </button>
    </div>
  </div>
</template>

<style scoped>

</style>