<script setup lang="ts">

import { toast } from 'vue3-toastify'
import ButtonClose from '@/components/ButtonClose.vue'
import { useAdminApi } from '@/composables/AdminApi'
import {onMounted, ref} from 'vue'
import Agency from '@/assets/js/Agency.js'

const { addManager } = useAdminApi()

const firstName = ref(null);
const lastName = ref(null);
const userName = ref(null);
const sex = ref(null);
const password = ref(null);
const identificationNumber = ref(null);
const hostAgencyId = ref(null);
const hostAgencies = ref<Agency[]>([]);

const { getAgencies } = useAdminApi()

onMounted(async () => {
  hostAgencies.value = await getAgencies()
})

const submit = () => {
  addManager(
    firstName.value,
    lastName.value,
    userName.value,
    sex.value,
    Number(identificationNumber.value),
    password.value,
    hostAgencyId.value
  )
    .then(() => toast.success("Manager added with success."))
    .catch((e) => toast.error(e.message))
}


</script>

<template>
  <div class="min-h-[760px] bg-gray-100 p-8">
    <div class="max-w-5xl min-h-[650px] mx-auto bg-white rounded-lg shadow-md p-8 relative">
      <ButtonClose @click="$emit('close')" />
      <h1 class="text-2xl font-bold mb-8 text-center">Add new manager</h1>

      <div class="flex flex-row gap-8">
        <div class="w-1/2 space-y-6">
          <div class="space-y-4">
            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">First name</label>
              <input v-model="firstName" type="text" class="w-full p-2 border-b border-gray-300" />
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">Last name</label>
              <input v-model="lastName" type="text" class="w-full p-2 border-b border-gray-300" />
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">User name</label>
              <input v-model="userName" type="text" class="w-full p-2 border-b border-gray-300" />
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">Sex</label>
              <select v-model="sex" class="w-full p-2 border-b border-gray-300">
                <option value="">-- Select --</option>
                <option value="MALE">Male</option>
                <option value="FEMALE">Female</option>
              </select>
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">Password</label>
              <input v-model="password" type="password" class="w-full p-2 border-b border-gray-300" />
            </div>
          </div>
        </div>

        <div class="border-l border-gray-300"></div>

        <div class="w-1/2 space-y-6">
          <div class="space-y-4">
            <div>
              <label class="block text-sm font-medium text-gray-600 mb-1">Identification number</label>
              <input v-model="identificationNumber" type="text" class="w-full p-2 border-b border-gray-300" />
            </div>

            <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Host Agency</label>
                <select v-model="hostAgencyId"
                        class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
                  <option v-for="hostAgency in hostAgencies" :value="hostAgency.id">{{ hostAgency.name }}</option>
                </select>
            </div>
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
  </div>
</template>
