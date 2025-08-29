<template>
  <div>
    <h1 class="text-xl font-bold mb-6 border-b border-gray-600 pb-2">Fiche de présence</h1>
    
    <!-- Navigation mois -->
    <div class="flex justify-between items-center mb-4">
      <button @click="previousMonth" class="p-1 rounded hover:bg-gray-600 text-sm px-3 py-1 bg-gray-200">
        ◀
      </button>
      <h2 class="text-lg font-bold">{{ currentMonthName }} {{ currentYear }}</h2>
      <button @click="nextMonth" class="p-1 rounded hover:bg-gray-600 text-sm px-3 py-1 bg-gray-200">
        ▶
      </button>
    </div>
    
    <div class="flex gap-6">
      <!-- Calendrier -->
      <div class="w-[340px] h-[290px]">
        <div class="rounded-lg bg-white p-2 shadow">
          <div class="grid grid-cols-7 gap-1 mb-1">
            <div class="text-center text-xs font-medium p-1 h-8" 
                 v-for="day in daysOfWeekShort" :key="day">
              {{ day }}
            </div>
          </div>
          
          <div class="grid grid-cols-7 gap-1">
            <div v-for="(day, index) in calendarDays" :key="index" 
                 class="w-[42px] h-[42px] flex items-center justify-center text-xs rounded"
                 :class="{
                   'text-gray-500': !day.isCurrentMonth,
                   'bg-gray-300': day.status === 'present',
                   'bg-[#D50606] text-white': day.status === 'absent',
                   'bg-[#CA7A19] text-white': day.status === 'holiday',
                   'bg-[#8584D8] text-white': day.status === 'floating-holiday'
                 }">
              {{ day.dayNumber }}
            </div>
          </div>
        </div>
        
        <!-- Légende -->
        <div class="mt-4 p-3 border border-gray-600 rounded-lg bg-white shadow">
          <ul class="text-sm space-y-2">
            <li class="flex items-center">
              <span class="w-4 h-4 bg-gray-300 mr-2 rounded"></span>
              <span>Présent</span>
            </li>
            <li class="flex items-center">
              <span class="w-4 h-4 bg-[#D50606] mr-2 rounded"></span>
              <span>Absent</span>
            </li>
            <li class="flex items-center">
              <span class="w-4 h-4 bg-[#CA7A19] mr-2 rounded"></span>
              <span>Jour férié</span>
            </li>
            <li class="flex items-center">
              <span class="w-4 h-4 bg-[#8584D8] mr-2 rounded"></span>
              <span>Férié flottant</span>
            </li>
          </ul>
        </div>
      </div>
      
      <!-- Tableau détails -->
      <div class="flex-1 min-w-0">
        <div class="rounded-lg p-3 border border-gray-600 h-full flex flex-col bg-white shadow">
          <h2 class="text-lg font-semibold mb-3">Détails - {{ currentMonthName }} {{ currentYear }}</h2>
          
          <div class="overflow-auto flex-grow">
            <table class="w-full text-xs">
              <thead>
                <tr class="border-b border-gray-600">
                  <th v-for="day in daysOfWeekShort" :key="day" class="p-1 text-center font-medium h-8">
                    {{ day }}
                  </th>
                </tr>
              </thead>
              <tbody>
                <tr v-for="(week, weekIndex) in weeksInMonth" :key="weekIndex">
                  <td v-for="(day, dayIndex) in week" :key="dayIndex" 
                      class="p-1 text-center h-[98.11px] border border-gray-600"
                      :class="{
                        'bg-gray-300': day.status === 'present',
                        'bg-[#D50606] text-white': day.status === 'absent',
                        'bg-[#CA7A19] text-white': day.status === 'holiday',
                        'bg-[#8584D8] text-white': day.status === 'floating-holiday'
                      }">
                    <div v-if="day.isCurrentMonth" class="flex flex-col items-center h-full justify-center">
                      <span class="font-medium text-base">{{ day.dayNumber }}</span>
                      <span v-if="day.status === 'present'" class="text-sm mt-1">Présent</span>
                      <span v-else-if="day.status === 'absent'" class="text-sm mt-1">Absent</span>
                      <span v-else-if="day.status === 'holiday'" class="text-sm mt-1">{{ day.holidayLabel }}</span>
                      <span v-else-if="day.status === 'floating-holiday'" class="text-sm mt-1">Férié flottant</span>
                    </div>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  </div>

  <div class="mt-6 flex justify-end"> 
    <button class="text-lg bg-blue-01 text-white px-6 py-3 rounded hover:bg-gray-700 shadow"> Exporter </button> 
  </div>
</template>

<script>
export default {
  data() {
    return {
      daysOfWeekShort: ['SUN', 'MON', 'TUE', 'WED', 'THU', 'FRI', 'SAT'],
      currentDate: new Date(2025, 7, 1), // Août 2025 (mois = 7 car 0 = janvier)
      calendarDays: [],
      weeksInMonth: []
    }
  },
  computed: {
    currentMonthName() {
      return this.currentDate.toLocaleString('fr-FR', { month: 'long' }).toUpperCase()
    },
    currentYear() {
      return this.currentDate.getFullYear()
    }
  },
  mounted() {
    this.buildCalendar()
  },
  methods: {
    buildCalendar() {
      const year = this.currentDate.getFullYear()
      const month = this.currentDate.getMonth()

      const firstDay = new Date(year, month, 1).getDay() // jour semaine
      const totalDays = new Date(year, month + 1, 0).getDate()
      const days = []

      // Jours vides avt le 1er du mois
      for (let i = 0; i < (firstDay === 0 ? 6 : firstDay - 1); i++) {
        days.push({ dayNumber: '', isCurrentMonth: false })
      }

      for (let i = 1; i <= totalDays; i++) {
        let status = 'present'
        let holidayLabel = null

        if (month === 5 && i === 26) { 
          status = 'holiday'
          holidayLabel = 'Indépendance'
        }
        if (month === 7 && (i === 3 || i === 10)) status = 'absent' 
        if (month === 7 && i === 15) {
          status = 'holiday'
          holidayLabel = 'Assomption'
        }

        days.push({
          dayNumber: i,
          isCurrentMonth: true,
          status,
          holidayLabel
        })
      }

      while (days.length % 7 !== 0) {
        days.push({ dayNumber: '', isCurrentMonth: false })
      }

      this.calendarDays = days
      this.weeksInMonth = this.chunk(days.filter(d => d.isCurrentMonth), 7)
    },
    previousMonth() {
      this.currentDate = new Date(this.currentDate.getFullYear(), this.currentDate.getMonth() - 1, 1)
      this.buildCalendar()
    },
    nextMonth() {
      this.currentDate = new Date(this.currentDate.getFullYear(), this.currentDate.getMonth() + 1, 1)
      this.buildCalendar()
    },
    chunk(array, size) {
      const result = []
      for (let i = 0; i < array.length; i += size) {
        result.push(array.slice(i, i + size))
      }
      return result
    }
  }
}
</script>
