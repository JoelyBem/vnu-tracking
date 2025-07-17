<script setup>
import { ref, onMounted, watch } from 'vue';
import { useRoute } from 'vue-router';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome';
import {
  faUserGear,
  faUser,
  faUserTie,
  faCalendarDays,
  faCalendarPlus,
  faBars,
  faArrowRightFromBracket,
  faBuilding
} from '@fortawesome/free-solid-svg-icons';
import UnvLogo from '../assets/img/unv_logo.svg';
import { useUser } from '@/stores/user.js';
import router from '@/router/index.js';

const userStore = useUser();

function logout() {
  userStore.logout();
  router.push('/admin/login');
}

const isSidebarCollapsed = ref(false);
const areIconsExpanded = ref(false);

const toggleSidebar = () => {
  isSidebarCollapsed.value = !isSidebarCollapsed.value;
  areIconsExpanded.value = !areIconsExpanded.value;
};

const activeMenuItem = ref('');
const route = useRoute();

const setActiveItem = (item) => {
  activeMenuItem.value = item;
};

onMounted(() => {
  activeMenuItem.value = route.name;
});

</script>

<template>
  <div class="flex h-screen">
    <!-- Sidebar -->
    <aside
      class="relative inset-y-0 left-0 bg-light-blue text-black transition-all duration-300 ease-in-out flex flex-col"
      :class="isSidebarCollapsed ? 'w-20' : 'w-64'"
    >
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

      <nav class="mt-6 flex-1 overflow-y-auto">
        <ul class="space-y-2 px-2">
          <template v-if="!isSidebarCollapsed">
            <li class="font-primary ml-2 mb-2 mt-4 text-sm uppercase tracking-wider">Users</li>
          </template>

          <router-link :to="{name: 'administrators'}" >
            <li
              class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            >
              <FontAwesomeIcon
                class="transition-all duration-300 flex-shrink-0"
                :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
                :icon="faUserGear"
              />
              <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Administrators</a>
            </li>
          </router-link>

          <router-link :to="{name: 'voluntaries'}" >
            <li
              class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            >
              <FontAwesomeIcon
                class="transition-all duration-300 flex-shrink-0"
                :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
                :icon="faUser"
              />
              <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Voluntaries</a>
            </li>
          </router-link>
          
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

          <router-link :to="{name: 'agencies'}" >
            <li
                class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
            >
              <FontAwesomeIcon
                  class="transition-all duration-300 flex-shrink-0"
                  :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
                  :icon="faBuilding"
              />
              <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Agencies</a>
            </li>
          </router-link>

          <!-- Leave Section -->
          <template v-if="!isSidebarCollapsed">
            <li class="font-primary ml-2 mb-2 mt-6 text-sm uppercase tracking-wider">Leave</li>
          </template>
          
          <li 
            class="px-3 py-3 hover:bg-tertiary hover:rounded-lg flex items-center transition-colors duration-200 cursor-pointer"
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
      <header class="bg-white h-12 px-4 py-1 shadow-md flex flex-row items-center justify-between">
        <button @click="toggleSidebar" class="p-2 rounded-md hover:bg-gray-200 transition-colors">
          <FontAwesomeIcon :icon="faBars" class="text-gray-600 hover:text-tertiary transition-colors" />
        </button>
        <div class="h-full">
          <img class="h-full" alt="UNV logo" :src="UnvLogo" />
        </div>
        <div class="mr-5">
          <span class="underline">joelyrasolofondranohatra@gmail.com</span>
          <button class="ml-2">
            <FontAwesomeIcon @click="logout" :icon="faArrowRightFromBracket" />
          </button>
        </div>
      </header>

      <main class="flex-1 overflow-auto p-6 bg-gray-50">
        <router-view />
      </main>
    </div>
  </div>
</template>

