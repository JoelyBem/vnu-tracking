<script setup>
import { ref } from 'vue';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome';
import {
  faUserGear,
  faUser,
  faUserTie,
  faCalendarDays,
  faCalendarPlus,
  faBars,
  faArrowRightFromBracket
} from '@fortawesome/free-solid-svg-icons';
import UnvLogo from '../assets/img/unv_logo.svg';

const isSidebarCollapsed = ref(false);
const areIconsExpanded = ref(false);
const activeMenuItem = ref(null);

const toggleSidebar = () => {
  isSidebarCollapsed.value = !isSidebarCollapsed.value;
  areIconsExpanded.value = !areIconsExpanded.value;
};

const setActiveItem = (itemName) => {
  activeMenuItem.value = itemName;
};
</script>

<template>
  <div class="flex h-screen">
    <!-- Sidebar -->
    <aside
      class="relative inset-y-0 left-0 bg-light-blue text-black transition-all duration-300 ease-in-out flex flex-col"
      :class="isSidebarCollapsed ? 'w-20' : 'w-64'"
    >
      <!-- Logo -->
      <div class="py-4 flex flex-col items-center">
        <template v-if="!isSidebarCollapsed">
          <h2 class="w-36 h-8 rounded-2xl bg-tertiary text-lg font-primary text-center">UNV Tracking</h2>
        </template>
        <template v-else>
          <div class="w-10 h-10 rounded-2xl bg-tertiary flex items-center justify-center ">
            <span class="text-black font-bold text-lg">V</span>
          </div>
        </template>
      </div>

      <!-- Menu -->
      <nav class="mt-6 flex-1 overflow-y-auto">
        <ul class="space-y-2 px-2">
          <!-- Users Section -->
          <template v-if="!isSidebarCollapsed">
            <li class="font-primary ml-2 mb-2 mt-4 text-sm uppercase tracking-wider">Users</li>
          </template>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            :class="{'bg-tertiary rounded-lg': activeMenuItem === 'administrators'}"
            @click="setActiveItem('administrators')"
          >
            <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUserGear"
            />
            <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Administrators</a>
          </li>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            :class="{'bg-tertiary rounded-lg': activeMenuItem === 'voluntaries'}"
            @click="setActiveItem('voluntaries')"
          >
            <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUser"
            />
            <router-link
              v-if="!isSidebarCollapsed"
              to="/users/voluntaires"
              class="ml-3 text-sm"
            >
              Voluntaires
            </router-link>

          </li>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            :class="{'bg-tertiary rounded-lg': activeMenuItem === 'managers'}"
            @click="setActiveItem('managers')"
          >
            <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUserTie"
            />
            <router-link
              v-if="!isSidebarCollapsed"
              to="/admin/users/managers"
              class="ml-3 text-sm"
            >
              Managers
            </router-link>

          </li>

          <!-- Leave Section -->
          <template v-if="!isSidebarCollapsed">
            <li class="font-primary ml-2 mb-2 mt-6 text-sm uppercase tracking-wider">Leave</li>
          </template>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            :class="{'bg-tertiary rounded-lg': activeMenuItem === 'history'}"
            @click="setActiveItem('history')"
          >
            <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faCalendarDays"
            />
            <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">History</a>
          </li>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            :class="{'bg-tertiary rounded-lg': activeMenuItem === 'pending'}"
            @click="setActiveItem('pending')"
          >
            <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faCalendarPlus"
            />
            <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Pending</a>
          </li>
        </ul>
      </nav>
    </aside>

    <!-- Main Content -->
    <div class="flex-1 flex flex-col text-light-gray">
      <!-- Header -->
      <header class="bg-gray-100 h-12 px-4 py-1 shadow-md flex flex-row items-center justify-between">
        <button @click="toggleSidebar" class="p-2 rounded-md hover:bg-gray-200 transition-colors">
          <FontAwesomeIcon :icon="faBars" class="text-gray-600 hover:text-tertiary transition-colors" />
        </button>
        <div class="h-full">
          <img class="h-full" alt="UNV logo" :src="UnvLogo" />
        </div>
        <div class="mr-5 flex items-center">
          <span class="underline text-sm">joelyrasolofondranohatra@gmail.com</span>
          <button class="ml-3 p-1 rounded-md hover:bg-gray-200 transition-colors">
            <FontAwesomeIcon :icon="faArrowRightFromBracket" class="text-gray-600 hover:text-tertiary" />
          </button>
        </div>
      </header>

      <main class="flex-1 overflow-auto p-6 bg-gray-50">
        <router-view />
      </main>
    </div>
  </div>
</template>

