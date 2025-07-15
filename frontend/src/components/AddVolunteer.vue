<template>
  <div class="max-w-5xl mx-auto bg-white rounded-lg shadow-md p-8 relative">
      <button
        @click="$emit('close')"
        class="absolute top-4 right-4 text-gray-500 hover:text-gray-700 transition-colors"
      >
        <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
        </svg>
      </button>

      <h1 class="mb-8 text-center">Add new voluntary</h1>

      <div class="flex flex-row gap-8">
        <div class="w-1/2 space-y-6">
          <div class="pb-6">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">First name</label>
                <input v-model="firstName" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Last name</label>
                <input v-model="lastName" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">E-mail</label>
                <input v-model="userName" type="email"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Sex</label>
                <select v-model="sex"
                        class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
                  <option value="M">Male</option>
                  <option value="F">Female</option>
                </select>
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Password</label>
                <input v-model="password" type="password"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
            </div>
          </div>
        </div>

        <div class="border-l border-gray-300"></div>

        <div class="w-1/2 space-y-6">
          <div class="pb-6">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Identification number</label>
                <input v-model="identificationNumber" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Regional Unit</label>
                <input v-model="regionalUnit" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">EOD Date</label>
                <input v-model="eodDate" type="date"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Duration</label>
                <input v-model="duration" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Duty Station</label>
                <input v-model="dutyStation" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">EOD at Duty Station</label>
                <input v-model="eodAtDutyStation" type="date"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Host Agency</label>
                <select v-model="hostAgencyId"
                        class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
                  <option v-for="hostAgency in hostAgencies" :value="hostAgency.id">{{ hostAgency.name }}</option>
                </select>
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Place of home leave</label>
                <input v-model="placeOfHomeLeave" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>

              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Manager</label>
                <input v-model="managerId" type="text"
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="flex justify-center mt-8">
        <button @click="submitForm"
                class="bg-black text-white py-3 px-12 rounded-lg hover:bg-blue-700 transition-colors font-medium">
          Submit
        </button>
      </div>
  </div>
</template>

<script setup lang="ts">
import {onMounted, ref} from 'vue'
import Agency from '@/assets/js/Agency.js'
import {useAdminApi} from '@/composables/AdminApi.js'

const firstName = ref(null);
const lastName = ref(null);
const userName = ref(null);
const sex = ref(null);
const password = ref(null);
const identificationNumber = ref(null);
const regionalUnit = ref(null);
const eodDate = ref(null);
const duration = ref(null);
const dutyStation = ref(null);
const eodAtDutyStation = ref(null);
const hostAgencyId = ref(null);
const placeOfHomeLeave = ref<number | null>(null);
const managerId = ref(null)

const hostAgencies = ref<Agency[]>([]);

const { getAgencies } = useAdminApi()

onMounted(async () => {
  hostAgencies.value = await getAgencies()
})
</script>