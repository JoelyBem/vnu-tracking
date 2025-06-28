<script setup>
import {FontAwesomeIcon} from '@fortawesome/vue-fontawesome'
import {faUserGear} from '@fortawesome/free-solid-svg-icons'
import {faUser} from '@fortawesome/free-solid-svg-icons'
import {faUserTie} from '@fortawesome/free-solid-svg-icons'
import {faCalendarDays} from '@fortawesome/free-solid-svg-icons'
import {faCalendarPlus} from '@fortawesome/free-solid-svg-icons'
import {faBars} from '@fortawesome/free-solid-svg-icons'
import {faArrowRightFromBracket} from '@fortawesome/free-solid-svg-icons'
import UnvLogo from '../assets/img/unv_logo.svg'
import {useUser} from '@/stores/user.js'
import router from '@/router/index.js'

const userStore = useUser()

function logout() {
  userStore.logout()
  router.push('/admin/login')
}
</script>

<template>
  <div class="flex h-screen">
    <aside
        class="relative inset-y-0 left-0 w-64 bg-light-blue text-black"
    >
      <div class="py-4 flex flex-col items-center">
        <h2 class="w-36 h-8 rounded-2xl bg-tertiary text-lg font-primary text-center">UNV Tracking</h2>
      </div>
      <nav class="mt-6 ml-4">
        <ul>
          <li class="font-primary">USERS</li>
          <li class="px-4 py-2 hover:bg-tertiary hover:rounded-md">
            <FontAwesomeIcon class="w-5 mr-1" :icon="faUserGear" /><a href="#">Administrators</a>
          </li>
          <li class="px-4 py-2 hover:bg-tertiary hover:rounded-md">
            <FontAwesomeIcon class="w-5 mr-1" :icon="faUser" /><a href="#">Voluntaries</a>
          </li>
          <li class="px-4 py-2 hover:bg-tertiary hover:rounded-md">
            <FontAwesomeIcon class="w-5 mr-1" :icon="faUserTie" /><a href="#">Managers</a>
          </li>
          <li class="font-primary">Leave</li>
          <li class="px-4 py-2 hover:bg-tertiary hover:rounded-md">
            <FontAwesomeIcon class="w-5 mr-1" :icon="faCalendarDays" /><a href="#">History</a>
          </li>
          <li class="px-4 py-2 hover:bg-tertiary hover:rounded-md">
            <FontAwesomeIcon class="w-5 mr-1" :icon="faCalendarPlus" /><a href="#">Pending</a>
          </li>
        </ul>
      </nav>
    </aside>

    <!-- Main Content -->
    <div class="flex-1 flex flex-col text-light-gray">
      <header class="bg-gray-100 h-12 px-4 py-1 shadow-md flex flex-row items-center justify-between">
        <button>
          <FontAwesomeIcon :icon="faBars" />
        </button>
        <div class="h-full">
          <img class="h-full" alt="UNV logo" :src="UnvLogo"/>
        </div>
        <div class="mr-5">
          <span class="underline">joelyrasolofondranohatra@gmail.com</span>
          <button class="ml-2">
            <FontAwesomeIcon @click="logout" :icon="faArrowRightFromBracket" />
          </button>
        </div>
      </header>
    </div>
  </div>
</template>

<style scoped>

</style>