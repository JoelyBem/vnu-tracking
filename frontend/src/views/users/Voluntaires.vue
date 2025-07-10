<script setup lang="ts">
import AddVolunteer from '@/components/AddVolunteer.vue'
import {onMounted, ref} from 'vue'
import {useAdminApi} from '@/composables/AdminApi.js'

const showPopup = ref(false);
const hostAgency = ref(null)
const dutyStation = ref(null);
const firstName = ref(null);
const lastName = ref(null);
const isActive = ref('ALL');
const agencies = ref([]);
const volunteers = ref([]);

const { getVolunteers } = useAdminApi()

onMounted(() => {
  getVolunteers().then(r => {
    volunteers.value = r
  })
})

const search = () => {
  getVolunteers(firstName.value || null, lastName.value || null, isActive.value, dutyStation.value || null)
      .then(r => {
        volunteers.value = r
      })
}

const clear = () => {
  firstName.value = null
  lastName.value = null
  isActive.value = 'ALL'
  dutyStation.value = null
}

const openPopup = () => {
  showPopup.value = true;
}

const closePopup = () => {
  showPopup.value = false;
}

</script>

<template>
  <div class="w-full min-w-full p-5 font-sans bg-gray-50 relative">
    <h1 class="text-gray-800 mb-5 text-2xl font-bold">Voluntaires</h1>
    
    <div class="bg-white p-5 rounded-md shadow-sm">
      <div class="flex gap-5 mb-4">
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Host Agency</label>
          <select 
            v-model="hostAgency"
            class="w-full p-2 border border-gray-300 rounded"
          >
            <option v-for="agency in agencies" :key="agency" :value="agency">{{ agency }}</option>
          </select>
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Duty Station</label>
          <input 
            v-model="dutyStation" 
            type="text"
            class="w-full p-2 border border-gray-300 rounded"
          >
        </div>
      </div>
      
      <div class="flex gap-5 mb-4">
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">First Name</label>
          <input 
            v-model="firstName" 
            type="text"
            class="w-full p-2 border border-gray-300 rounded"
          >
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Last Name</label>
          <input 
            v-model="lastName" 
            type="text"
            class="w-full p-2 border border-gray-300 rounded"
          >
        </div>
        <div class="flex-1 max-w-[300px]">
          <label class="block mb-1 font-bold">Is Active</label>
          <select 
            v-model="isActive"
            class="w-full p-2 border border-gray-300 rounded"
          >
            <option value="ALL" selected>All</option>
            <option value="YES">Yes</option>
            <option value="NO">No</option>
          </select>
        </div>
      </div>
      
      <div class="my-5 flex justify-between">
        <div>
          <button 
            @click="search" 
            class="bg-black-01 text-white px-6 py-0.5 rounded mr-2.5"
          >
            Search
          </button>
          <button 
            @click="clear" 
            class="bg-blue-01 text-white px-8 py-0.5 rounded"
          >
            Clear
          </button>
        </div>
        <button 
          @click="openPopup" 
          class="bg-green-01 text-white px-10 py-0.5 rounded"
        >
          Add
        </button>
      </div>
      
      <table class="w-full mt-5 border-collapse">
        <thead>
          <tr>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Identification Number</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">First name</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Last name</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Sex</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Host Agency</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Duty Station</th>
          </tr>
        </thead>
        <tbody>
          <tr 
            v-for="(volunteer, index) in volunteers" 
            :key="volunteer.id" 
            :class="index % 2 === 0 ? 'bg-bleu-light' : 'bg-gray-50'"
          >
            <td class="p-3 border-b border-gray-300">{{ volunteer.identificationNumber }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.firstName }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.lastName }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.sex }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.hostAgency }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.dutyStation }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div v-if="showPopup" class="fixed inset-0 z-50 flex items-center justify-center bg-black/75">
          <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
          </svg>
        <AddVolunteer @close="closePopup" />
      </div>
  </div>
</template>