<script setup>
import AddManagers from '@/components/AddManager.vue'
import ButtonAdd from '@/components/ButtonAdd.vue'
import { useAdminApi } from '@/composables/AdminApi'
import { ref, onMounted } from 'vue'
import { toast } from 'vue3-toastify'

const showModal = ref(false)
const managers = ref([])
const agencies = ref([])

const hostAgency = ref('')
const identificationNumber = ref('')
const username = ref('')
const firstName = ref('')
const lastName = ref('')
const isActive = ref('Yes')

const { getManagers, getAgencies } = useAdminApi()

const openModal = () => showModal.value = true
const closeModal = () => {
  showModal.value = false
  refreshManagers()
}

const refreshManagers = () => {
  getManagers().then(r => {
    managers.value = r
  }).catch(e => {
    toast.error("An error occurred while loading the managers : " + e.message)
  })
}

const refreshAgencies = () => {
  getAgencies().then(r => {
    agencies.value = r
  }).catch(e => {
    toast.error("An error occurred while loading agencies : " + e.message)
  })
}

onMounted(() => {
  refreshManagers()
  refreshAgencies()
})

const search = () => {
  
}

const clear = () => {
  hostAgency.value = ''
  identificationNumber.value = ''
  username.value = ''
  firstName.value = ''
  lastName.value = ''
  isActive.value = 'Yes'
  refreshManagers()
}
</script>

<template>
  <div class="w-full min-w-full p-5 font-sans bg-gray-50 relative">
    <h1 class="text-gray-800 mb-5 text-2xl font-bold">Managers</h1>

    <div class="bg-white p-5 rounded-md shadow-sm">

      <div class="flex gap-5 mb-4">
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Host Agency</label>
          <select v-model="hostAgency" class="w-full p-2 border border-gray-300 rounded">
            <option value="">All</option>
            <option v-for="agency in agencies" :key="agency.id" :value="agency.name">
              {{ agency.name }}
            </option>
          </select>
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Identification Number</label>
          <input v-model="identificationNumber" type="text" class="w-full p-2 border border-gray-300 rounded" />
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Username</label>
          <input v-model="username" type="text" class="w-full p-2 border border-gray-300 rounded" />
        </div>
      </div>

      <div class="flex gap-5 mb-4">
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">First Name</label>
          <input v-model="firstName" type="text" class="w-full p-2 border border-gray-300 rounded" />
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Last Name</label>
          <input v-model="lastName" type="text" class="w-full p-2 border border-gray-300 rounded" />
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Is Active</label>
          <select v-model="isActive" class="w-full p-2 border border-gray-300 rounded">
            <option>Yes</option>
            <option>No</option>
          </select>
        </div>
      </div>

      <div class="my-5 flex justify-between">
        <div>
          <button @click="search" class="bg-black-01 text-white px-6 py-0.5 rounded mr-2.5">
            Search
          </button>
          <button @click="clear" class="bg-blue-01 text-white px-8 py-0.5 rounded">
            Clear
          </button>
        </div>
        <ButtonAdd @open="openModal">Add</ButtonAdd>
      </div>

      <table class="w-full mt-5 border-collapse">
        <thead>
          <tr>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">ID</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Name</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Username</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Sex</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Host Agency</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="(manager, index) in managers" :key="manager.identificationNumber"
              :class="index % 2 === 0 ? 'bg-bleu-light' : 'bg-gray-50'">
            <td class="p-3 border-b border-gray-300">{{ manager.identificationNumber }}</td>
            <td class="p-3 border-b border-gray-300">{{ manager.firstName }} {{ manager.lastName }}</td>
            <td class="p-3 border-b border-gray-300">{{ manager.userName }}</td>
            <td class="p-3 border-b border-gray-300">{{ manager.sex }}</td>
            <td class="p-3 border-b border-gray-300">{{ manager.hostAgency }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="showModal" class="fixed inset-0 z-50 flex items-center justify-center bg-black/75">
      <AddManagers @close="closeModal" />
    </div>
  </div>
</template>
