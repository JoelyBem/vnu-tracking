<template>
  <div class="min-h-screen bg-gray-100 p-8">
    <div class="max-w-5xl mx-auto bg-white rounded-lg shadow-md p-8 relative">
      <!-- Bouton Fermer -->
      <button 
        @click="$emit('close')"
        class="absolute top-4 right-4 text-gray-500 hover:text-gray-700 transition-colors"
      >
        <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
        </svg>
      </button>

      <h1 class="text-2xl font-bold mb-8 text-center">Add new voluntary</h1>
      
      <div class="flex flex-row gap-8">
        <!-- Left Column - Personal Info -->
        <div class="w-1/2 space-y-6">
          <div class="pb-6">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">First name</label>
                <input v-model="form.firstName" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Last name</label>
                <input v-model="form.lastName" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">E-mail</label>
                <input v-model="form.email" type="email" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Sex</label>
                <select v-model="form.sex" 
                        class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
                  <option>Male</option>
                  <option>Female</option>
                </select>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Password</label>
                <input v-model="form.password" type="password" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
            </div>
          </div>
        </div>
        
        <!-- Vertical divider - visible on all screens -->
        <div class="border-l border-gray-300"></div>
        
        <!-- Right Column - Professional Info -->
        <div class="w-1/2 space-y-6">
          <div class="pb-6">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Identification number</label>
                <input v-model="form.idNumber" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Regional Unit</label>
                <input v-model="form.regionalUnit" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">EOD Date</label>
                <input v-model="form.eodDate" type="date" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Duration</label>
                <input v-model="form.duration" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Duty Station</label>
                <input v-model="form.dutyStation" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">EOD at Duty Station</label>
                <input v-model="form.eodAtDutyStation" type="date" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Host Agency</label>
                <input v-model="form.hostAgency" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Place of home leave</label>
                <input v-model="form.placeOfHomeLeave" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Manager</label>
                <input v-model="form.manager" type="text" 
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
  </div>
</template>

<script>
export default {
  name: 'AddVoluntaryForm',
  data() {
    return {
      form: {
        firstName: '',
        lastName: '',
        email: '',
        sex: 'Male',
        password: '',
        idNumber: '',
        regionalUnit: '',
        eodDate: '',
        duration: '',
        dutyStation: '',
        eodAtDutyStation: '',
        hostAgency: '',
        placeOfHomeLeave: '',
        manager: ''
      }
    }
  },
  methods: {
    submitForm() {
      console.log('Form submitted:', this.form)
      // Add your form submission logic here
    }
  }
}
</script>