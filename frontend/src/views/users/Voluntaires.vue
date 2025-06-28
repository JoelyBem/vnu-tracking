<script>
import Popup from '@/views/users/Popup.vue'

export default {
  components: {
    Popup,
  },
  data() {
    return {
      showPopup: false,
      hostAgency: 'Agency A',
      dutyStation: '',
      firstName: '',
      lastName: '',
      isActive: 'Yes',
      agencies: ['Agency A', 'Agency B', 'Agency C', 'Agency D', 'Agency E', 'Agency F', 'Agency G', 'Agency H'],
      volunteers: [
        { name: 'John Doe', id: '123456', sex: 'Male', hostAgency: 'Agency A', dutyStation: 'Agency A' },
        { name: 'Bob Johnson', id: '789012', sex: 'Male', hostAgency: 'Agency C', dutyStation: 'Agency C' },
        { name: 'Alice Smith', id: '654321', sex: 'Female', hostAgency: 'Agency B', dutyStation: 'Agency B' },
        { name: 'Noah Wilson', id: '901234', sex: 'Male', hostAgency: 'Agency E', dutyStation: 'Agency E' },
        { name: 'Emma Brown', id: '345678', sex: 'Female', hostAgency: 'Agency D', dutyStation: 'Agency D' },
        { name: 'Liam Martinez', id: '135790', sex: 'Male', hostAgency: 'Agency G', dutyStation: 'Agency G' },
        { name: 'Olivia Garcia', id: '567890', sex: 'Female', hostAgency: 'Agency F', dutyStation: 'Agency F' },
        { name: 'Sophia', id: '246801', sex: 'Female', hostAgency: 'Agency H', dutyStation: 'Agency H' }
      ]
    }
  },
  methods: {
    search() {
      console.log('Search clicked');
    },
    clear() {
      this.hostAgency = 'Agency A';
      this.dutyStation = '';
      this.firstName = '';
      this.lastName = '';
      this.isActive = 'Yes';
      console.log('Clear clicked');
    },
    openPopup() {
      this.showPopup = true;
      document.body.style.overflow = 'hidden';
    },
    closePopup() {
      this.showPopup = false;
      document.body.style.overflow = '';
    }
  }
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
            <option>Yes</option>
            <option>No</option>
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
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">Name</th>
            <th class="p-3 text-left bg-gray-100 border-b border-gray-300">ID</th>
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
            <td class="p-3 border-b border-gray-300">{{ volunteer.name }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.id }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.sex }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.hostAgency }}</td>
            <td class="p-3 border-b border-gray-300">{{ volunteer.dutyStation }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Popup avec fond très clair -->
    <div v-if="showPopup" class="fixed inset-0 z-50 flex items-center justify-center">
          <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
          </svg>
        <Popup @close="closePopup" />
      </div>
  </div>
</template>