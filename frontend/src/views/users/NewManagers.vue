<template>
  <div class="min-h-[760px] bg-gray-100 p-8">
    <div class="max-w-5xl min-h-[650px] mx-auto bg-white rounded-lg shadow-md p-8 relative ">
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
                <label class="block text-sm font-medium text-gray-600 mb-1">User name</label>
                <input v-model="form.username" type="text" 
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
        
        <div class="border-l border-gray-300"></div>
        
        <div class="w-1/2 space-y-6">
          <div class="pb-6">
            <div class="space-y-4">
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Identification number</label>
                <input v-model="form.idNumber" type="text" 
                       class="w-full p-2 border-0 border-b border-gray-300 focus:border-blue-500 focus:ring-0">
              </div>             
              <div>
                <label class="block text-sm font-medium text-gray-600 mb-1">Host Agency</label>
                <input v-model="form.hostAgency" type="text" 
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
        username: '',
        sex: 'Male',
        password: '',
        idNumber: '',
        hostAgency: ''
      }
    }
  },
  methods: {
    submitForm() {
      console.log('Form submitted:', this.form)
    }
  }
}
</script>