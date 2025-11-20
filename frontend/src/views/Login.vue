<script setup>
import calendar from '../assets/img/calendar.png'
import {ref} from 'vue'
import {Api} from '@/api/admin.js'
import {toast} from 'vue3-toastify'
import {useUser} from '@/stores/user.js'
import router from '@/router/index.js'
import {Type} from '@/assets/js/AccountType.js'

const email = ref('')
const password = ref('')
const userStore = useUser()
const accountType = ref(null)

function login(e) {
  e.preventDefault()
  Api.authenticate(email.value, password.value).then((response) => {
    if (!Object.values(Type).includes(accountType.value)) {
      return
    }
    userStore.login(response.data.username, response.data.token, accountType.value)
    if (accountType.value === Type.ADMINISTRATOR) {
      router.push('/admin/users/administrators')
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
            <label for="email">E-mail</label>
            <input class="shadow-md mt-4 rounded-xs h-10" type="text" name="email" v-model="email" />
            <label class="mt-6" for="password">Password</label>
            <input class="shadow-md mt-4 mb-6 rounded-xs h-10" type="password" name="password" v-model="password" />
            <label class="mt-6" for="Account type">Account</label>
            <select class="shadow-md mt-4 mb-6 rounded-xs h-10" v-model="accountType">
              <option :value="Type.ADMINISTRATOR" selected>{{ Type.ADMINISTRATOR }}</option>
              <option :value="Type.VOLUNTEER">{{ Type.VOLUNTEER }}</option>
            </select>
            <button @click="login" class="bg-grey text-secondary rounded-[20px] h-12" type="submit"> Log in </button>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>

</style>