<script setup>
import calendar from '../assets/img/calendar.png'
import {ref} from 'vue'
import {Api} from '@/api/admin.js'
import {toast} from 'vue3-toastify'
import {useUser} from '@/stores/user.js'
import router from '@/router/index.js'

const email = ref('')
const password = ref('')
const userType = ref('administrator') // Valeur par défaut
const userStore = useUser()

function login(e) {
  e.preventDefault()
  Api.authenticate(email.value, password.value).then((response) => {
    userStore.login(response.data.username, response.data.token)
    // Redirection en fonction du type d'utilisateur sélectionné
    if (userType.value === 'administrator') {
      router.push('/admin/users/administrators')
    } else {
      router.push('/volunteer/users/presence') 
    }
  }).catch(() => {
    toast.error("Wrong e-mail or password.")
  })
}
</script>

<template>
  <div class="grid grid-cols-2">
    <div class="bg-tertiary h-screen flex flex-row justify-center">
        <div class="flex flex-col justify-center">
          <div class="flex justify-center">
            <img class="mb-20" :src="calendar" width="300px" alt="calendar"/>
          </div>
          <div class="flex flex-col content-center items-center justify-center">
            <span class="text-primary font-primary">UNV Day off Tracker: <br/> Your leave, managed.</span>
            <br>
            <span>Track your days off effortlessly.</span>
          </div>
      </div>
    </div>
    <div class="flex flex-col justify-center items-center">
      <div class="flex flex-col w-80 h-80">
        <h1 class="mb-6">Log in</h1>
        <div class="flex flex-col h-fit justify-between">
          <form class="flex flex-col">
            <div class="flex gap-4 mb-4">
              <label class="flex items-center">
                <input 
                  type="radio" 
                  class="mr-2" 
                  value="administrator" 
                  v-model="userType"
                >
                Administrator
              </label>
              <label class="flex items-center">
                <input 
                  type="radio" 
                  class="mr-2" 
                  value="volunteer" 
                  v-model="userType"
                >
                Volunteer
              </label>
            </div>
            
            <label for="email">E-mail</label>
            <input class="shadow-md mt-4 rounded-xs h-10" type="text" name="email" v-model="email" />
            <label class="mt-6" for="password">Password</label>
            <input class="shadow-md mt-4 mb-6 rounded-xs h-10" type="password" name="password" v-model="password" />
            <button @click="login" class="bg-grey text-secondary rounded-[20px] h-12" type="submit"> Log in </button>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
/* Vous pouvez ajouter du style supplémentaire si nécessaire */
input[type="radio"] {
  accent-color: #4f46e5; /* Couleur personnalisée pour les radios */
}
</style>