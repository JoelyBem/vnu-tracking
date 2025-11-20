<script setup lang="ts">

import {
  faBuilding,
  faCalendarDays,
  faCalendarPlus,
  faUser,
  faUserGear,
  faUserTie
} from '@fortawesome/free-solid-svg-icons'
import {FontAwesomeIcon} from '@fortawesome/vue-fontawesome'
</script>

<template>
  <nav class="mt-6 flex-1 overflow-y-auto">
    <ul class="space-y-2 px-2">
      <template v-if="!isSidebarCollapsed">
        <li class="font-primary ml-2 mb-2 mt-4 text-sm uppercase tracking-wider">Users</li>
      </template>

      <router-link :to="{ name: 'administrators' }" class="block">
        <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
          <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUserGear"
          />
          <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Administrators</a>
        </li>
      </router-link>

      <router-link :to="{ name: 'voluntaries' }" class="block">
        <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
          <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUser"
          />
          <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Voluntaries</a>
        </li>
      </router-link>

      <router-link :to="{ name: 'managers' }" class="block">
        <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
          <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faUserTie"
          />
          <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Managers</a>
        </li>
      </router-link>

      <router-link :to="{ name: 'agencies' }" class="block">
        <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
          <FontAwesomeIcon
              class="transition-all duration-300 flex-shrink-0"
              :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
              :icon="faBuilding"
          />
          <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Agencies</a>
        </li>
      </router-link>

      <template v-if="!isSidebarCollapsed">
        <li class="font-primary ml-2 mb-2 mt-6 text-sm uppercase tracking-wider">Leave</li>
      </template>

      <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
        <FontAwesomeIcon
            class="transition-all duration-300 flex-shrink-0"
            :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
            :icon="faCalendarDays"
        />
        <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">History</a>
      </li>

      <li class="px-3 py-3 flex items-center transition-colors duration-200 cursor-pointer">
        <FontAwesomeIcon
            class="transition-all duration-300 flex-shrink-0"
            :class="areIconsExpanded ? 'w-7 scale-180' : 'w-5'"
            :icon="faCalendarPlus"
        />
        <a v-if="!isSidebarCollapsed" href="#" class="ml-3 text-sm">Pending</a>
      </li>
    </ul>
  </nav>
</template>

<style scoped>

</style>