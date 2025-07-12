<script setup lang="ts">

import ButtonAdd from '@/components/ButtonAdd.vue'
import AddAgency from '@/components/AddAgency.vue'
import {onMounted, ref} from 'vue'
import {useAdminApi} from '@/composables/AdminApi'
import {toast} from 'vue3-toastify'

const showModal = ref(false)
const agencies = ref([])

const openModal = () => {
  showModal.value = true;
}

const closeModal = () => {
  showModal.value = false;
  refreshAgencies();
}

const { getAgencies } = useAdminApi()

const refreshAgencies = () => {
  getAgencies().then(r => {
    agencies.value = r
  }).catch(e => {
    toast.error(e.message)
  })
}

onMounted(() => {
  refreshAgencies()
})
</script>

<template>
  <div class="w-full min-w-full p-5 font-sans bg-gray-50 relative">
    <h1 class="mb-5">Agencies</h1>

    <div class="bg-white p-5 rounded-md shadow-sm">
      <div class="my-5 flex justify-end">
        <ButtonAdd @open="openModal" > Add </ButtonAdd>
      </div>

      <table class="w-full mt-5 border-collapse">
        <thead>
        <tr>
          <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Id</th>
          <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Name</th>
          <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Action</th>
        </tr>
        </thead>
        <tbody>

          <tr
              v-for="(agency, index) in agencies"
              :key="agency.id"
              :class="index % 2 === 0 ? 'bg-bleu-light' : 'bg-gray-50'"
          >
            <td class="p-3 border-b border-gray-300">{{ agency.id }}</td>
            <td class="p-3 border-b border-gray-300">{{ agency.name }}</td>
            <td></td>
          </tr>
        </tbody>
      </table>
    </div>
    <div v-if="showModal" class="fixed inset-0 z-50 flex flex-items-center bg-black/75 flex flex-col justify-center">
      <AddAgency @close="closeModal" />
    </div>
  </div>
</template>

<style scoped>

</style>